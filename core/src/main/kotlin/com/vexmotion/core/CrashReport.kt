package com.vexmotion.core

import java.io.File

/** Menyusun teks laporan crash yang bisa dibagikan penguji. Murni, supaya bisa dites. */
object CrashReport {
    /** Batas panjang laporan: cukup untuk jejak panjang tetapi tetap bisa dibagikan lewat pesan. */
    const val MAX_CHARS = 16_000

    fun format(version: String, device: String, android: String, timeMillis: Long, thread: String, stack: String): String {
        val header = buildString {
            append("VEXMOTION ").append(version).append('\n')
            append("Perangkat: ").append(device).append('\n')
            append("Android: ").append(android).append('\n')
            append("Waktu (epoch ms): ").append(timeMillis).append('\n')
            append("Thread: ").append(thread).append("\n\n")
        }
        val room = MAX_CHARS - header.length
        if (stack.length <= room) return header + stack
        // awal jejak (jenis galat) dan bagian akhir (penyebab paling dasar, "Caused by") sama-sama penting: potong di tengah
        val marker = "\n... (dipotong) ...\n"
        val head = (room - marker.length) * 2 / 3
        val tail = room - marker.length - head
        return header + stack.take(head) + marker + stack.takeLast(tail)
    }
}

/** Menyimpan satu laporan crash terakhir di [dir]. Semua operasi aman gagal: pencatatan tidak boleh memperburuk crash. */
class CrashStore(private val dir: File) {
    private val file get() = File(dir, "last-crash.txt")

    fun write(report: String) {
        runCatching { dir.mkdirs(); file.writeText(report) }
    }

    /** Laporan terakhir, atau null bila tidak ada atau tidak bisa dibaca. */
    fun read(): String? = runCatching { file.takeIf { it.isFile }?.readText()?.takeIf { it.isNotBlank() } }.getOrNull()

    fun clear() {
        runCatching { file.delete() }
    }
}
