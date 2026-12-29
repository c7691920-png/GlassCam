package com.vexmotion.export

import android.media.MediaCodec
import android.media.MediaFormat
import android.media.MediaMuxer
import java.nio.ByteBuffer

/**
 * Pintu menuju [MediaMuxer]: muxer baru bisa dimulai setelah semua trek yang diharapkan punya format (format encoder baru tersedia
 * setelah beberapa frame dienkode). Sampel yang tiba sebelum itu ditahan (disalin) lalu ditulis berurutan saat muxer mulai.
 * Hanya dipakai dari satu thread.
 */
internal class MuxerGate(private val muxer: MediaMuxer, private val expectAudio: Boolean) {
    private var videoTrack = -1
    private var audioTrack = -1
    var started = false
        private set

    private class Held(val video: Boolean, val data: ByteArray, val ptsUs: Long, val flags: Int)
    private val held = ArrayList<Held>()

    fun addVideoFormat(f: MediaFormat) { check(videoTrack < 0) { "format video diterima dua kali" }; videoTrack = muxer.addTrack(f); maybeStart() }
    fun addAudioFormat(f: MediaFormat) { check(audioTrack < 0) { "format audio diterima dua kali" }; audioTrack = muxer.addTrack(f); maybeStart() }

    private fun maybeStart() {
        if (started || videoTrack < 0 || (expectAudio && audioTrack < 0)) return
        muxer.start()
        started = true
        val info = MediaCodec.BufferInfo()
        for (h in held) {
            info.set(0, h.data.size, h.ptsUs, h.flags)
            muxer.writeSampleData(if (h.video) videoTrack else audioTrack, ByteBuffer.wrap(h.data), info)
        }
        held.clear()
    }

    /** Menulis satu sampel hasil encoder ([info] menunjuk bagian valid di [buf]). Buffer konfigurasi codec dilewati. */
    fun write(video: Boolean, buf: ByteBuffer, info: MediaCodec.BufferInfo) {
        if (info.size <= 0 || info.flags and MediaCodec.BUFFER_FLAG_CODEC_CONFIG != 0) return
        buf.position(info.offset)
        buf.limit(info.offset + info.size)
        if (started) {
            muxer.writeSampleData(if (video) videoTrack else audioTrack, buf, info)
        } else {
            val copy = ByteArray(info.size)
            buf.get(copy)
            held += Held(video, copy, info.presentationTimeUs, info.flags)
        }
    }

    /** Menghentikan muxer. Gagal (IllegalStateException) bila belum pernah dimulai, yaitu tidak ada keluaran yang dihasilkan. */
    fun finish() {
        check(started) { "Tidak ada frame yang berhasil dienkode" }
        muxer.stop()
    }
}
