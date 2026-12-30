package com.vexmotion.audio

/** Format PCM tunggal yang dipakai seluruh jalur audio: 48 kHz, stereo, 16-bit bertanda, little-endian, selang-seling (L,R,L,R...). */
object Pcm {
    const val RATE = 48_000
    const val CHANNELS = 2
    const val BYTES_PER_FRAME = 4

    fun usToFrame(us: Long): Long = Math.floorDiv(us * RATE, 1_000_000L)
    fun frameToUs(frame: Long): Long = Math.floorDiv(frame * 1_000_000L, RATE.toLong())
}

/**
 * Mengubah PCM 16-bit dengan jumlah kanal dan laju sampel apa pun menjadi format [Pcm] (stereo, 48 kHz) secara bertahap:
 * potongan data boleh dimasukkan dengan ukuran berapa pun dan hasilnya sama. Mono diduplikasi ke kiri-kanan; lebih dari dua
 * kanal memakai dua kanal depan. Laju sampel diubah dengan interpolasi linear (laju 48 kHz disalin persis).
 * Bagian ujung yang jatuh setelah frame sumber terakhir (tak punya pasangan untuk interpolasi) dibuang: kurang dari satu frame sumber
 * (mis. 6 frame keluaran pada sumber 8 kHz, 0,125 ms).
 */
class PcmConverter(srcRate: Int, private val srcChannels: Int) {
    private val step = srcRate.toDouble() / Pcm.RATE
    private val exact = srcRate == Pcm.RATE
    private var phase = 0.0
    private var prevL = 0
    private var prevR = 0
    private var hasPrev = false

    init {
        require(srcRate > 0 && srcChannels >= 1) { "format sumber tidak valid" }
    }

    /** [src] selang-seling [srcChannels] kanal, [frames] frame. Mengembalikan frame stereo 48 kHz (panjang = 2 x jumlah frame). */
    fun feed(src: ShortArray, frames: Int): ShortArray {
        require(frames >= 0 && frames * srcChannels <= src.size) { "data kurang dari $frames frame" }
        if (frames == 0) return ShortArray(0)
        val c = srcChannels
        fun l(i: Int) = src[i * c].toInt()
        fun r(i: Int) = if (c == 1) src[i * c].toInt() else src[i * c + 1].toInt()
        if (exact) {
            val out = ShortArray(frames * 2)
            for (i in 0 until frames) { out[2 * i] = l(i).toShort(); out[2 * i + 1] = r(i).toShort() }
            return out
        }
        val n = frames
        val out = ShortArray((((n - phase) / step).toInt() + 4) * 2)
        var count = 0
        var p = phase
        while (p < n - 1) {
            val i0 = Math.floor(p).toInt()
            val frac = p - i0
            val aL: Int; val aR: Int
            if (i0 < 0) { aL = prevL; aR = prevR } else { aL = l(i0); aR = r(i0) }
            val bL = l(i0 + 1); val bR = r(i0 + 1)
            out[2 * count] = Math.round(aL + (bL - aL) * frac).toInt().coerceIn(-32768, 32767).toShort()
            out[2 * count + 1] = Math.round(aR + (bR - aR) * frac).toInt().coerceIn(-32768, 32767).toShort()
            count++
            p += step
        }
        phase = p - n
        prevL = l(n - 1); prevR = r(n - 1); hasPrev = true
        return out.copyOf(count * 2)
    }
}
