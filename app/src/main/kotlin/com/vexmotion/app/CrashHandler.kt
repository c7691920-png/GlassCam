package com.vexmotion.app

import android.app.Application
import android.os.Build
import com.vexmotion.core.CrashReport
import com.vexmotion.core.CrashStore
import com.vexmotion.editor.appVersionLabel
import java.io.File
import kotlin.system.exitProcess

/**
 * Mencatat crash yang tidak tertangani ke berkas lokal supaya penguji bisa membagikannya tanpa logcat. Tidak ada yang
 * dikirim otomatis (aplikasi tidak punya izin internet); laporan hanya keluar bila pengguna menekan Bagikan.
 */
object CrashHandler {
    fun store(app: Application) = CrashStore(File(app.filesDir, "crash"))

    fun install(app: Application) {
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        val store = store(app)
        val version = appVersionLabel(app)
        Thread.setDefaultUncaughtExceptionHandler { thread, error ->
            runCatching {
                store.write(
                    CrashReport.format(
                        version, "${Build.MANUFACTURER} ${Build.MODEL}", "${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})",
                        System.currentTimeMillis(), thread.name, error.stackTraceToString(),
                    ),
                )
            }
            // serahkan ke penangan bawaan Android supaya perilaku crash (dialog sistem, proses dihentikan) tetap sama
            previous?.uncaughtException(thread, error) ?: exitProcess(2)
        }
    }
}
