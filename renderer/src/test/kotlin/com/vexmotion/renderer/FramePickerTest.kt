package com.vexmotion.renderer

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FramePickerTest {
    private class Fake(pts: List<Long>) {
        val frames = pts.mapIndexed { i, p -> DecodedFrame(p, i) }
        private var idx = 0
        val shown = ArrayList<Long>()
        val dropped = ArrayList<Long>()
        val feed = FrameFeed { if (idx < frames.size) frames[idx++] else null }
        val sink = object : FrameSink {
            override fun show(frame: DecodedFrame) { shown += frame.ptsUs }
            override fun drop(frame: DecodedFrame) { dropped += frame.ptsUs }
        }
        val pulled: Int get() = idx
    }

    private fun picker(f: Fake) = FramePicker(f.feed, f.sink)
    private val frame30 = (0..29).map { it * 1_000_000L / 30 }

    /** Waktu target ke-i untuk keluaran [fps] mulai 0. */
    private fun targets(n: Int, fps: Int) = (0 until n).map { it * 1_000_000L / fps }

    /** Acuan: frame terakhir dengan pts <= target, atau frame pertama. */
    private fun reference(pts: List<Long>, target: Long): Long = pts.lastOrNull { it <= target } ?: pts.first()

    @Test fun sameRateShowsEveryFrameOnce() {
        val f = Fake(frame30); val p = picker(f)
        val got = targets(30, 30).map { t -> p.advanceTo(t); p.shownPts }
        assertEquals(frame30, got)
        assertEquals(frame30, f.shown)
        assertTrue(f.dropped.isEmpty())
    }

    @Test fun higherOutputRateRepeatsFramesWithoutShowingThemAgain() {
        val f = Fake(frame30); val p = picker(f)
        val changed = targets(60, 60).map { t -> p.advanceTo(t) }
        assertEquals(frame30, f.shown)                       // tiap frame sumber hanya dirender sekali
        assertEquals(30, changed.count { it })               // dan hanya separuh target membawa frame baru
        assertTrue(f.dropped.isEmpty())
    }

    @Test fun lowerOutputRateSkipsFrames() {
        val f = Fake(frame30); val p = picker(f)
        val got = targets(15, 15).map { t -> p.advanceTo(t); p.shownPts }
        assertEquals((0 until 15).map { frame30[it * 2] }, got) // setiap frame kedua
        assertEquals(14, f.dropped.size) // frame ke-29 masih tertahan sebagai pending sampai close()
        p.close()
        assertEquals(15, f.dropped.size)
    }

    @Test fun everyFrameIsShownOrDroppedExactlyOnce() {
        val f = Fake(frame30); val p = picker(f)
        targets(15, 15).forEach { p.advanceTo(it) }
        p.close()
        val all = (f.shown + f.dropped).sorted()
        assertEquals(f.frames.take(f.pulled).map { it.ptsUs }, all)
        assertEquals(all.size, all.toSet().size)
    }

    @Test fun matchesTheReferenceForAwkwardRatios() {
        for ((srcFps, outFps) in listOf(24 to 30, 30 to 24, 25 to 60, 60 to 25, 29 to 30, 50 to 30)) {
            val pts = (0 until srcFps * 2).map { it * 1_000_000L / srcFps }
            val f = Fake(pts); val p = picker(f)
            for (t in targets(outFps * 2, outFps)) {
                p.advanceTo(t)
                assertEquals("src=$srcFps out=$outFps t=$t", reference(pts, t), p.shownPts)
            }
        }
    }

    @Test fun targetBeforeTheFirstFrameShowsTheFirstFrame() {
        val f = Fake(listOf(500_000L, 533_333L, 566_666L)); val p = picker(f)
        assertTrue(p.advanceTo(0))
        assertEquals(500_000L, p.shownPts)
        assertFalse(p.advanceTo(100_000)) // frame berikutnya masih di masa depan
        assertEquals(listOf(500_000L), f.shown)
    }

    @Test fun targetAfterTheLastFrameKeepsTheLastFrame() {
        val f = Fake(listOf(0L, 100_000L, 200_000L)); val p = picker(f)
        p.advanceTo(1_000_000L)
        assertEquals(200_000L, p.shownPts)
        assertFalse(p.advanceTo(2_000_000L)) // aliran sudah habis
        assertEquals(200_000L, p.shownPts)
        assertEquals(listOf(200_000L), f.shown)
        assertEquals(listOf(0L, 100_000L), f.dropped)
    }

    @Test fun startingMidStreamDropsEverythingBeforeTheTarget() {
        // layer dimulai di titik masuk 1 detik: decoder mulai dari keyframe sebelumnya (0 dtk)
        val f = Fake(frame30 + (30..59).map { it * 1_000_000L / 30 }); val p = picker(f)
        p.advanceTo(1_000_000L)
        assertEquals(1_000_000L, p.shownPts)
        assertEquals(30, f.dropped.size)
    }

    @Test fun neverHoldsMoreThanTwoFramesAtOnce() {
        var held = 0; var maxHeld = 0
        val frames = frame30.mapIndexed { i, p -> DecodedFrame(p, i) }
        var idx = 0
        val feed = FrameFeed { if (idx < frames.size) { held++; maxHeld = maxOf(maxHeld, held); frames[idx++] } else null }
        val sink = object : FrameSink { override fun show(frame: DecodedFrame) { held-- }; override fun drop(frame: DecodedFrame) { held-- } }
        val p = FramePicker(feed, sink)
        targets(10, 10).forEach { p.advanceTo(it) }
        assertTrue("maks tertahan $maxHeld", maxHeld <= 2)
    }

    @Test fun emptyStreamNeverShowsAnything() {
        val f = Fake(emptyList()); val p = picker(f)
        assertFalse(p.advanceTo(0))
        assertEquals(Long.MIN_VALUE, p.shownPts)
        assertTrue(f.shown.isEmpty())
    }

    @Test fun closeDropsTheHeldFrameOnce() {
        val f = Fake(frame30); val p = picker(f)
        p.advanceTo(0)
        p.close(); p.close()
        assertEquals(1, f.dropped.size)
    }
}
