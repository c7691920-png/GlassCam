package com.vexmotion.renderer

import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Uji properti acak: pilihan frame harus sama dengan acuan, dan tiap frame tepat sekali tampil atau dibuang, apa pun laju dan jarak waktunya. */
class FramePickerFuzzTest {
    @Test fun randomStreamsAndTargetsMatchTheReference() {
        for (seed in 1..300) {
            val r = Random(seed)
            // pts naik dengan jarak tak seragam (video fps variabel), mulai dari titik acak (keyframe sebelum titik masuk)
            var t = r.nextLong(0, 2_000_000)
            val pts = List(r.nextInt(1, 120)) { t.also { t += r.nextLong(1_000, 80_000) } }
            val frames = pts.mapIndexed { i, p -> DecodedFrame(p, i) }
            var idx = 0
            val shown = HashSet<Int>(); val dropped = HashSet<Int>()
            val picker = FramePicker({ if (idx < frames.size) frames[idx++] else null }, object : FrameSink {
                override fun show(frame: DecodedFrame) { assertTrue("seed=$seed: frame ${frame.handle} diproses dua kali", shown.add(frame.handle) && frame.handle !in dropped) }
                override fun drop(frame: DecodedFrame) { assertTrue("seed=$seed: frame ${frame.handle} diproses dua kali", dropped.add(frame.handle) && frame.handle !in shown) }
            })
            var target = r.nextLong(0, pts.first() + 500_000)
            repeat(r.nextInt(1, 200)) {
                target += r.nextLong(0, 90_000) // tidak menurun
                picker.advanceTo(target)
                val expected = pts.lastOrNull { it <= target } ?: pts.first()
                assertEquals("seed=$seed target=$target", expected, picker.shownPts)
            }
            picker.close()
            val processed = shown + dropped
            assertEquals("seed=$seed: semua frame yang ditarik harus diputuskan", (0 until idx).toSet(), processed)
        }
    }
}
