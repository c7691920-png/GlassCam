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
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.ui.graphics.vector.ImageVector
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

fun iconFor(label: String): ImageVector {
    val icons = listOf(
        "⚙" to Icons.Rounded.Settings, "LIVE" to Icons.Rounded.MotionPhotosOn, "Flash" to Icons.Rounded.FlashOn,
        "Timer" to Icons.Rounded.Timer, "16:9" to Icons.Rounded.AspectRatio, "4:3" to Icons.Rounded.AspectRatio,
        "Grid" to Icons.Rounded.GridOn, "3×3" to Icons.Rounded.GridOn, "Golden" to Icons.Rounded.GridOn,
        "Bidik" to Icons.Rounded.CenterFocusWeak, "Histogram" to Icons.Rounded.BarChart, "Scan" to Icons.Rounded.QrCodeScanner,
        "Filter" to Icons.Rounded.Palette, "Impor" to Icons.Rounded.FileUpload, "Watermark" to Icons.Rounded.BrandingWatermark,
        "WB" to Icons.Rounded.WbSunny, "AE/AF" to Icons.Rounded.Lock, "Burst" to Icons.Rounded.BurstMode,
        "Mirror" to Icons.Rounded.Flip, "Bagikan" to Icons.Rounded.Share, "♥" to Icons.Rounded.Favorite,
        "♡" to Icons.Rounded.FavoriteBorder, "Hapus" to Icons.Rounded.Delete, "Yakin" to Icons.Rounded.Delete,
        "+ Album" to Icons.Rounded.LibraryAdd, "Album" to Icons.Rounded.PhotoAlbum, "Pulihkan" to Icons.Rounded.Restore,
        "Semua" to Icons.Rounded.PhotoLibrary, "Favorit" to Icons.Rounded.Favorite, "Video" to Icons.Rounded.Videocam,
        "Dihapus" to Icons.Rounded.Delete, "Kamera" to Icons.Rounded.PhotoCamera, "‹" to Icons.Rounded.ArrowBack, "Sembunyi" to Icons.Rounded.VisibilityOff
    )
    // label timer berupa "3s" atau "10s"
    return icons.firstOrNull { label.startsWith(it.first) }?.second
        ?: if (label.endsWith("s")) Icons.Rounded.Timer else Icons.Rounded.Circle
}

private fun explain(label: String): String? = listOf(
    "LIVE" to "Foto Live: foto plus video pendek, dua file", "Timer" to "Jeda sebelum memotret", "Grid" to "Garis bantu komposisi",
    "Bidik" to "Tanda tengah layar", "Histogram" to "Grafik terang gelap, mode Foto", "Scan" to "Arahkan ke kode QR",
    "Filter" to "Diterapkan ke foto saat disimpan", "Impor" to "Pilih file LUT .cube", "Watermark" to "Tulisan pada foto dan video",
    "WB" to "Keseimbangan warna", "AE/AF" to "Kunci fokus dan terang di tengah", "Burst" to "Lima foto berurutan",
    "Mirror" to "Balik hasil kamera depan"
).firstOrNull { label.startsWith(it.first) }?.second

@Composable
fun MenuTile(text: String, active: Boolean = false, enabled: Boolean = true, onClick: () -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val color = if (!enabled) Color.Gray else if (active) Gold else Color.White
    Column(Modifier.width(76.dp).clickable {
        val message = if (enabled) explain(text) else "$text tidak bisa dipakai di mode atau HP ini"
        if (message != null) android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_SHORT).show()
        if (enabled) onClick()
    }, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(50.dp).glass(CircleShape).background(if (active) Gold.copy(alpha = .28f) else Color.Transparent), Alignment.Center) {
            Icon(iconFor(text), null, Modifier.size(22.dp), tint = color)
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
