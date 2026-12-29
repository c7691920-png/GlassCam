package com.vexmotion.timeline

import com.vexmotion.animation.Interp
import com.vexmotion.animation.Prop
import com.vexmotion.effects.EffectRegistry
import com.vexmotion.project.LayerDoc
import com.vexmotion.project.MediaRef
import com.vexmotion.project.ProjectDoc
import com.vexmotion.project.VexCodec
import com.vexmotion.text.TextAlign
import com.vexmotion.text.TextDoc
import com.vexmotion.vector.MaskMode
import com.vexmotion.vector.PathOps
import com.vexmotion.vector.ShapeDoc
import com.vexmotion.vector.ShapeFactory
import java.util.UUID
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Uji acak (fuzz): menjalankan ratusan operasi acak (menambah, memindah, memotong, memisah, menggandakan layer; mengubah
 * transform, bentuk, teks, mask, efek, audio) dengan nilai acak termasuk yang ekstrem (NaN, tak hingga, sangat besar, negatif).
 * Setelah SETIAP operasi, dokumen harus tetap sah dan selamat dari siklus simpan-baca (encode lalu decode yang memvalidasi),
 * karena dokumen yang tidak sah berarti proyek yang tidak bisa dibuka lagi.
 */
class FuzzTest {
    private val sec = 1_000_000L
    private val media = listOf(
        MediaRef("m-v", "Klip", MediaRef.VIDEO, "a.mp4", 10 * sec, 1920, 1080, hasAudio = true),
        MediaRef("m-i", "Foto", MediaRef.IMAGE, "b.jpg", 0, 1000, 800),
        MediaRef("m-a", "Lagu", MediaRef.AUDIO, "c.mp3", 20 * sec, 0, 0, hasAudio = true),
    )
    private val base = ProjectDoc(id = "p-1", name = "Fuzz", width = 1920, height = 1080, fpsNum = 30, createdAt = 1, modifiedAt = 2, media = media)

    private fun weird(r: Random): Float = when (r.nextInt(12)) {
        0 -> Float.NaN
        1 -> Float.POSITIVE_INFINITY
        2 -> Float.NEGATIVE_INFINITY
        3 -> 1e30f
        4 -> -1e30f
        5 -> 0f
        6 -> -0f
        else -> (r.nextFloat() - 0.3f) * 400f
    }

    private fun time(r: Random): Long = when (r.nextInt(8)) {
        0 -> -r.nextLong(0, 5 * sec)
        1 -> 0
        2 -> Long.MAX_VALUE / 4
        else -> r.nextLong(0, 30 * sec)
    }

    private fun check(layers: List<LayerDoc>, seed: Int, step: Int, label: String) {
        val doc = base.copy(layers = layers)
        val back = try {
            VexCodec.decode(VexCodec.encode(doc))
        } catch (e: Exception) {
            throw AssertionError("seed=$seed langkah=$step ($label): dokumen tidak sah atau gagal disimpan-dibaca: ${e.message}", e)
        }
        assertEquals("seed=$seed langkah=$step ($label): hasil baca berbeda", doc, back)
        assertTrue(layers.all { it.startUs >= 0 && it.inUs >= 0 && it.durationUs > 0 })
    }

