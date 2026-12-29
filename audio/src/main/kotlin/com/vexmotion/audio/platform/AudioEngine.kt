package com.vexmotion.audio.platform

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTimestamp
import android.media.AudioTrack
import android.os.Process
import com.vexmotion.audio.AudioMixer
import com.vexmotion.audio.MixTrack
import com.vexmotion.audio.Pcm
import com.vexmotion.core.PlaybackFollower

/**
 * Pemutar audio preview. Mengikuti jam pemutar ([PlaybackFollower]): saat pemutaran dimulai, sebuah thread mencampur semua
 * [MixTrack] dengan [AudioMixer] blok demi blok dan menulisnya ke [AudioTrack] (mode stream). Karena keterlambatan keluaran
 * audio tidak diketahui, thread secara berkala membandingkan posisi yang benar-benar terdengar (dari `AudioTrack.getTimestamp`)
 * dengan jam pemutar dan mengoreksi selisih lebih dari [MAX_DRIFT_US]: menyisipkan senyap bila audio terlalu maju, atau
 * melompati sebagian bila tertinggal. Daftar sumber ([setTracks]) boleh diganti kapan saja, termasuk saat memutar (mis. saat
 * volume digeser); blok berikutnya langsung memakainya.
 */
class AudioEngine : PlaybackFollower {
    @Volatile private var tracks: List<MixTrack> = emptyList()
    private val lock = Any()
    private var worker: Worker? = null

    fun setTracks(list: List<MixTrack>) { tracks = list }

    override fun onPlay(positionUs: Long, clockUs: () -> Long) {
        synchronized(lock) {
            worker?.halt()
            worker = Worker(positionUs, clockUs).also { it.start() }
        }
    }

    override fun onPause() {
        synchronized(lock) { worker?.halt(); worker = null }
    }

    fun release() = onPause()

    private inner class Worker(private val startUs: Long, private val clock: () -> Long) : Thread("vex-audio") {
        @Volatile private var running = true
        @Volatile private var trackRef: AudioTrack? = null

        fun halt() {
            running = false
            // jeda + kosongkan buffer supaya write() yang sedang menunggu langsung kembali dan suara berhenti seketika
            trackRef?.let { runCatching { it.pause(); it.flush() } }
        }

        override fun run() {
            runCatching { Process.setThreadPriority(Process.THREAD_PRIORITY_URGENT_AUDIO) }
            val minBuf = AudioTrack.getMinBufferSize(Pcm.RATE, AudioFormat.CHANNEL_OUT_STEREO, AudioFormat.ENCODING_PCM_16BIT)
            if (minBuf <= 0) return
            val bufBytes = maxOf(minBuf, BLOCK_FRAMES * Pcm.BYTES_PER_FRAME * 4)
            val track = try {
                AudioTrack.Builder()
                    .setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build())
                    .setAudioFormat(AudioFormat.Builder().setSampleRate(Pcm.RATE).setEncoding(AudioFormat.ENCODING_PCM_16BIT).setChannelMask(AudioFormat.CHANNEL_OUT_STEREO).build())
                    .setBufferSizeInBytes(bufBytes)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()
            } catch (e: Exception) {
                return
            }
            if (track.state != AudioTrack.STATE_INITIALIZED) { track.release(); return }
            trackRef = track
            val mixer = AudioMixer()
            val block = ShortArray(BLOCK_FRAMES * 2)
            var mixFrame = Pcm.usToFrame(startUs) // frame timeline untuk blok berikutnya
            var queued = 0L                        // total frame yang sudah ditulis ke AudioTrack (termasuk senyap sisipan)
            var lastCheckNs = 0L
            try {
                fun writeBlock(): Boolean {
                    mixer.mix(tracks, mixFrame, BLOCK_FRAMES, block)
                    if (track.write(block, 0, block.size) < 0) return false
                    mixFrame += BLOCK_FRAMES
                    queued += BLOCK_FRAMES
                    return true
                }
                // isi setengah buffer dulu supaya pemutaran dimulai tanpa putus-putus
                val prefill = maxOf(1, bufBytes / Pcm.BYTES_PER_FRAME / BLOCK_FRAMES / 2)
                for (i in 0 until prefill) if (running && !writeBlock()) return
                if (!running) return
                track.play()
                val t0 = System.nanoTime()
                while (running) {
                    if (!writeBlock()) break
                    val now = System.nanoTime()
                    if (now - t0 > WARMUP_NS && now - lastCheckNs > CHECK_NS) {
                        lastCheckNs = now
                        val ts = AudioTimestamp()
                        if (track.getTimestamp(ts)) {
                            val elapsedFrames = (now - ts.nanoTime) * Pcm.RATE / 1_000_000_000L
                            val presented = ts.framePosition + elapsedFrames
                            val pending = (queued - presented).coerceAtLeast(0L)
                            val heardUs = Pcm.frameToUs(mixFrame - pending)
                            val drift = heardUs - clock()
                            if (drift > MAX_DRIFT_US) {
                                // audio terlalu maju: sisipkan senyap
                                var silence = Pcm.usToFrame(minOf(drift, MAX_FIX_US)).toInt()
                                val zeros = ShortArray(BLOCK_FRAMES * 2)
                                while (silence > 0 && running) {
                                    val n = minOf(silence, BLOCK_FRAMES)
                                    track.write(zeros, 0, n * 2)
                                    queued += n
                                    silence -= n
                                }
                            } else if (drift < -MAX_DRIFT_US) {
                                // audio tertinggal: lompati sebagian
                                mixFrame += Pcm.usToFrame(minOf(-drift, MAX_FIX_US))
                            }
                        }
                    }
                }
            } finally {
                runCatching { track.pause(); track.flush(); track.release() }
                trackRef = null
            }
        }
    }

    private companion object {
        const val BLOCK_FRAMES = 1024          // ~21 ms
        const val WARMUP_NS = 300_000_000L
        const val CHECK_NS = 500_000_000L
        const val MAX_DRIFT_US = 30_000L
        const val MAX_FIX_US = 300_000L
    }
}
