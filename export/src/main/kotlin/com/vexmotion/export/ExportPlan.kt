package com.vexmotion.export

import com.vexmotion.audio.Pcm
import com.vexmotion.core.FrameRate
import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

enum class ExportQuality(val label: String, val bitsPerPixel: Float) {
    LOW("Rendah", 0.05f),
    MEDIUM("Sedang", 0.09f),
    HIGH("Tinggi", 0.15f),
}

/** Pilihan ukuran keluaran: [label] untuk tampilan, ukuran dalam piksel (selalu genap). */
data class SizeOption(val label: String, val width: Int, val height: Int)

/** Pengaturan ekspor yang sudah dipilih. Ukuran harus genap (syarat H.264). */
data class ExportSettings(
    val width: Int,
    val height: Int,
    val fps: FrameRate,
    val videoBitrate: Int,
    val audioBitrate: Int = DEFAULT_AUDIO_BITRATE,
    val includeAudio: Boolean = true,
    /** Jarak keyframe dalam detik (video biasa 1 detik; proxy lebih rapat agar mencari posisi cepat). */
    val keyframeSeconds: Float = 1f,
) {
    fun isValid(): Boolean =
        width in 2..MAX_SIDE && height in 2..MAX_SIDE && width % 2 == 0 && height % 2 == 0 &&
            fps.num in 1..240_000 && videoBitrate in MIN_BITRATE..MAX_BITRATE && audioBitrate in 32_000..512_000 &&
            keyframeSeconds.isFinite() && keyframeSeconds in 0.1f..10f

    companion object {
        const val MAX_SIDE = 8192
        const val MIN_BITRATE = 100_000
        const val MAX_BITRATE = 200_000_000
        const val DEFAULT_AUDIO_BITRATE = 128_000
    }
}

/** Perhitungan murni rencana ekspor: ukuran, jumlah dan waktu frame, bitrate, perkiraan ukuran berkas, kemajuan. */
object ExportPlan {
    /** Pembulatan ke bilangan genap terdekat ke bawah, minimal 2. */
    fun even(v: Int): Int = max(2, v and 1.inv())

    /** Bilangan genap terdekat dengan [v], minimal 2 (853,3 menjadi 854, bukan 852). */
    private fun nearestEven(v: Double): Int = max(2, 2 * (v / 2.0).roundToInt())

    /** Ukuran keluaran dengan sisi terpendek [shortSide] dan perbandingan sisi sama dengan kanvas, keduanya genap. */
    fun outputSize(canvasW: Int, canvasH: Int, shortSide: Int): Pair<Int, Int> {
        require(canvasW > 0 && canvasH > 0 && shortSide > 0)
        val scale = shortSide.toDouble() / min(canvasW, canvasH)
        return nearestEven(canvasW * scale) to nearestEven(canvasH * scale)
    }

    /**
     * Pilihan ukuran untuk kanvas ini: "Sesuai proyek" (ukuran kanvas, dibuat genap) ditambah sisi pendek baku 480, 720, 1080,
     * 1440, dan 2160 yang tidak melebihi sisi pendek kanvas (memperbesar melewati kanvas tidak menambah detail). Urut dari terbesar.
     */
    fun sizeOptions(canvasW: Int, canvasH: Int): List<SizeOption> {
        val short = min(canvasW, canvasH)
        val native = even(canvasW) to even(canvasH)
        val out = ArrayList<SizeOption>()
        out += SizeOption("Sesuai proyek ${native.first}x${native.second}", native.first, native.second)
        for (s in listOf(2160, 1440, 1080, 720, 480)) {
            if (s >= short) continue // sama atau lebih besar dari kanvas: sudah diwakili "Sesuai proyek"
            val (w, h) = outputSize(canvasW, canvasH, s)
            out += SizeOption("${s}p ${w}x$h", w, h)
        }
        return out.distinctBy { it.width to it.height }
    }

    /** Pilihan fps: 24, 30, 60, dan fps proyek (bila berbeda). Urut naik. */
    fun fpsOptions(project: FrameRate): List<FrameRate> =
        (listOf(FrameRate.FPS_24, FrameRate.FPS_30, FrameRate.FPS_60) + project).distinct().sortedBy { it.num.toDouble() / it.den }

    fun videoBitrate(width: Int, height: Int, fps: FrameRate, quality: ExportQuality): Int {
        val bits = width.toDouble() * height * (fps.num.toDouble() / fps.den) * quality.bitsPerPixel
        return bits.roundToInt().coerceIn(500_000, 100_000_000)
    }

    /** Jumlah frame keluaran untuk [durationUs] (minimal 1; frame terakhir boleh terpotong sebagian). */
    fun frameCount(durationUs: Long, fps: FrameRate): Long {
        if (durationUs <= 0) return 1
        return max(1L, ceil(durationUs.toDouble() * fps.num / (1_000_000.0 * fps.den)).toLong())
    }

    /** Waktu timeline frame ke-[index] (mikrodetik); tepat untuk fps pecahan seperti 30000/1001. */
    fun frameTimeUs(index: Long, fps: FrameRate): Long = fps.frameToTime(index).us

    /** Jumlah frame audio 48 kHz untuk [durationUs], dibulatkan ke atas supaya suara tidak terpotong. */
    fun audioFrames(durationUs: Long): Long = if (durationUs <= 0) 0 else (durationUs * Pcm.RATE + 999_999L) / 1_000_000L

    /** Perkiraan ukuran berkas MP4 (byte), termasuk sedikit tambahan kontainer. */
    fun estimatedBytes(durationUs: Long, settings: ExportSettings): Long {
        val bits = (settings.videoBitrate + (if (settings.includeAudio) settings.audioBitrate else 0)).toDouble() * durationUs / 1_000_000.0
        return (bits / 8.0 * 1.03).toLong()
    }

    /**
     * Berapa frame audio yang perlu dicampur berikutnya supaya audio menyusul sampai [untilFrame] (eksklusif) tanpa melewati
     * [total], dalam potongan paling banyak [maxChunk]. 0 bila audio sudah cukup.
     */
    fun nextAudioChunk(done: Long, total: Long, untilFrame: Long, maxChunk: Int): Int {
        val limit = min(total, untilFrame)
        if (done >= limit) return 0
        return min(maxChunk.toLong(), limit - done).toInt()
    }

    /** Kemajuan keseluruhan 0..1: frame video selesai dari [total]; 3% terakhir untuk penutupan berkas dan penyimpanan. */
    fun progress(framesDone: Long, total: Long): Float {
        if (total <= 0) return 0f
        return (framesDone.toFloat() / total).coerceIn(0f, 1f) * 0.97f
    }
}
