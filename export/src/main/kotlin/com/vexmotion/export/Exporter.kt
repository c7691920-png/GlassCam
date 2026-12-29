package com.vexmotion.export

import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaFormat
import android.media.MediaMuxer
import com.vexmotion.audio.AudioMixer
import com.vexmotion.audio.MixTrack
import com.vexmotion.audio.Pcm
import com.vexmotion.media.EncoderSupport
import com.vexmotion.renderer.CompLayer
import com.vexmotion.renderer.OffscreenComposer
import java.io.File
import java.nio.ByteOrder
import java.util.Collections

/** Semua yang dibutuhkan satu ekspor. [layers] dan [audioTracks] adalah komposisi seperti yang dipakai preview. */
class ExportRequest(
    val layers: List<CompLayer>,
    val audioTracks: List<MixTrack>,
    val canvasW: Int,
    val canvasH: Int,
    val durationUs: Long,
    val settings: ExportSettings,
    val outFile: File,
)

sealed class ExportResult {
    /** [elapsedMs] = lama ekspor; [frames] = jumlah frame video. Kecepatan = durasi video / [elapsedMs]. */
    class Done(val file: File, val warnings: List<String>, val elapsedMs: Long = 0, val frames: Long = 0) : ExportResult()
    object Cancelled : ExportResult()
    class Failed(val message: String) : ExportResult()
}

/**
 * Ekspor MP4 (H.264 + AAC). Berjalan sepenuhnya di thread pemanggil (memblokir sampai selesai); panggil dari thread latar yang
 * khusus, karena konteks EGL terikat pada thread itu. Gambar: [OffscreenComposer] menggambar tiap frame pada resolusi keluaran ke
 * Surface masukan encoder. Suara: [AudioMixer] mencampur seluruh timeline, dienkode AAC, dan disusul selangkah demi selangkah
 * di belakang gambar supaya isi berkas terselang-seling. Hasil ditulis ke [ExportRequest.outFile]; berkas dihapus bila gagal/dibatalkan.
 */
object Exporter {
    private const val AAC = "audio/mp4a-latm"
    private const val AUDIO_CHUNK = 1024
    private const val DRAIN_TIMEOUT_US = 10_000L
    private const val MAX_IDLE = 1000 // ~10 detik tanpa kemajuan saat menunggu encoder

    fun run(req: ExportRequest, onProgress: (Float) -> Unit, isCancelled: () -> Boolean): ExportResult {
        val st = req.settings
        if (!st.isValid()) return ExportResult.Failed("Pengaturan ekspor tidak valid.")
        val fpsInt = Math.round(st.fps.num.toDouble() / st.fps.den).toInt().coerceAtLeast(1)
        if (!EncoderSupport.supportsAvc(st.width, st.height, fpsInt)) {
            return ExportResult.Failed("Perangkat ini tidak bisa meng-encode video ${st.width}x${st.height} pada $fpsInt fps. Pilih ukuran atau fps yang lebih kecil.")
        }
        val startNs = System.nanoTime()
        val warnings = Collections.synchronizedSet(LinkedHashSet<String>())
        val total = ExportPlan.frameCount(req.durationUs, st.fps)
        val withAudio = st.includeAudio && req.audioTracks.isNotEmpty()

        var videoEnc: MediaCodec? = null
        var audioEnc: MediaCodec? = null
        var muxer: MediaMuxer? = null
        var composer: OffscreenComposer? = null
        var inputSurface: android.view.Surface? = null
        var ok = false
        try {
            req.outFile.parentFile?.mkdirs()
            req.outFile.delete()

            // encoder video: masukan lewat Surface, digambar oleh OffscreenComposer
            val vf = MediaFormat.createVideoFormat(EncoderSupport.AVC, st.width, st.height).apply {
                setInteger(MediaFormat.KEY_COLOR_FORMAT, MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface)
                setInteger(MediaFormat.KEY_BIT_RATE, st.videoBitrate)
                setInteger(MediaFormat.KEY_FRAME_RATE, fpsInt)
                val kf = st.keyframeSeconds
                if (kf == Math.floor(kf.toDouble()).toFloat()) setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, kf.toInt()) else setFloat(MediaFormat.KEY_I_FRAME_INTERVAL, kf)
            }
            val ve = MediaCodec.createEncoderByType(EncoderSupport.AVC)
            videoEnc = ve
            ve.configure(vf, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
            val surface = ve.createInputSurface()
            inputSurface = surface
            ve.start()

            val c = OffscreenComposer(surface, st.width, st.height, req.canvasW, req.canvasH, req.layers) { if (warnings.size < 20) warnings += it }
            composer = c
            c.prepare()

            // encoder audio
            var pump: AudioPump? = null
            if (withAudio) {
                val af = MediaFormat.createAudioFormat(AAC, Pcm.RATE, Pcm.CHANNELS).apply {
                    setInteger(MediaFormat.KEY_AAC_PROFILE, MediaCodecInfo.CodecProfileLevel.AACObjectLC)
                    setInteger(MediaFormat.KEY_BIT_RATE, st.audioBitrate)
                    setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 16384)
                }
                val ae = MediaCodec.createEncoderByType(AAC)
                audioEnc = ae
                ae.configure(af, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
                ae.start()
            }

            val mx = MediaMuxer(req.outFile.path, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4)
            muxer = mx
            val gate = MuxerGate(mx, withAudio)
            audioEnc?.let { pump = AudioPump(it, gate, req.audioTracks, ExportPlan.audioFrames(req.durationUs)) }
            val vInfo = MediaCodec.BufferInfo()

            for (i in 0 until total) {
                if (isCancelled()) return ExportResult.Cancelled
                val t = ExportPlan.frameTimeUs(i, st.fps)
                c.renderFrame(t, t * 1000L)
                drainVideo(ve, gate, vInfo, untilEos = false)
                pump?.let {
                    it.feedUntil(Pcm.usToFrame(ExportPlan.frameTimeUs(i + 1, st.fps)))
                    it.drain(untilEos = false)
                }
                onProgress(ExportPlan.progress(i + 1, total))
            }
            if (isCancelled()) return ExportResult.Cancelled

            // selesai: tutup aliran video dan audio, tunggu sisa keluaran encoder
            ve.signalEndOfInputStream()
            drainVideo(ve, gate, vInfo, untilEos = true)
            pump?.let { it.feedUntil(Long.MAX_VALUE); it.finish(); it.drain(untilEos = true) }
            gate.finish()
            ok = true
            return ExportResult.Done(req.outFile, warnings.toList(), (System.nanoTime() - startNs) / 1_000_000L, total)
        } catch (e: OutOfMemoryError) {
            return ExportResult.Failed("Memori tidak cukup untuk ekspor ini. Coba ukuran yang lebih kecil.")
        } catch (e: Exception) {
            return ExportResult.Failed(e.message ?: e.javaClass.simpleName)
        } finally {
            runCatching { composer?.release() }
            runCatching { videoEnc?.stop() }
            runCatching { videoEnc?.release() }
            runCatching { audioEnc?.stop() }
            runCatching { audioEnc?.release() }
            runCatching { inputSurface?.release() }
            runCatching { muxer?.release() }
            if (!ok) req.outFile.delete()
        }
    }

