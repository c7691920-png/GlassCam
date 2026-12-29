package com.vexmotion.export

import com.vexmotion.core.FrameRate
import kotlin.math.min

/**
 * Kebijakan proxy: salinan video beresolusi rendah dengan keyframe rapat untuk preview yang lancar (mendekode 4K atau HEVC di
 * preview berat, terutama saat menggeser playhead). Ekspor selalu memakai berkas asli.
 */
object ProxyPlan {
    const val SHORT_SIDE = 540
    /** Video dengan sisi pendek di atas ini mendapat proxy otomatis (bila fitur proxy aktif). */
    const val AUTO_SHORT_SIDE = 1440
    const val MAX_FPS = 60
    const val KEYFRAME_SECONDS = 0.25f

    fun needsProxy(width: Int, height: Int): Boolean = min(width, height) >= AUTO_SHORT_SIDE

    /** Ukuran proxy: sisi pendek [SHORT_SIDE] dengan perbandingan sama; sumber yang sudah lebih kecil tidak diperbesar. */
    fun size(width: Int, height: Int): Pair<Int, Int> {
        if (min(width, height) <= SHORT_SIDE) return ExportPlan.even(width) to ExportPlan.even(height)
        return ExportPlan.outputSize(width, height, SHORT_SIDE)
    }

    /** Laju bingkai proxy: sama dengan sumber, paling tinggi [MAX_FPS]. */
    fun fps(source: FrameRate): FrameRate {
        val v = source.num.toDouble() / source.den
        return if (v > MAX_FPS) FrameRate(MAX_FPS) else source
    }

    fun settings(width: Int, height: Int, source: FrameRate): ExportSettings {
        val (w, h) = size(width, height)
        val fps = fps(source)
        return ExportSettings(w, h, fps, ExportPlan.videoBitrate(w, h, fps, ExportQuality.HIGH), includeAudio = false, keyframeSeconds = KEYFRAME_SECONDS)
    }
}
