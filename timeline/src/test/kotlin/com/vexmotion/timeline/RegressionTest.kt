package com.vexmotion.timeline

import com.vexmotion.project.LayerDoc
import com.vexmotion.text.TextDoc
import com.vexmotion.vector.ShapeDoc
import com.vexmotion.vector.ShapeFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

/** Bug yang ditemukan uji acak, dikunci sebagai tes tersendiri. */
class RegressionTest {
    private val sec = 1_000_000L
    private fun shape(): List<LayerDoc> = TimelineOps.addShape(emptyList(), "s1", "Bentuk", ShapeFactory.create(ShapeDoc.KIND_STAR, 100f), 0L, 10 * sec)
    private fun text(): List<LayerDoc> = TimelineOps.addText(emptyList(), "t1", TextDoc(text = "Halo"), 0L, 10 * sec)

    @Test fun splittingAShapeLayerKeepsEntryPointAtZero() {
        val r = TimelineOps.split(shape(), "s1", 4 * sec, "s2")
        assertNotNull(r)
        assertEquals(listOf(0L, 0L), r!!.map { it.inUs })
        assertEquals(listOf(4 * sec, 6 * sec), r.map { it.durationUs })
        assertEquals(4 * sec, r[1].startUs)
    }

    @Test fun splittingATextLayerKeepsEntryPointAtZero() {
        val r = TimelineOps.split(text(), "t1", 3 * sec, "t2")!!
        assertEquals(listOf(0L, 0L), r.map { it.inUs })
    }

    @Test fun splittingAVideoLayerStillAdvancesTheEntryPoint() {
        val video = TimelineOps.add(emptyList(), "v1", com.vexmotion.project.MediaRef("m", "Klip", com.vexmotion.project.MediaRef.VIDEO, "a.mp4", 10 * sec, 1920, 1080), 0L)
        assertEquals(listOf(0L, 4 * sec), TimelineOps.split(video, "v1", 4 * sec, "v2")!!.map { it.inUs })
    }

    @Test fun trimmingLayersWithoutMediaIgnoresABogusMediaDuration() {
        for (layers in listOf(shape(), text())) {
            val id = layers.single().id
            val a = TimelineOps.trimStart(layers, id, 3 * sec, 10 * sec) // pemanggil keliru melaporkan durasi media
            assertEquals(0L, a.single().inUs)
            val b = TimelineOps.trimEnd(layers, id, 50 * sec, 10 * sec)
            assertEquals(50 * sec, b.single().endUs) // bentuk dan teks boleh diperpanjang bebas
        }
    }
}
