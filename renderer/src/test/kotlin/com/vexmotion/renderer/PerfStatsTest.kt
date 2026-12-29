package com.vexmotion.renderer

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PerfStatsTest {
    private class Clock(var now: Long = 0) { fun read() = now }

    @Test fun emptyStatsAreZero() {
        val s = PerfStats(clock = Clock()::read).snapshot(2, 1)
        assertEquals(PerfSnapshot(0f, 0f, 0f, 2, 1), s)
    }

    @Test fun sixtyFramesPerSecondIsMeasured() {
        val c = Clock(); val p = PerfStats(clock = c::read)
        repeat(61) { c.now = it * 16_666_667L; p.record(4_000_000L) }
        val s = p.snapshot()
        assertEquals(60f, s.fps, 1.5f)
        assertEquals(4f, s.drawAvgMs, 0.01f)
        assertEquals(4f, s.drawMaxMs, 0.01f)
    }

    @Test fun maxAndAverageFollowTheCosts() {
        val c = Clock(); val p = PerfStats(clock = c::read)
        listOf(2_000_000L, 4_000_000L, 12_000_000L).forEachIndexed { i, cost -> c.now = i * 20_000_000L; p.record(cost) }
        val s = p.snapshot()
        assertEquals(6f, s.drawAvgMs, 0.01f)
        assertEquals(12f, s.drawMaxMs, 0.01f)
    }

    @Test fun oldFramesFallOutOfTheWindow() {
        val c = Clock(); val p = PerfStats(clock = c::read)
        repeat(10) { c.now = it * 10_000_000L; p.record(50_000_000L) } // lambat di awal
        c.now = 5_000_000_000L
        repeat(10) { c.now += 10_000_000L; p.record(1_000_000L) }       // lalu cepat
        val s = p.snapshot()
        assertEquals(1f, s.drawMaxMs, 0.01f) // frame lambat lama tidak ikut
        assertEquals(100f, s.fps, 6f)
    }

    @Test fun stalePlaybackReportsZeroWhenNothingRecentlyDrawn() {
        val c = Clock(); val p = PerfStats(clock = c::read)
        repeat(30) { c.now = it * 33_000_000L; p.record(1_000_000L) }
        c.now += 10_000_000_000L
        assertEquals(0f, p.snapshot().fps, 0f)
    }

    @Test fun singleFrameCannotGiveARate() {
        val c = Clock(); val p = PerfStats(clock = c::read); p.record(1_000_000L)
        assertEquals(0f, p.snapshot().fps, 0f)
    }

    @Test fun resetClears() {
        val c = Clock(); val p = PerfStats(clock = c::read); p.record(1L); p.reset()
        assertEquals(0f, p.snapshot().drawAvgMs, 0f)
    }

    @Test fun imageBudgetShrinksWithMoreImages() {
        assertEquals(2560, ImageBudget.maxSide(0)); assertEquals(2560, ImageBudget.maxSide(1))
        assertEquals(2560, ImageBudget.maxSide(7))
        assertTrue(ImageBudget.maxSide(20) < ImageBudget.maxSide(8))
        assertEquals(ImageBudget.MIN_SIDE, ImageBudget.maxSide(500))
        val sides = (1..200).map { ImageBudget.maxSide(it) }
        assertTrue(sides.zipWithNext().all { (a, b) -> b <= a }) // tidak pernah naik
    }

    @Test fun imageBudgetKeepsTotalPixelsBoundedUntilTheFloor() {
        for (n in listOf(2, 5, 10, 20, 40)) {
            val side = ImageBudget.maxSide(n).toDouble()
            assertTrue("n=$n total ${side * side * n}", side * side * n <= ImageBudget.TOTAL_PIXELS * 1.001)
        }
    }
}
