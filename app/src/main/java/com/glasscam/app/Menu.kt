package com.glasscam.app

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Panel menu berisi tombol bulat berlabel. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MenuGrid(content: @Composable () -> Unit) {
    Box(Modifier.fillMaxWidth().padding(horizontal = 12.dp).glass(RoundedCornerShape(28.dp))
        .background(Color.Black.copy(alpha = .35f)).heightIn(max = 270.dp).verticalScroll(rememberScrollState()).padding(8.dp)) {
        FlowRow(Modifier.fillMaxWidth(), Arrangement.SpaceEvenly, Arrangement.spacedBy(8.dp), maxItemsInEachRow = 4) { content() }
    }
}

private fun symbol(label: String) = listOf(
    "LIVE" to "◎", "Flash" to "⚡", "Timer" to "⏱", "16:9" to "▭", "4:3" to "▢", "Grid" to "▦", "3×3" to "▦", "Golden" to "▦",
    "Bidik" to "＋", "Histogram" to "▁▅▇", "Scan" to "⌗", "Filter" to "◍", "Impor" to "⤓", "Watermark" to "▣",
    "WB" to "☀", "AE/AF" to "⊙", "Burst" to "❐", "Mirror" to "⇋", "⚙" to "⚙"
).firstOrNull { label.startsWith(it.first) || it.first == label }?.second
    ?: if (label.endsWith("s")) "⏱" else "•"

@Composable
fun MenuTile(text: String, active: Boolean = false, enabled: Boolean = true, onClick: () -> Unit) {
    val color = if (!enabled) Color.Gray else if (active) Gold else Color.White
    Column(Modifier.width(76.dp).clickable(enabled = enabled, onClick = onClick), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(50.dp).glass(CircleShape).background(if (active) Gold.copy(alpha = .28f) else Color.Transparent), Alignment.Center) {
            Text(symbol(text), color = color, fontSize = 18.sp)
        }
        Text(if (text == "⚙") "Pengaturan" else text, color = color, fontSize = 10.sp, textAlign = TextAlign.Center, maxLines = 2)
    }
}

/** Layar izin dengan centang per izin, muncul sebelum kamera dibuka. */
@Composable
fun PermissionList(context: Context, version: Int, onAsk: (String) -> Unit) {
    val items = buildList {
        add(Triple(Manifest.permission.CAMERA, "Kamera", "Untuk memotret dan merekam"))
        add(Triple(Manifest.permission.RECORD_AUDIO, "Mikrofon", "Untuk suara pada video"))
        if (Build.VERSION.SDK_INT < 29) add(Triple(Manifest.permission.WRITE_EXTERNAL_STORAGE, "Penyimpanan", "Untuk menyimpan hasil"))
    }
    Column(Modifier.fillMaxSize().background(Color.Black).systemBarsPadding().padding(24.dp),
        Arrangement.spacedBy(16.dp, Alignment.CenterVertically)) {
        Text("Izinkan akses.", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        items.forEach { (permission, name, why) ->
            val granted = remember(version) { context.checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(name, color = Color.White, fontSize = 16.sp)
                    Text(why, color = Color.Gray, fontSize = 12.sp)
                }
                if (granted) Text("✓", color = Gold, fontSize = 24.sp) else Pill("Izinkan") { onAsk(permission) }
            }
        }
        Text("Kalau dialog izin tidak muncul, buka Pengaturan HP → Aplikasi → GlassCam → Izin.", color = Color.Gray, fontSize = 11.sp)
    }
}
