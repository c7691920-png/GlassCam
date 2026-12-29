package com.vexmotion.audio.platform

import android.media.AudioFormat
import android.media.MediaCodec
import android.media.MediaExtractor
import android.media.MediaFormat
import com.vexmotion.audio.AudioCache
import com.vexmotion.audio.Pcm
import com.vexmotion.audio.PcmConverter
import java.io.BufferedOutputStream
import java.io.File
import java.io.FileOutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Mendekode trek audio pertama sebuah berkas (audio murni, atau video yang punya trek audio) menjadi PCM berformat [Pcm]
 * di [AudioCache]. Format keluaran decoder apa pun (mono/stereo/lebih, laju sampel apa pun, 16-bit atau float) diubah oleh
 * [PcmConverter]. Dipanggil dari thread latar; memblokir sampai selesai.
 */
object AudioDecoder {
    private const val TIMEOUT_US = 10_000L
    private const val MAX_IDLE_LOOPS = 300 // ~3 detik tanpa kemajuan setelah masukan habis: anggap macet

    /**
     * true = selesai dan [cache] siap dipakai untuk [key]; false = berkas tidak punya trek audio (dicatat di cache).
     * Melempar bila decoder gagal atau [isCancelled] menjadi true (hasil setengah jadi dibuang).
     */
    fun decodeInto(cache: AudioCache, key: String, src: File, isCancelled: () -> Boolean = { false }): Boolean {
        val extractor = MediaExtractor()
        var codec: MediaCodec? = null
        val tmp = cache.tmpFile(key)
        tmp.parentFile?.mkdirs()
        var out: BufferedOutputStream? = null
        var finished = false
        try {
            extractor.setDataSource(src.path)
            var track = -1
            var format: MediaFormat? = null
            for (i in 0 until extractor.trackCount) {
                val f = extractor.getTrackFormat(i)
                if (f.getString(MediaFormat.KEY_MIME)?.startsWith("audio/") == true) { track = i; format = f; break }
            }
            if (track < 0 || format == null) { cache.markNone(key); return false }
            extractor.selectTrack(track)
            val c = MediaCodec.createDecoderByType(format.getString(MediaFormat.KEY_MIME)!!)
            codec = c
            c.configure(format, null, null, 0)
            c.start()

            var rate = format.getInteger(MediaFormat.KEY_SAMPLE_RATE)
            var channels = format.getInteger(MediaFormat.KEY_CHANNEL_COUNT)
            var floatOut = false
            var conv = PcmConverter(rate, channels)
            out = BufferedOutputStream(FileOutputStream(tmp), 1 shl 16)
            val info = MediaCodec.BufferInfo()
            var inputDone = false
            var outputDone = false
            var idle = 0
            while (!outputDone) {
                check(!isCancelled()) { "dekode dibatalkan" }
                if (!inputDone) {
                    val i = c.dequeueInputBuffer(TIMEOUT_US)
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
                val o = c.dequeueOutputBuffer(info, TIMEOUT_US)
                when {
                    o == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> {
                        val nf = c.outputFormat
                        rate = nf.getInteger(MediaFormat.KEY_SAMPLE_RATE)
                        channels = nf.getInteger(MediaFormat.KEY_CHANNEL_COUNT)
                        floatOut = nf.containsKey(MediaFormat.KEY_PCM_ENCODING) && nf.getInteger(MediaFormat.KEY_PCM_ENCODING) == AudioFormat.ENCODING_PCM_FLOAT
                        conv = PcmConverter(rate, channels)
                        idle = 0
                    }
                    o >= 0 -> {
                        idle = 0
                        if (info.size > 0) {
                            val buf = c.getOutputBuffer(o)!!
                            buf.position(info.offset)
                            buf.limit(info.offset + info.size)
                            buf.order(ByteOrder.nativeOrder())
                            val shorts = toShorts(buf, floatOut)
                            val frames = shorts.size / channels
                            if (frames > 0) writeLe(out, conv.feed(shorts, frames))
                        }
                        c.releaseOutputBuffer(o, false)
                        if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) outputDone = true
                    }
                    else -> if (inputDone && ++idle > MAX_IDLE_LOOPS) error("decoder audio macet")
                }
            }
            out.flush()
            out.close()
            out = null
            cache.publish(key)
            finished = true
            return true
        } finally {
            runCatching { out?.close() }
            runCatching { codec?.stop() }
            runCatching { codec?.release() }
            runCatching { extractor.release() }
            if (!finished) tmp.delete()
        }
    }

    private fun toShorts(buf: ByteBuffer, floatOut: Boolean): ShortArray {
        if (floatOut) {
            val fb = buf.asFloatBuffer()
            return ShortArray(fb.remaining()) { (fb.get() * 32767f).toInt().coerceIn(-32768, 32767).toShort() }
        }
        val sb = buf.asShortBuffer()
        return ShortArray(sb.remaining()).also { sb.get(it) }
    }

    private fun writeLe(out: BufferedOutputStream, shorts: ShortArray) {
        val bb = ByteBuffer.allocate(shorts.size * 2).order(ByteOrder.LITTLE_ENDIAN)
        bb.asShortBuffer().put(shorts)
        out.write(bb.array())
    }
}
