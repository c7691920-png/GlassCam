package com.vexmotion.audio

import java.io.File

enum class AudioStatus { PENDING, READY, NONE, FAILED }

/**
 * Cache audio hasil dekode: per media satu berkas PCM mentah ([Pcm]) dan satu ringkasan bentuk gelombang, atau penanda bahwa
 * media tidak punya trek audio. Disimpan di folder cache aplikasi (boleh dihapus sistem; akan didekode ulang). Berkas ditulis
 * sebagai `.tmp` lalu diganti nama, jadi berkas yang setengah jadi tidak pernah terbaca sebagai siap.
 */
class AudioCache(private val dir: File) {
    private val readers = HashMap<String, FilePcmReader>()
    private val waves = HashMap<String, WaveformPeaks>()

    fun pcmFile(key: String) = File(dir, "$key.pcm")
    fun tmpFile(key: String) = File(dir, "$key.pcm.tmp")
    private fun waveFile(key: String) = File(dir, "$key.wf")
    private fun noneFile(key: String) = File(dir, "$key.none")

    /** Status menurut isi disk; null bila belum pernah diproses. */
    fun statusOnDisk(key: String): AudioStatus? = when {
        pcmFile(key).exists() && waveFile(key).exists() -> AudioStatus.READY
        noneFile(key).exists() -> AudioStatus.NONE
        else -> null
    }

    /** Menerima hasil dekode di [tmpFile]: ganti nama menjadi berkas siap dan bangun ringkasan bentuk gelombang. */
    @Synchronized
    fun publish(key: String) {
        dir.mkdirs()
        forget(key)
        val tmp = tmpFile(key)
        val pcm = pcmFile(key)
        pcm.delete()
        check(tmp.renameTo(pcm)) { "gagal memindahkan hasil dekode" }
        val wf = FilePcmReader(pcm).use { WaveformPeaks.build(it) }
        val wfTmp = File(dir, "$key.wf.tmp")
        wfTmp.writeBytes(wf.toBytes())
        check(wfTmp.renameTo(waveFile(key))) { "gagal menyimpan bentuk gelombang" }
    }

    /** Menandai media tanpa trek audio supaya tidak dicoba lagi. */
    @Synchronized
    fun markNone(key: String) {
        dir.mkdirs()
        forget(key)
        noneFile(key).writeBytes(ByteArray(0))
    }

    @Synchronized
    fun reader(key: String): PcmReader? {
        if (statusOnDisk(key) != AudioStatus.READY) return null
        return readers.getOrPut(key) { FilePcmReader(pcmFile(key)) }
    }

    @Synchronized
    fun waveform(key: String): WaveformPeaks? {
        if (statusOnDisk(key) != AudioStatus.READY) return null
        waves[key]?.let { return it }
        val wf = WaveformPeaks.fromBytes(waveFile(key).readBytes()) ?: return null
        waves[key] = wf
        return wf
    }

    /** Menghapus semua berkas cache media ini (mis. media dihapus dari proyek). */
    @Synchronized
    fun delete(key: String) {
        forget(key)
        listOf(pcmFile(key), tmpFile(key), waveFile(key), File(dir, "$key.wf.tmp"), noneFile(key)).forEach { it.delete() }
    }

    private fun forget(key: String) {
        readers.remove(key)?.close()
        waves.remove(key)
    }
}
