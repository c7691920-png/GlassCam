package com.glasscam.app

import android.content.Context
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/** Pilihan tambahan watermark, dipakai preview, video, dan foto. */
object MarkOptions {
    var size by mutableIntStateOf(1)
    var date by mutableStateOf(true)
    var phone by mutableStateOf(true)
    var top by mutableStateOf(false)

    fun load(context: Context) {
        val p = context.getSharedPreferences("glasscam", 0)
        size = p.getInt("markSize", 1).coerceIn(0, 2)
        date = p.getBoolean("markDate", true)
        phone = p.getBoolean("markPhone", true)
        top = p.getBoolean("markTop", false)
    }

    fun save(context: Context) {
        context.getSharedPreferences("glasscam", 0).edit()
            .putInt("markSize", size).putBoolean("markDate", date)
            .putBoolean("markPhone", phone).putBoolean("markTop", top).apply()
    }
}

@Composable
fun MarkControls() {
    val context = LocalContext.current
    Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 4.dp), Arrangement.spacedBy(8.dp)) {
        Pill(listOf("Kecil", "Sedang", "Besar")[MarkOptions.size]) { MarkOptions.size = (MarkOptions.size + 1) % 3; MarkOptions.save(context) }
        Pill("Tanggal", MarkOptions.date) { MarkOptions.date = !MarkOptions.date; MarkOptions.save(context) }
        Pill("Nama HP", MarkOptions.phone) { MarkOptions.phone = !MarkOptions.phone; MarkOptions.save(context) }
        Pill(if (MarkOptions.top) "Atas" else "Bawah") { MarkOptions.top = !MarkOptions.top; MarkOptions.save(context) }
    }
}
