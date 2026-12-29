package com.vexmotion.renderer

import kotlin.math.sqrt

/** Ringkasan performa penggambaran: per detik terakhir. */
data class PerfSnapshot(
    /** Frame yang digambar per detik. */
    val fps: Float,
    /** Rata-rata dan maksimum waktu CPU menyusun satu frame (milidetik). Bukan waktu GPU. */
    val drawAvgMs: Float,
    val drawMaxMs: Float,
    /** Jumlah decoder video yang terbuka. */
    val decoders: Int,
    /** Jumlah layer video yang memakai proxy. */
    val proxied: Int,
)

/**
 * Pengukur performa ringan: mencatat durasi tiap frame dan menghitung ringkasan pada jendela waktu terakhir ([windowNs]).
 * Aman dipanggil dari beberapa thread (penulis: thread GL; pembaca: antarmuka).
 */
class PerfStats(private val windowNs: Long = 1_000_000_000L, private val clock: () -> Long = System::nanoTime) {
    private val times = ArrayDeque<Long>() // waktu selesai tiap frame
    private val costs = ArrayDeque<Long>() // lama tiap frame (ns), sejajar dengan [times]

    @Synchronized
    fun record(costNs: Long) {
        val now = clock()
        times.addLast(now); costs.addLast(costNs)
        trim(now)
    }

    private fun trim(now: Long) {
        while (times.isNotEmpty() && now - times.first() > windowNs) { times.removeFirst(); costs.removeFirst() }
    }

    /** Ringkasan jendela terakhir. Tanpa frame dalam jendela: semua nol. */
    @Synchronized
    fun snapshot(decoders: Int = 0, proxied: Int = 0): PerfSnapshot {
        trim(clock())
        if (times.isEmpty()) return PerfSnapshot(0f, 0f, 0f, decoders, proxied)
        val span = (times.last() - times.first()).coerceAtLeast(1L)
        // n frame dalam jendela: n-1 selang antar frame; dengan satu frame saja laju tidak bisa diukur
        val fps = if (times.size < 2) 0f else (times.size - 1) * 1e9f / span
        val avg = costs.sum() / costs.size / 1e6f
        return PerfSnapshot(fps, avg, costs.max() / 1e6f, decoders, proxied)
    }

    @Synchronized
    fun reset() { times.clear(); costs.clear() }
}

/**
 * Anggaran memori gambar: total piksel bitmap gambar yang dimuat dibatasi, jadi makin banyak gambar di proyek makin kecil sisi
 * terpanjang yang dimuat (maks 2560, min 768). Gambar tetap tajam di layar karena kanvas jarang lebih dari 2K.
 */
object ImageBudget {
    const val TOTAL_PIXELS = 48_000_000.0
    const val MAX_SIDE = 2560
    const val MIN_SIDE = 768

    fun maxSide(imageCount: Int, totalPixels: Double = TOTAL_PIXELS): Int {
        if (imageCount <= 1) return MAX_SIDE
        return sqrt(totalPixels / imageCount).toInt().coerceIn(MIN_SIDE, MAX_SIDE)
    }
}