    /** Mengambil keluaran encoder video. [untilEos] true: menunggu sampai akhir aliran; false: hanya yang sudah siap. */
    private fun drainVideo(enc: MediaCodec, gate: MuxerGate, info: MediaCodec.BufferInfo, untilEos: Boolean) {
        var idle = 0
        while (true) {
            val i = enc.dequeueOutputBuffer(info, if (untilEos) DRAIN_TIMEOUT_US else 0)
            when {
                i == MediaCodec.INFO_TRY_AGAIN_LATER -> {
                    if (!untilEos) return
                    check(++idle <= MAX_IDLE) { "encoder video macet" }
                }
                i == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> gate.addVideoFormat(enc.outputFormat)
                i >= 0 -> {
                    idle = 0
                    val buf = enc.getOutputBuffer(i)!!
                    gate.write(true, buf, info)
                    enc.releaseOutputBuffer(i, false)
                    if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) return
                }
            }
        }
    }

    /** Mencampur audio timeline dan memberikannya ke encoder AAC dalam potongan kecil, menyusul waktu video. */
    private class AudioPump(
        private val enc: MediaCodec,
        private val gate: MuxerGate,
        private val tracks: List<MixTrack>,
        private val totalFrames: Long,
    ) {
        private val mixer = AudioMixer()
        private val info = MediaCodec.BufferInfo()
        private var done = 0L
        private var eosSent = false
        private var formatAdded = false
        private var finished = false

        /** Memberi encoder audio sampai frame ke-[untilFrame] (eksklusif), tanpa melewati total. */
        fun feedUntil(untilFrame: Long) {
            while (true) {
                val want = ExportPlan.nextAudioChunk(done, totalFrames, untilFrame, AUDIO_CHUNK)
                if (want == 0) return
                var idx = -1
                var idle = 0
                while (idx < 0) {
                    idx = enc.dequeueInputBuffer(DRAIN_TIMEOUT_US)
                    if (idx < 0) { drain(untilEos = false); check(++idle <= MAX_IDLE) { "encoder audio macet" } }
                }
                val buf = enc.getInputBuffer(idx)!!
                buf.clear()
                val n = minOf(want, buf.capacity() / Pcm.BYTES_PER_FRAME)
                val pcm = ShortArray(n * 2)
                mixer.mix(tracks, done, n, pcm)
                buf.order(ByteOrder.nativeOrder()).asShortBuffer().put(pcm)
                enc.queueInputBuffer(idx, 0, n * Pcm.BYTES_PER_FRAME, Pcm.frameToUs(done), 0)
                done += n
            }
        }

        /** Menandai akhir aliran audio (setelah semua frame diberikan). */
        fun finish() {
            if (eosSent) return
            var idx = -1
            var idle = 0
            while (idx < 0) {
                idx = enc.dequeueInputBuffer(DRAIN_TIMEOUT_US)
                if (idx < 0) { drain(untilEos = false); check(++idle <= MAX_IDLE) { "encoder audio macet" } }
            }
            enc.queueInputBuffer(idx, 0, 0, Pcm.frameToUs(done), MediaCodec.BUFFER_FLAG_END_OF_STREAM)
            eosSent = true
        }

        fun drain(untilEos: Boolean) {
            if (finished) return
            var idle = 0
            while (true) {
                val i = enc.dequeueOutputBuffer(info, if (untilEos) DRAIN_TIMEOUT_US else 0)
                when {
                    i == MediaCodec.INFO_TRY_AGAIN_LATER -> {
                        if (!untilEos) return
                        check(++idle <= MAX_IDLE) { "encoder audio macet" }
                    }
                    i == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> if (!formatAdded) { formatAdded = true; gate.addAudioFormat(enc.outputFormat) }
                    i >= 0 -> {
                        idle = 0
                        gate.write(false, enc.getOutputBuffer(i)!!, info)
                        enc.releaseOutputBuffer(i, false)
                        if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) { finished = true; return }
                    }
                }
            }
        }
    }
}
