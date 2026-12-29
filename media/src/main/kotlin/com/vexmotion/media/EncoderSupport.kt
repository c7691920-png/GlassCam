package com.vexmotion.media

import android.media.MediaCodecList

/** Mendeteksi encoder video yang tersedia di perangkat (dipakai modul export nanti). */
object EncoderSupport {
    const val AVC = "video/avc"    // H.264
    const val HEVC = "video/hevc"  // H.265

    fun hasEncoder(mime: String): Boolean =
        MediaCodecList(MediaCodecList.REGULAR_CODECS).codecInfos.any { info ->
            info.isEncoder && info.supportedTypes.any { it.equals(mime, ignoreCase = true) }
        }

    /**
     * True bila ada encoder H.264 yang mendukung ukuran [width] x [height] pada [fps] bingkai per detik. Dipakai untuk
     * menonaktifkan pilihan ekspor yang tidak bisa dijalankan perangkat ini.
     */
    fun supportsAvc(width: Int, height: Int, fps: Int): Boolean =
        MediaCodecList(MediaCodecList.REGULAR_CODECS).codecInfos.any { info ->
            info.isEncoder && info.supportedTypes.any { it.equals(AVC, ignoreCase = true) } && try {
                val v = info.getCapabilitiesForType(AVC).videoCapabilities
                v.isSizeSupported(width, height) && v.getSupportedFrameRatesFor(width, height).upper >= fps.toDouble()
            } catch (e: IllegalArgumentException) {
                false // ukuran di luar kemampuan encoder ini
            }
        }
}