    private fun run(seed: Int, steps: Int) {
        val r = Random(seed)
        var layers: List<LayerDoc> = emptyList()
        fun id() = UUID.nameUUIDFromBytes(r.nextBytes(8)).toString()
        fun pick(): String? = layers.randomOrNull(r)?.id
        // seperti EditorViewModel.mediaDurationOf: durasi media untuk video dan audio, 0 untuk gambar, bentuk, dan teks
        fun mediaDur(layerId: String): Long = layers.first { it.id == layerId }.let { l -> media.firstOrNull { it.id == l.mediaId }?.takeIf { it.kind != MediaRef.IMAGE }?.durationUs ?: 0L }
        for (step in 1..steps) {
            val target = pick()
            val kinds = EffectRegistry.all.map { it.id }
            val (label, next) = when (r.nextInt(37)) {
                0 -> "add video" to TimelineOps.add(layers, id(), media[0], time(r))
                1 -> "add image" to TimelineOps.add(layers, id(), media[1], time(r))
                2 -> "add audio" to TimelineOps.add(layers, id(), media[2], time(r))
                3 -> "add shape" to TimelineOps.addShape(layers, id(), "Bentuk", ShapeFactory.create(listOf(ShapeDoc.KIND_RECT, ShapeDoc.KIND_ELLIPSE, ShapeDoc.KIND_STAR).random(r), 50f + r.nextFloat() * 400f), time(r))
                4 -> "add text" to TimelineOps.addText(layers, id(), TextDoc(text = "Halo ${r.nextInt()}"), time(r))
                5 -> "move" to (target?.let { TimelineOps.move(layers, it, time(r)) } ?: layers)
                6 -> "trimStart" to (target?.let { TimelineOps.trimStart(layers, it, time(r), mediaDur(it)) } ?: layers)
                7 -> "trimEnd" to (target?.let { TimelineOps.trimEnd(layers, it, time(r), mediaDur(it)) } ?: layers)
                8 -> "split" to (target?.let { TimelineOps.split(layers, it, time(r), id()) } ?: layers)
                9 -> "duplicate" to (target?.let { TimelineOps.duplicate(layers, it, id()) } ?: layers)
                10 -> "delete" to (target?.let { TimelineOps.delete(layers, it) } ?: layers)
                11 -> "moveUp" to (target?.let { TimelineOps.moveUp(layers, it) } ?: layers)
                12 -> "moveDown" to (target?.let { TimelineOps.moveDown(layers, it) } ?: layers)
                13 -> "setProp" to (target?.let { TransformOps.setProp(layers, it, Prop.entries.random(r), time(r), weird(r), r.nextLong(0, 100_000)) } ?: layers)
                14 -> "toggleKey" to (target?.let { TransformOps.toggleKey(layers, it, Prop.entries.random(r), time(r), r.nextLong(0, 100_000)) } ?: layers)
                15 -> "setInterp" to (target?.let { TransformOps.setInterp(layers, it, Prop.entries.random(r), time(r), r.nextLong(0, 100_000), Interp.entries.random(r)) } ?: layers)
                16 -> "setBezier" to (target?.let { TransformOps.setBezier(layers, it, Prop.entries.random(r), time(r), 1000, weird(r), weird(r), weird(r), weird(r)) } ?: layers)
                17 -> "shapeFill" to (target?.let { ShapeOps.setStroke(ShapeOps.setFill(layers, it, r.nextBoolean(), r.nextInt()), it, weird(r), r.nextInt()) } ?: layers)
                18 -> "textSet" to (target?.let { TextOps.setText(layers, it, String(CharArray(r.nextInt(0, 40)) { c -> r.nextInt(0, 0x2FF).toChar() })) } ?: layers)
                19 -> "textStyle" to (target?.let { TextOps.setBoxWidth(TextOps.setLetterSpacing(TextOps.setLineSpacing(TextOps.setSize(layers, it, weird(r)), it, weird(r)), it, weird(r)), it, weird(r)) } ?: layers)
                20 -> "textAlign" to (target?.let { TextOps.setAlign(TextOps.setStroke(layers, it, weird(r), r.nextInt()), it, TextAlign.entries.random(r)) } ?: layers)
                21 -> "maskAdd" to (target?.let { t -> val l = layers.first { x -> x.id == t }; MaskOps.add(layers, t, MaskOps.create(id(), listOf(ShapeDoc.KIND_RECT, ShapeDoc.KIND_ELLIPSE, ShapeDoc.KIND_PATH).random(r), floatArrayOf(weird(r), weird(r), weird(r), weird(r)), l.masks.size)) } ?: layers)
                22 -> "maskEdit" to (target?.let { t -> val m = layers.first { x -> x.id == t }.masks.randomOrNull(r); if (m == null) layers else MaskOps.setExpansion(MaskOps.setOpacity(MaskOps.setFeather(layers, t, m.id, weird(r)), t, m.id, weird(r)), t, m.id, weird(r)) } ?: layers)
                23 -> "maskMode" to (target?.let { t -> val m = layers.first { x -> x.id == t }.masks.randomOrNull(r); if (m == null) layers else MaskOps.setInverted(MaskOps.setMode(layers, t, m.id, MaskMode.entries.random(r)), t, m.id, r.nextBoolean()) } ?: layers)
                24 -> "maskPath" to (target?.let { t -> val m = layers.first { x -> x.id == t }.masks.randomOrNull(r); if (m == null) layers else MaskOps.editPath(layers, t, m.id) { p -> PathOps.addCorner(p, r.nextFloat() * 100f, r.nextFloat() * 100f) } } ?: layers)
                25 -> "maskRemove" to (target?.let { t -> val m = layers.first { x -> x.id == t }.masks.randomOrNull(r); if (m == null) layers else MaskOps.remove(layers, t, m.id) } ?: layers)
                26 -> "effectAdd" to (target?.let { EffectOps.add(layers, it, EffectRegistry.create(kinds.random(r), id())!!) } ?: layers)
                27 -> "effectParam" to (target?.let { t -> val e = layers.first { x -> x.id == t }.effects.randomOrNull(r); val d = e?.let { x -> EffectRegistry.get(x.type) }; if (e == null || d == null || d.params.isEmpty()) layers else EffectOps.setParam(layers, t, e.id, d.params.random(r).id, time(r), weird(r), r.nextLong(0, 100_000)) } ?: layers)
                28 -> "effectKey" to (target?.let { t -> val e = layers.first { x -> x.id == t }.effects.randomOrNull(r); val d = e?.let { x -> EffectRegistry.get(x.type) }; if (e == null || d == null || d.params.isEmpty()) layers else EffectOps.toggleKey(layers, t, e.id, d.params.random(r).id, time(r), r.nextLong(0, 100_000)) } ?: layers)
                29 -> "effectMove" to (target?.let { t -> val e = layers.first { x -> x.id == t }.effects.randomOrNull(r); if (e == null) layers else EffectOps.move(layers, t, e.id, listOf(-1, 1).random(r)) } ?: layers)
                30 -> "effectRemove" to (target?.let { t -> val e = layers.first { x -> x.id == t }.effects.randomOrNull(r); if (e == null) layers else EffectOps.remove(layers, t, e.id) } ?: layers)
                31 -> "audioVol" to (target?.let { AudioOps.setVolume(layers, it, time(r), weird(r), r.nextLong(0, 100_000)) } ?: layers)
                32 -> "audioFade" to (target?.let { AudioOps.setFadeOut(AudioOps.setFadeIn(layers, it, time(r)), it, time(r)) } ?: layers)
                34 -> "pathAdd" to (target?.let { ShapeOps.editPath(layers, it) { p -> PathOps.addCorner(p, weird(r), weird(r)) } } ?: layers)
                35 -> "pathCurve" to (target?.let { ShapeOps.editPath(layers, it) { p -> PathOps.addPulled(p, weird(r), weird(r), weird(r), weird(r)) } } ?: layers)
                36 -> "pathMove" to (target?.let { t -> ShapeOps.editPath(layers, t) { p -> if (p.nodes.isEmpty()) p else PathOps.moveNode(p, r.nextInt(p.nodes.size), weird(r), weird(r)) } } ?: layers)
                else -> "audioKey" to (target?.let { AudioOps.setMuted(AudioOps.toggleVolumeKey(layers, it, time(r), r.nextLong(0, 100_000)), it, r.nextBoolean()) } ?: layers)
            }
            // sambungkan layer media ke berkas media: layer yang rujukan medianya tidak ada tidak boleh muncul dari operasi
            layers = next.take(60)
            check(layers, seed, step, label)
        }
    }

    @Test fun randomOperationsAlwaysLeaveAValidSavableDocument() {
        for (seed in 1..120) run(seed, 150)
    }

    @Test fun longRunsWithManyLayers() {
        for (seed in 100..104) run(seed, 600)
    }
}
