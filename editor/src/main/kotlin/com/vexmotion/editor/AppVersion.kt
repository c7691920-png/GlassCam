package com.vexmotion.editor

import android.content.Context
import android.os.Build

/** Label versi aplikasi, mis. "0.17.0-beta (18)", untuk tampilan dan laporan bug. "?" bila tidak bisa dibaca. */
fun appVersionLabel(context: Context): String = runCatching {
    val info = context.packageManager.getPackageInfo(context.packageName, 0)
    @Suppress("DEPRECATION")
    val code = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) info.longVersionCode else info.versionCode.toLong()
    "${info.versionName} ($code)"
}.getOrDefault("?")
