package com.vexmotion.effects

/**
 * Nilai sebuah efek pada satu waktu, siap dikirim ke renderer: semua parameter sudah dievaluasi (keyframe), dipotong ke
 * rentangnya, dan lengkap (tanpa parameter yang hilang). Data class supaya perubahan terdeteksi lewat kesamaan.
 */
data class EffectRun(
    val type: String,
    val values: Map<String, Float>,
    val colors: Map<String, Int>,
    val padding: Float,
    val timeSec: Float,
    /** Indeks lintasan aktif di [EffectDef.passes], berurutan. Selalu tidak kosong dan berakhir di lintasan ber-shift 0 untuk hasil [EffectRuntime.evaluate]. */
    val passes: List<Int> = emptyList(),
)

object EffectRuntime {
    /** Batas total ruang tambahan sebuah layer (satuan kanvas), supaya tekstur kerja tetap terkendali. */
    const val MAX_PADDING = 400f

    /**
     * Null bila efek mati, bertipe tidak dikenal, atau pada nilai parameter ini tidak ada lintasan aktif (mis. blur 0) atau
     * lintasan aktif terakhirnya bukan resolusi penuh. [layerStartUs] = awal layer (untuk `uTime`).
     */
    fun evaluate(doc: EffectDoc, timeUs: Long, layerStartUs: Long): EffectRun? {
        if (!doc.enabled) return null
        val def = EffectRegistry.get(doc.type) ?: return null
        val values = HashMap<String, Float>(def.params.size * 2)
        for (p in def.params) values[p.id] = p.clamp(doc.param(p).valueAt(timeUs))
        val colors = HashMap<String, Int>(def.colors.size * 2)
        for (c in def.colors) colors[c.id] = doc.color(c)
        val passes = def.passes.indices.filter { def.passes[it].active(values) }
        if (passes.isEmpty()) return null
        if (passes.any { def.passes[it].shift !in 0..EffectPass.MAX_SHIFT } || def.passes[passes.last()].shift != 0) return null
        val pad = def.padding(values).let { if (it.isFinite()) it.coerceIn(0f, MAX_PADDING) else 0f }
        val t = if (def.usesTime) ((timeUs - layerStartUs).coerceAtLeast(0L) / 1_000_000f) else 0f
        return EffectRun(doc.type, values, colors, pad, t, passes)
    }

    /** Efek aktif dan dikenal, sesuai urutan daftar (efek pertama diterapkan lebih dulu). */
    fun evaluateAll(docs: List<EffectDoc>, timeUs: Long, layerStartUs: Long): List<EffectRun> =
        docs.mapNotNull { evaluate(it, timeUs, layerStartUs) }

    /** Ruang tambahan total di sekeliling layer untuk rantai efek ini (efek berurutan menumpuk), dibatasi [MAX_PADDING]. */
    fun totalPadding(runs: List<EffectRun>): Float = runs.sumOf { it.padding.toDouble() }.toFloat().coerceIn(0f, MAX_PADDING)
}

/** Ciri sebuah lintasan yang relevan bagi penjadwal buffer: [shift] resolusi keluaran dan apakah membaca masukan asli efek. */
data class PassSpec(val shift: Int, val usesOrig: Boolean)

/**
 * Satu lintasan terjadwal: efek ke-[effectIndex], lintasan aktif ke-[passIndex] di efek itu. Membaca buffer ([srcShift],
 * [srcSlot]), menulis ke ([dstShift], [dstSlot]); [origSlot] = slot resolusi penuh berisi masukan asli efek bila lintasan
 * memakainya, selain itu -1.
 */
data class PassStep(
    val effectIndex: Int, val passIndex: Int,
    val srcShift: Int, val srcSlot: Int,
    val dstShift: Int, val dstSlot: Int,
    val origSlot: Int,
)

/**
 * Penjadwal buffer untuk rantai efek. Buffer dikelompokkan per tingkat resolusi: tingkat 0 (penuh) punya [FULL_SLOTS] slot,
 * tingkat lain [SHIFT_SLOTS] slot. Isi layer awal ada di slot 0 resolusi penuh. Tiap lintasan membaca hasil lintasan
 * sebelumnya dan menulis ke slot lain yang bukan sumbernya; selama sebuah efek masih memakai masukan aslinya, slot
 * masukan itu tidak ditimpa. Dengan begitu tidak pernah ada baca-dan-tulis ke tekstur yang sama, dan tiga slot penuh cukup
 * untuk semua kasus. Hasil tiap efek selalu di resolusi penuh.
 */
object PassPlanner {
    const val FULL_SLOTS = 3
    const val SHIFT_SLOTS = 2

    /** [effects] = daftar lintasan aktif tiap efek (efek tanpa lintasan dilewati). Lintasan terakhir tiap efek harus ber-shift 0. */
    fun plan(effects: List<List<PassSpec>>): List<PassStep> {
        val steps = ArrayList<PassStep>()
        var curShift = 0
        var curSlot = 0
        effects.forEachIndexed { e, passes ->
            if (passes.isEmpty()) return@forEachIndexed
            require(passes.last().shift == 0) { "lintasan terakhir efek $e harus beresolusi penuh" }
            val origSlot = curSlot // masukan efek ini selalu resolusi penuh
            val keepOrig = passes.any { it.usesOrig }
            passes.forEachIndexed { p, spec ->
                val slots = if (spec.shift == 0) FULL_SLOTS else SHIFT_SLOTS
                var dst = 0
                while (dst < slots && ((spec.shift == curShift && dst == curSlot) || (keepOrig && spec.shift == 0 && dst == origSlot))) dst++
                check(dst < slots) { "tidak ada slot kosong" }
                steps += PassStep(e, p, curShift, curSlot, spec.shift, dst, if (spec.usesOrig) origSlot else -1)
                curShift = spec.shift
                curSlot = dst
            }
        }
        return steps
    }

    /** Slot resolusi penuh yang berisi hasil akhir (0 bila tidak ada lintasan). */
    fun finalSlot(steps: List<PassStep>): Int = steps.lastOrNull()?.dstSlot ?: 0
}
