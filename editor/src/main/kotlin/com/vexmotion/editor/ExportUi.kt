package com.vexmotion.editor

import android.net.Uri

/** Keadaan ekspor yang ditampilkan antarmuka. */
sealed interface ExportUi {
    data object Idle : ExportUi
    data class Running(val progress: Float, val startedAtMs: Long) : ExportUi
    /** [elapsedMs] = lama ekspor, [videoUs] = durasi video; kecepatan = videoUs / (elapsedMs * 1000). */
    data class Done(val uri: Uri, val name: String, val bytes: Long, val warnings: List<String>, val elapsedMs: Long = 0, val videoUs: Long = 0) : ExportUi
    data class Failed(val message: String) : ExportUi
}
