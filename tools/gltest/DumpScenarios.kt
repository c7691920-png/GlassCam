import com.vexmotion.animation.AnimatedFloat
import com.vexmotion.effects.EffectDoc
import com.vexmotion.effects.EffectRegistry
import com.vexmotion.effects.EffectRuntime
import com.vexmotion.effects.EffectShaders
import com.vexmotion.effects.PassPlanner
import com.vexmotion.effects.PassSpec
import java.io.File

/**
 * Mengubah daftar skenario (berkas teks) menjadi rencana lintasan render, memakai kode asli modul `effects`
 * (EffectRuntime, PassPlanner, EffectShaders), untuk dijalankan oleh gltest.c pada GPU software.
 *
 * Satu skenario per baris: `nama LEBAR TINGGI PPU WAKTU_US efek efek ...`, tiap efek `tipe,param=nilai,...,c:warna=AARRGGBB`.
 */
fun main(args: Array<String>) {
    val out = File(args[1]).also { it.mkdirs() }
    File(out, "pass.vert").writeText(EffectShaders.PASS_VERTEX)
    // katalog efek (tipe|parameter|min|maks|bawaan) untuk uji sapuan nilai ekstrem di check.py
    File(out, "catalog.txt").writeText(
        EffectRegistry.all.joinToString("\n") { d ->
            (d.params.map { "${d.id}|${it.id}|${it.min}|${it.max}|${it.default}" } + d.colors.map { "${d.id}|c:${it.id}|0|0|${Integer.toHexString(it.default)}" })
                .ifEmpty { listOf("${d.id}||0|0|0") }.joinToString("\n")
        },
    )
    for (line in File(args[0]).readLines().filter { it.isNotBlank() && !it.startsWith("#") }) {
        val t = line.trim().split(Regex("\\s+"))
        val name = t[0]; val w = t[1].toInt(); val h = t[2].toInt(); val ppu = t[3].toFloat(); val timeUs = t[4].toLong()
        val docs = t.drop(5).mapIndexed { i, spec ->
            val parts = spec.split(",")
            val params = HashMap<String, AnimatedFloat>(); val colors = HashMap<String, Int>()
            for (kv in parts.drop(1)) {
                val (k, v) = kv.split("=")
                if (k.startsWith("c:")) colors[k.substring(2)] = v.toLong(16).toInt() else params[k] = AnimatedFloat(v.toFloat())
            }
            EffectDoc("fx$i", parts[0], params = params, colors = colors)
        }
        val runs = docs.mapNotNull { EffectRuntime.evaluate(it, timeUs, 0L) }
        val defs = runs.map { checkNotNull(EffectRegistry.get(it.type)) }
        val steps = PassPlanner.plan(runs.indices.map { e -> runs[e].passes.map { PassSpec(defs[e].passes[it].shift, defs[e].passes[it].usesOrig) } })
        val sb = StringBuilder()
        sb.append("SIZE $w $h\nFINAL ${PassPlanner.finalSlot(steps)}\nSTEPS ${steps.size}\n")
        steps.forEachIndexed { n, st ->
            val run = runs[st.effectIndex]; val def = defs[st.effectIndex]; val defPass = run.passes[st.passIndex]
            val file = "${name}_$n.frag"
            File(out, file).writeText(EffectShaders.fragment(def, defPass))
            val lines = ArrayList<String>()
            lines += "F uPxPerUnit $ppu"; lines += "F uTime ${run.timeSec}"; lines += "F uPass $defPass"; lines += "F uShift ${st.dstShift}"
            for (p in def.params) lines += "F ${EffectShaders.uniformName(p.id)} ${run.values.getValue(p.id)}"
            for (c in def.colors) {
                val a = run.colors.getValue(c.id)
                lines += "C ${EffectShaders.uniformName(c.id)} ${((a shr 16) and 255) / 255f} ${((a shr 8) and 255) / 255f} ${(a and 255) / 255f} ${((a shr 24) and 255) / 255f}"
            }
            sb.append("STEP $file ${st.srcShift} ${st.srcSlot} ${st.dstShift} ${st.dstSlot} ${st.origSlot} ${lines.size}\n")
            lines.forEach { sb.append(it).append('\n') }
        }
        File(out, "$name.plan").writeText(sb.toString())
    }
}
