package com.vexmotion.renderer

import android.media.MediaCodec
import android.media.MediaExtractor
import android.media.MediaFormat
import android.view.Surface
import java.util.concurrent.Semaphore
import java.util.concurrent.TimeUnit

/**
 * Aliran frame hasil dekode untuk ekspor: MediaExtractor + MediaCodec yang merender ke [surface]. Berbeda dari [VideoDecoder]
 * (untuk preview, mengikuti jam waktu-nyata), di sini frame dikeluarkan berurutan secepat diminta dan setiap buffer output
 * baru dilepas (ditampilkan atau dibuang) atas keputusan [FramePicker]. Hanya boleh dipakai dari satu thread.
 */
internal class CodecFrameFeed(path: String, surface: Surface, startUs: Long) : FrameFeed {
    private val extractor = MediaExtractor()
    private var codec: MediaCodec? = null
    private val info = MediaCodec.BufferInfo()
    private var inputDone = false
    private var finished = false

    init {
        try {
            extractor.setDataSource(path)
            val track = (0 until extractor.trackCount).firstOrNull {
                extractor.getTrackFormat(it).getString(MediaFormat.KEY_MIME)?.startsWith("video/") == true
            } ?: error("Berkas tidak punya trek video")
            extractor.selectTrack(track)
            val fmt = extractor.getTrackFormat(track)
            extractor.seekTo(startUs, MediaExtractor.SEEK_TO_PREVIOUS_SYNC) // mulai dari keyframe sebelum titik masuk
            val c = MediaCodec.createDecoderByType(fmt.getString(MediaFormat.KEY_MIME)!!)
            codec = c
            c.configure(fmt, surface, null, 0)
            c.start()
        } catch (e: Exception) {
            close()
            throw e
        }
    }

    override fun next(): DecodedFrame? {
        val c = codec ?: return null
        var idle = 0
        while (!finished) {
            if (!inputDone) {
                val i = c.dequeueInputBuffer(0)
                if (i >= 0) {
                    val buf = c.getInputBuffer(i)!!
                    val n = extractor.readSampleData(buf, 0)
                    if (n < 0) {
                        c.queueInputBuffer(i, 0, 0, 0, MediaCodec.BUFFER_FLAG_END_OF_STREAM)
                        inputDone = true
                    } else {
                        c.queueInputBuffer(i, 0, n, extractor.sampleTime, 0)
                        extractor.advance()
                    }
                }
            }
            val o = c.dequeueOutputBuffer(info, 10_000)
            if (o >= 0) {
                idle = 0
                if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) finished = true
                if (info.size > 0) return DecodedFrame(info.presentationTimeUs, o)
                c.releaseOutputBuffer(o, false)
            } else if (++idle > MAX_IDLE) {
                error("decoder video macet")
            }
        }
        return null
    }

    fun show(f: DecodedFrame) { codec?.releaseOutputBuffer(f.handle, true) }
    fun drop(f: DecodedFrame) { codec?.releaseOutputBuffer(f.handle, false) }

    fun close() {
        try { codec?.stop() } catch (e: Exception) { }
        try { codec?.release() } catch (e: Exception) { }
        codec = null
        try { extractor.release() } catch (e: Exception) { }
    }

    private companion object { const val MAX_IDLE = 800 } // ~8 detik tanpa keluaran
}

/**
 * Sumber video sebuah layer untuk ekspor: menampilkan, untuk tiap waktu media yang diminta, frame sumber yang tepat ke tekstur
 * slot layer di [comp]. Setelah sebuah frame dirender ke SurfaceTexture, menunggu [arrived] (diisi saat SurfaceTexture melapor frame
 * baru) lalu mengambilnya dengan updateTexImage di thread ini (thread GL).
 */
internal class ExportVideoSource(
    private val layer: CompLayer,
    private val comp: GlCompositor,
    private val arrived: Semaphore,
    private val onWarning: (String) -> Unit,
) {
    private val file = requireNotNull(layer.file) { "ExportVideoSource hanya untuk layer video" }
    private val feed = CodecFrameFeed(file.path, requireNotNull(comp.surfaceOf(layer.id)) { "slot video belum siap" }, layer.inUs)
    private var warned = false
    private val picker = FramePicker(feed, object : FrameSink {
        override fun show(frame: DecodedFrame) {
            arrived.drainPermits() // abaikan laporan lama
            feed.show(frame)
            if (arrived.tryAcquire(FRAME_TIMEOUT_MS, TimeUnit.MILLISECONDS)) {
                comp.consumeVideoFrame(layer.id)
            } else if (!warned) {
                warned = true
                onWarning("Frame video \"${file.name}\" terlambat; beberapa frame mungkin diulang.")
            }
        }
        override fun drop(frame: DecodedFrame) = feed.drop(frame)
    })

    /** Memastikan tekstur layer menampilkan frame untuk waktu sumber [mediaUs]. */
    fun advanceTo(mediaUs: Long) {
        picker.advanceTo(mediaUs.coerceIn(layer.inUs, maxOf(layer.inUs, layer.inUs + layer.durationUs - 1)))
    }

    fun close() {
        try { picker.close() } catch (e: Exception) { }
        feed.close()
    }

    private companion object { const val FRAME_TIMEOUT_MS = 3000L }
}
