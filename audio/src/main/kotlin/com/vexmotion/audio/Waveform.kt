package com.vexmotion.audio

import java.nio.ByteBuffer
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/**
 * Ringkasan bentuk gelombang: tiap [bucketFrames] frame menyimpan sampel terkecil dan terbesar (kedua kanal digabung),
 * diperkecil ke 8-bit bertanda. [peaks] selang-seling (min, maks). Kecil (sekitar 90 byte per detik audio) dan disimpan di cache.
 */
class WaveformPeaks(val bucketFrames: Int, val peaks: ByteArray) {
    val buckets: Int get() = peaks.size / 2
    val totalFrames: Long get() = buckets.toLong() * bucketFrames

    /**
     * Amplitudo (0..1) untuk [columns] kolom gambar yang menutupi frame [startFrame, endFrame) sumber. Kolom di luar rentang
     * data bernilai 0.
     */
    fun amplitudes(startFrame: Long, endFrame: Long, columns: Int): FloatArray {
        val out = FloatArray(max(columns, 0))
        if (columns <= 0 || endFrame <= startFrame || buckets == 0) return out
        val span = endFrame - startFrame
        for (c in 0 until columns) {
            val f0 = startFrame + span * c / columns
            val f1 = max(f0 + 1, startFrame + span * (c + 1) / columns)
            if (f1 <= 0 || f0 >= totalFrames) continue
            val b0 = (max(f0, 0L) / bucketFrames).toInt()
            val b1 = min(((f1 - 1) / bucketFrames).toInt(), buckets - 1)
            var m = 0
            for (b in b0..max(b0, b1)) m = max(m, max(abs(peaks[2 * b].toInt()), abs(peaks[2 * b + 1].toInt())))
            out[c] = min(1f, m / 127f)
        }
        return out
    }

    fun toBytes(): ByteArray {
        val bb = ByteBuffer.allocate(12 + peaks.size)
        bb.putInt(MAGIC).putInt(bucketFrames).putInt(buckets).put(peaks)
        return bb.array()
    }

    companion object {
        private const val MAGIC = 0x56574631 // "VWF1"

        /** Null bila [bytes] bukan ringkasan yang sah. */
        fun fromBytes(bytes: ByteArray): WaveformPeaks? {
            if (bytes.size < 12) return null
            val bb = ByteBuffer.wrap(bytes)
            if (bb.int != MAGIC) return null
            val bf = bb.int
            val n = bb.int
            if (bf <= 0 || n < 0 || bytes.size != 12 + n * 2) return null
            return WaveformPeaks(bf, bytes.copyOfRange(12, bytes.size))
        }

        /** Membangun ringkasan dari seluruh [reader] (satu kali baca berurutan). */
        fun build(reader: PcmReader, bucketFrames: Int = 512): WaveformPeaks {
            require(bucketFrames > 0)
            val n = ((reader.frames + bucketFrames - 1) / bucketFrames).toInt()
            val peaks = ByteArray(n * 2)
            val buf = ShortArray(bucketFrames * 2)
            for (b in 0 until n) {
                val got = reader.read(b.toLong() * bucketFrames, buf, 0, bucketFrames)
                var lo = 0; var hi = 0
                for (i in 0 until got * 2) { val v = buf[i].toInt(); if (v < lo) lo = v; if (v > hi) hi = v }
                peaks[2 * b] = (lo shr 8).coerceIn(-128, 127).toByte()
                peaks[2 * b + 1] = (hi shr 8).coerceIn(-128, 127).toByte()
            }
            return WaveformPeaks(bucketFrames, peaks)
        }
    }
}
