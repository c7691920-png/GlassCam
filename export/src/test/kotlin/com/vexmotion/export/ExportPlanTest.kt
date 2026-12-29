package com.vexmotion.export

import com.vexmotion.core.FrameRate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExportPlanTest {
    @Test fun evenRoundsDownAndNeverBelowTwo() {
        assertEquals(1080, ExportPlan.even(1080)); assertEquals(1080, ExportPlan.even(1081)); assertEquals(2, ExportPlan.even(1)); assertEquals(2, ExportPlan.even(0))
    }

    @Test fun outputSizeKeepsAspectAndIsEven() {
        assertEquals(1280 to 720, ExportPlan.outputSize(1920, 1080, 720))
        assertEquals(720 to 1280, ExportPlan.outputSize(1080, 1920, 720))   // potret: sisi pendek = lebar
        assertEquals(1080 to 1080, ExportPlan.outputSize(1000, 1000, 1080))
        val (w, h) = ExportPlan.outputSize(1366, 768, 480) // aspek ganjil
        assertTrue(w % 2 == 0 && h % 2 == 0)
        assertEquals(1366.0 / 768, w.toDouble() / h, 0.01)
    }

    @Test fun sizeOptionsListNativeFirstThenSmallerStandardSizes() {
        val o = ExportPlan.sizeOptions(1920, 1080)
        assertEquals(listOf(1920 to 1080, 1280 to 720, 854 to 480), o.map { it.width to it.height })
        assertTrue(o.first().label.startsWith("Sesuai proyek"))
        assertTrue(o.all { it.width % 2 == 0 && it.height % 2 == 0 })
    }

    @Test fun sizeOptionsForPortraitAndSmallCanvases() {
        assertEquals(listOf(1080 to 1920, 720 to 1280, 480 to 854), ExportPlan.sizeOptions(1080, 1920).map { it.width to it.height })
        assertEquals(listOf(640 to 360), ExportPlan.sizeOptions(640, 360).map { it.width to it.height }) // tidak diperbesar
    }

    @Test fun sizeOptionsFor4kIncludeLargerPresets() {
        val o = ExportPlan.sizeOptions(3840, 2160).map { it.height }
        assertEquals(listOf(2160, 1440, 1080, 720, 480), o)
    }

    @Test fun oddCanvasIsMadeEvenAndOptionsAreUnique() {
        val o = ExportPlan.sizeOptions(1001, 563)
        assertTrue(o.all { it.width % 2 == 0 && it.height % 2 == 0 })
        assertEquals(o.size, o.map { it.width to it.height }.toSet().size)
    }

    @Test fun fpsOptionsIncludeTheProjectRate() {
        assertEquals(listOf(24, 30, 60), ExportPlan.fpsOptions(FrameRate(30)).map { it.num })
        val o = ExportPlan.fpsOptions(FrameRate(30000, 1001))
        assertEquals(4, o.size)
        assertTrue(FrameRate(30000, 1001) in o)
        assertEquals(o, o.sortedBy { it.num.toDouble() / it.den })
    }

    @Test fun bitrateScalesWithPixelsRateAndQuality() {
        val a = ExportPlan.videoBitrate(1920, 1080, FrameRate(30), ExportQuality.MEDIUM)
        assertEquals(1920.0 * 1080 * 30 * 0.09, a.toDouble(), 2.0)
        assertTrue(ExportPlan.videoBitrate(1920, 1080, FrameRate(60), ExportQuality.MEDIUM) > a)
        assertTrue(ExportPlan.videoBitrate(1920, 1080, FrameRate(30), ExportQuality.HIGH) > a)
        assertTrue(ExportPlan.videoBitrate(1280, 720, FrameRate(30), ExportQuality.MEDIUM) < a)
    }

    @Test fun bitrateIsClamped() {
        assertEquals(500_000, ExportPlan.videoBitrate(64, 64, FrameRate(1), ExportQuality.LOW))
        assertEquals(100_000_000, ExportPlan.videoBitrate(8192, 8192, FrameRate(240), ExportQuality.HIGH))
    }

    @Test fun frameCountRoundsUpAndHasAMinimumOfOne() {
        assertEquals(30L, ExportPlan.frameCount(1_000_000L, FrameRate(30)))
        assertEquals(31L, ExportPlan.frameCount(1_000_001L, FrameRate(30)))
        assertEquals(1L, ExportPlan.frameCount(0, FrameRate(30)))
        assertEquals(1L, ExportPlan.frameCount(1, FrameRate(30)))
        assertEquals(3004L, ExportPlan.frameCount(100_233_333L, FrameRate(30000, 1001))) // ~100,23 dtk pada 29,97 fps
    }

    @Test fun frameTimesAreExactForFractionalRates() {
        val f = FrameRate(30000, 1001)
        assertEquals(0L, ExportPlan.frameTimeUs(0, f))
        assertEquals(1_001_000L, ExportPlan.frameTimeUs(30, f))    // 30 frame = 1,001 dtk
        assertEquals(1_001_000_000L, ExportPlan.frameTimeUs(30_000, f))
        // selisih antar frame tidak bergeser: waktu frame ke-n tidak bergantung pada akumulasi
        val gap = ExportPlan.frameTimeUs(300_000, f) - ExportPlan.frameTimeUs(299_999, f)
        assertTrue("selisih $gap", gap in 33_366L..33_367L)
    }

    @Test fun lastFrameCoversTheEndOfTheTimeline() {
        for (fps in listOf(FrameRate(24), FrameRate(25), FrameRate(30), FrameRate(60), FrameRate(30000, 1001))) {
            for (d in listOf(1_000_000L, 2_345_678L, 10_000_001L)) {
                val n = ExportPlan.frameCount(d, fps)
                assertTrue("$fps $d", ExportPlan.frameTimeUs(n, fps) >= d)       // frame setelah yang terakhir sudah di luar timeline
                assertTrue("$fps $d", ExportPlan.frameTimeUs(n - 1, fps) < d)     // frame terakhir masih di dalam
            }
        }
    }

    @Test fun audioFramesRoundUp() {
        assertEquals(48_000L, ExportPlan.audioFrames(1_000_000L))
        assertEquals(48_001L, ExportPlan.audioFrames(1_000_001L))
        assertEquals(0L, ExportPlan.audioFrames(0))
    }

    @Test fun estimatedSizeFollowsBitrateAndDuration() {
        val s = ExportSettings(1280, 720, FrameRate(30), 4_000_000, 128_000, true)
        assertEquals((4_128_000.0 * 10 / 8 * 1.03).toLong(), ExportPlan.estimatedBytes(10_000_000L, s))
        assertTrue(ExportPlan.estimatedBytes(10_000_000L, s.copy(includeAudio = false)) < ExportPlan.estimatedBytes(10_000_000L, s))
    }

    @Test fun audioChunksCatchUpWithoutOvershooting() {
        assertEquals(1024, ExportPlan.nextAudioChunk(0, 48_000, 5_000, 1024))
        assertEquals(904, ExportPlan.nextAudioChunk(4_096, 48_000, 5_000, 1024))   // hanya sampai batas
        assertEquals(0, ExportPlan.nextAudioChunk(5_000, 48_000, 5_000, 1024))     // sudah cukup
        assertEquals(500, ExportPlan.nextAudioChunk(47_500, 48_000, 99_999, 1024)) // tidak melewati total
        assertEquals(0, ExportPlan.nextAudioChunk(48_000, 48_000, 99_999, 1024))
    }

    @Test fun audioChunksCoverEveryFrameExactlyOnce() {
        val total = 48_000L * 3 + 123
        var done = 0L; var frame = 0L; var sum = 0L
        while (frame < 200) { // 200 frame video pada 60 fps
            frame++
            val until = frame * 48_000 / 60
            while (true) { val n = ExportPlan.nextAudioChunk(done, total, until, 1024); if (n == 0) break; done += n; sum += n }
        }
        val rest = generateSequence { ExportPlan.nextAudioChunk(done, total, Long.MAX_VALUE, 1024).takeIf { it > 0 } }.onEach { done += it; sum += it }.count()
        assertEquals(total, sum)
        assertTrue(rest >= 0)
    }

    @Test fun progressIsMonotonicAndLeavesRoomForFinalizing() {
        assertEquals(0f, ExportPlan.progress(0, 100), 0f)
        assertEquals(0.97f, ExportPlan.progress(100, 100), 1e-6f)
        assertEquals(0.97f, ExportPlan.progress(500, 100), 1e-6f)
        assertEquals(0f, ExportPlan.progress(5, 0), 0f)
        assertTrue((0..100).map { ExportPlan.progress(it.toLong(), 100) }.zipWithNext().all { (a, b) -> b >= a })
    }

    @Test fun settingsValidation() {
        val ok = ExportSettings(1920, 1080, FrameRate(30), 8_000_000)
        assertTrue(ok.isValid())
        assertFalse(ok.copy(width = 1919).isValid())          // ganjil
        assertFalse(ok.copy(height = 0).isValid())
        assertFalse(ok.copy(width = 9000).isValid())
        assertFalse(ok.copy(videoBitrate = 10).isValid())
        assertFalse(ok.copy(audioBitrate = 1000).isValid())
    }
}

