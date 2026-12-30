package com.vexmotion.audio

import kotlin.math.max
import kotlin.math.min

/**
 * Satu sumber suara di timeline: potongan [inUs, inUs + durationUs) dari [reader] diletakkan di [startUs], dengan
 * pengaturan [audio]. Waktu dalam mikrodetik timeline.
 */
class MixTrack(val reader: PcmReader, val startUs: Long, val inUs: Long, val durationUs: Long, val audio: AudioDoc)

/**
 * Pencampur audio: menjumlahkan semua [MixTrack] pada rentang frame timeline tertentu menjadi PCM stereo 16-bit.
 * Dipakai bersama oleh pemutaran (blok pendek terus-menerus) dan ekspor (seluruh timeline). Hasil tidak bergantung pada
 * bagaimana rentang dipecah menjadi panggilan: penguat dievaluasi pada titik kisi tetap tiap [BLOCK] frame timeline dan
 * diinterpolasi linear di antaranya. Penjumlahan dipotong keras ke rentang 16-bit.
 * Satu instans memakai ulang buffer kerjanya, jadi jangan dipakai dari dua thread sekaligus.
 */
class AudioMixer {
    private var acc = FloatArray(0)
    private var scratch = ShortArray(0)

    /** Mencampur [frames] frame timeline mulai [startFrame] ke [out] (ditimpa, selang-seling, minimal 2 x [frames]). */
    fun mix(tracks: List<MixTrack>, startFrame: Long, frames: Int, out: ShortArray) {
        require(frames >= 0 && out.size >= frames * 2) { "buffer keluaran terlalu kecil" }
        val n2 = frames * 2
        if (acc.size < n2) { acc = FloatArray(n2); scratch = ShortArray(n2) }
        java.util.Arrays.fill(acc, 0, n2, 0f)
        val endFrame = startFrame + frames
        for (t in tracks) {
            if (t.audio.muted) continue
            val tStart = Pcm.usToFrame(t.startUs)
            val tEnd = tStart + Pcm.usToFrame(t.durationUs)
            val a = max(startFrame, tStart)
            val b = min(endFrame, tEnd)
            if (a >= b) continue
            val got = t.reader.read(Pcm.usToFrame(t.inUs) + (a - tStart), scratch, 0, (b - a).toInt())
            val layerEndUs = t.startUs + t.durationUs
            var i = 0
            while (i < got) {
                val f = a + i
                val gridStart = f - Math.floorMod(f, BLOCK.toLong())
                val len = min((gridStart + BLOCK - f).toInt(), got - i)
                val g0 = t.audio.gainAt(Pcm.frameToUs(gridStart), t.startUs, layerEndUs)
                val g1 = t.audio.gainAt(Pcm.frameToUs(gridStart + BLOCK), t.startUs, layerEndUs)
                val base = ((a - startFrame).toInt() + i) * 2
                for (k in 0 until len) {
                    val g = g0 + (g1 - g0) * ((f - gridStart + k).toFloat() / BLOCK)
                    acc[base + 2 * k] += scratch[2 * (i + k)] * g
                    acc[base + 2 * k + 1] += scratch[2 * (i + k) + 1] * g
                }
                i += len
            }
        }
        for (i in 0 until n2) {
            val v = Math.round(acc[i])
            out[i] = (if (v > 32767) 32767 else if (v < -32768) -32768 else v).toShort()
        }
    }

    companion object {
        const val BLOCK = 64
    }
}
