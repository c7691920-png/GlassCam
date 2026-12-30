package com.vexmotion.audio

import java.io.Closeable
import java.io.File
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.nio.ByteOrder

/** Sumber PCM berformat [Pcm] yang bisa dibaca di posisi mana pun. */
interface PcmReader {
    /** Jumlah frame. */
    val frames: Long

    /**
     * Membaca hingga [count] frame mulai frame ke-[frame] ke [out] (selang-seling, mulai indeks [outOffset]). Mengembalikan
     * jumlah frame yang terbaca (kurang dari [count] bila melewati akhir sumber; 0 bila [frame] di luar rentang).
     */
    fun read(frame: Long, out: ShortArray, outOffset: Int, count: Int): Int
}

/** PCM di memori (untuk tes dan potongan pendek). */
class ShortArrayPcmReader(private val data: ShortArray) : PcmReader {
    override val frames: Long get() = (data.size / 2).toLong()
    override fun read(frame: Long, out: ShortArray, outOffset: Int, count: Int): Int {
        if (frame < 0 || frame >= frames || count <= 0) return 0
        val n = minOf(count.toLong(), frames - frame).toInt()
        System.arraycopy(data, (frame * 2).toInt(), out, outOffset, n * 2)
        return n
    }
}

/** PCM dari berkas mentah (little-endian) hasil dekode; dibaca langsung dari disk, tanpa memuat seluruhnya ke memori. */
class FilePcmReader(file: File) : PcmReader, Closeable {
    private val raf = RandomAccessFile(file, "r")
    override val frames: Long = file.length() / Pcm.BYTES_PER_FRAME
    private var tmp = ByteArray(4096 * Pcm.BYTES_PER_FRAME)

    @Synchronized
    override fun read(frame: Long, out: ShortArray, outOffset: Int, count: Int): Int {
        if (frame < 0 || frame >= frames || count <= 0) return 0
        val n = minOf(count.toLong(), frames - frame).toInt()
        val bytes = n * Pcm.BYTES_PER_FRAME
        if (tmp.size < bytes) tmp = ByteArray(bytes)
        raf.seek(frame * Pcm.BYTES_PER_FRAME)
        raf.readFully(tmp, 0, bytes)
        ByteBuffer.wrap(tmp, 0, bytes).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(out, outOffset, n * 2)
        return n
    }

    override fun close() = raf.close()
}