class ProxyPlanTest {
    @Test fun onlyHighResolutionVideoNeedsAnAutomaticProxy() {
        assertTrue(ProxyPlan.needsProxy(3840, 2160))
        assertTrue(ProxyPlan.needsProxy(2160, 3840))   // potret 4K
        assertTrue(ProxyPlan.needsProxy(2560, 1440))
        assertFalse(ProxyPlan.needsProxy(1920, 1080))
        assertFalse(ProxyPlan.needsProxy(1080, 1920))
    }

    @Test fun proxySizeKeepsAspectAndIsEven() {
        assertEquals(960 to 540, ProxyPlan.size(3840, 2160))
        assertEquals(540 to 960, ProxyPlan.size(2160, 3840))
        val (w, h) = ProxyPlan.size(4000, 3000)
        assertTrue(w % 2 == 0 && h % 2 == 0)
        assertEquals(4000.0 / 3000, w.toDouble() / h, 0.01)
    }

    @Test fun smallSourcesAreNotUpscaled() {
        assertEquals(640 to 360, ProxyPlan.size(640, 360))
        assertEquals(480 to 270, ProxyPlan.size(481, 271)) // dibuat genap, tidak diperbesar
    }

    @Test fun fpsIsCappedButNotChangedOtherwise() {
        assertEquals(FrameRate(30), ProxyPlan.fps(FrameRate(30)))
        assertEquals(FrameRate(30000, 1001), ProxyPlan.fps(FrameRate(30000, 1001)))
        assertEquals(FrameRate(60), ProxyPlan.fps(FrameRate(120)))
        assertEquals(FrameRate(60), ProxyPlan.fps(FrameRate(60)))
    }

    @Test fun proxySettingsAreValidAndIntraHeavy() {
        for ((w, h) in listOf(3840 to 2160, 2160 to 3840, 4096 to 2160, 1920 to 1080)) {
            val s = ProxyPlan.settings(w, h, FrameRate(30))
            assertTrue("$w x $h", s.isValid())
            assertFalse(s.includeAudio)
            assertTrue(s.keyframeSeconds <= 0.5f)
            assertTrue(s.videoBitrate < 5_000_000) // jauh lebih kecil dari sumber 4K
        }
    }

    @Test fun keyframeIntervalIsValidated() {
        val ok = ExportSettings(1280, 720, FrameRate(30), 4_000_000)
        assertTrue(ok.isValid())
        assertFalse(ok.copy(keyframeSeconds = 0f).isValid())
        assertFalse(ok.copy(keyframeSeconds = Float.NaN).isValid())
        assertTrue(ok.copy(keyframeSeconds = 0.25f).isValid())
    }
}
