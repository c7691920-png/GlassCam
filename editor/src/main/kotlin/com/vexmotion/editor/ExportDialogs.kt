package com.vexmotion.editor

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.vexmotion.core.FrameRate
import com.vexmotion.export.ExportPlan
import com.vexmotion.export.ExportQuality
import com.vexmotion.export.ExportSettings
import com.vexmotion.media.EncoderSupport
import java.util.Locale
import kotlin.math.roundToInt

private fun fpsLabel(f: FrameRate): String {
    val v = f.num.toDouble() / f.den
    return if (f.den == 1) "${f.num} fps" else String.format(Locale.US, "%.2f fps", v)
}

internal fun formatDuration(us: Long): String {
    val s = (us / 1_000_000L).coerceAtLeast(0)
    return String.format(Locale.US, "%d:%02d", s / 60, s % 60)
}

private fun formatBytes(b: Long): String =
    if (b >= 1_048_576L) String.format(Locale.US, "%.1f MB", b / 1_048_576.0) else String.format(Locale.US, "%d KB", (b / 1024).coerceAtLeast(1))

/** Pilihan ekspor: ukuran, fps, kualitas, audio; menampilkan perkiraan ukuran berkas dan menonaktifkan kombinasi yang tidak didukung encoder. */
@Composable
fun ExportOptionsDialog(
    canvasW: Int,
    canvasH: Int,
    projectFps: FrameRate,
    durationUs: Long,
    hasAudio: Boolean,
    onDismiss: () -> Unit,
    onStart: (ExportSettings) -> Unit,
) {
    val sizes = remember(canvasW, canvasH) { ExportPlan.sizeOptions(canvasW, canvasH) }
    val fpsOptions = remember(projectFps) { ExportPlan.fpsOptions(projectFps) }
    var sizeIdx by remember { mutableIntStateOf(0) }
    var fpsIdx by remember(fpsOptions) { mutableIntStateOf(fpsOptions.indexOf(projectFps).coerceAtLeast(0)) }
    var quality by remember { mutableStateOf(ExportQuality.MEDIUM) }
    var audio by remember { mutableStateOf(true) }

    val size = sizes[sizeIdx.coerceIn(0, sizes.lastIndex)]
    val fps = fpsOptions[fpsIdx.coerceIn(0, fpsOptions.lastIndex)]
    val fpsInt = (fps.num.toDouble() / fps.den).roundToInt().coerceAtLeast(1)
    val supported = remember(size, fpsInt) { EncoderSupport.supportsAvc(size.width, size.height, fpsInt) }
    val settings = ExportSettings(size.width, size.height, fps, ExportPlan.videoBitrate(size.width, size.height, fps, quality), includeAudio = audio && hasAudio)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ekspor video (MP4)") },
        text = {
            Column(Modifier.fillMaxWidth()) {
                Text("Ukuran", style = MaterialTheme.typography.labelLarge)
                Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    sizes.forEachIndexed { i, o -> FilterChip(selected = i == sizeIdx, onClick = { sizeIdx = i }, label = { Text(o.label) }) }
                }
                Text("Kecepatan bingkai", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 8.dp))
                Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    fpsOptions.forEachIndexed { i, f -> FilterChip(selected = i == fpsIdx, onClick = { fpsIdx = i }, label = { Text(fpsLabel(f)) }) }
                }
                Text("Kualitas", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 8.dp))
                Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ExportQuality.entries.forEach { q -> FilterChip(selected = q == quality, onClick = { quality = q }, label = { Text(q.label) }) }
                }
                if (hasAudio) {
                    Row(Modifier.fillMaxWidth().padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("Sertakan audio", Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                        Switch(checked = audio, onCheckedChange = { audio = it })
                    }
                }
                Text(
                    "Durasi ${formatDuration(durationUs)}, perkiraan ukuran ${formatBytes(ExportPlan.estimatedBytes(durationUs, settings))}",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp),
                )
                if (!supported) {
                    Text("Perangkat ini tidak bisa meng-encode ukuran dan fps ini. Pilih yang lebih kecil.",
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 4.dp))
                }
            }
        },
        confirmButton = { TextButton(enabled = supported, onClick = { onStart(settings) }) { Text("Ekspor") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Batal") } },
    )
}

/** Kemajuan ekspor. Tidak bisa ditutup selain dengan membatalkan; menjaga proyek tidak berubah selama ekspor. */
@Composable
fun ExportProgressDialog(progress: Float, startedAtMs: Long, nowMs: Long, onCancel: () -> Unit) {
    val elapsed = (nowMs - startedAtMs).coerceAtLeast(0)
    val remaining = if (progress > 0.03f) (elapsed * (1f - progress) / progress).toLong() else -1L
    AlertDialog(
        onDismissRequest = {},
        title = { Text("Mengekspor video") },
        text = {
            Column(Modifier.fillMaxWidth()) {
                LinearProgressIndicator(progress = { progress.coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth())
                Text("${(progress * 100).roundToInt()}%", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 8.dp))
                Text(
                    if (remaining >= 0) "Sisa sekitar ${formatDuration(remaining * 1000)}" else "Menghitung sisa waktu...",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text("Biarkan aplikasi tetap terbuka dan layar menyala sampai selesai.",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp))
            }
        },
        confirmButton = { TextButton(onClick = onCancel) { Text("Batal") } },
    )
}

/** Hasil ekspor: berhasil (buka atau bagikan) atau gagal (pesan kesalahan). */
@Composable
fun ExportResultDialog(state: ExportUi, onDismiss: () -> Unit) {
    val ctx = LocalContext.current
    when (state) {
        is ExportUi.Done -> AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Ekspor selesai") },
            text = {
                Column(Modifier.fillMaxWidth()) {
                    Text("${state.name} (${formatBytes(state.bytes)}) disimpan.", style = MaterialTheme.typography.bodyMedium)
                    if (state.elapsedMs > 0 && state.videoUs > 0) {
                        val speed = state.videoUs / 1000.0 / state.elapsedMs
                        Text(
                            String.format(Locale.US, "Diekspor dalam %s (%.1fx waktu-nyata).", formatDuration(state.elapsedMs * 1000), speed),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    if (state.warnings.isNotEmpty()) {
                        Text("Catatan:", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 8.dp))
                        state.warnings.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { openVideo(ctx, state.uri); onDismiss() }) { Text("Buka") } },
            dismissButton = {
                Row {
                    TextButton(onClick = { shareVideo(ctx, state.uri) }) { Text("Bagikan") }
                    TextButton(onClick = onDismiss) { Text("Tutup") }
                }
            },
        )
        is ExportUi.Failed -> AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Ekspor gagal") },
            text = { Text(state.message, style = MaterialTheme.typography.bodyMedium) },
            confirmButton = { TextButton(onClick = onDismiss) { Text("Tutup") } },
        )
        else -> Unit
    }
}

private fun openVideo(ctx: android.content.Context, uri: Uri) {
    val i = Intent(Intent.ACTION_VIEW).setDataAndType(uri, "video/mp4").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    runCatching { ctx.startActivity(i) }
}

private fun shareVideo(ctx: android.content.Context, uri: Uri) {
    val send = Intent(Intent.ACTION_SEND).setType("video/mp4").putExtra(Intent.EXTRA_STREAM, uri).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    runCatching { ctx.startActivity(Intent.createChooser(send, "Bagikan video").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)) }
}

/** Pengaturan performa: proxy untuk preview dan info performa. */
@Composable
fun PerformanceDialog(useProxy: Boolean, showPerf: Boolean, onUseProxy: (Boolean) -> Unit, onShowPerf: (Boolean) -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Performa") },
        text = {
            Column(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Proxy untuk preview", style = MaterialTheme.typography.bodyMedium)
                        Text("Video 4K dibuatkan salinan kecil otomatis agar preview lancar. Ekspor tetap memakai video asli.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = useProxy, onCheckedChange = onUseProxy)
                }
                Row(Modifier.padding(top = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Tampilkan info performa", style = MaterialTheme.typography.bodyMedium)
                        Text("FPS preview, waktu menggambar, dan jumlah decoder di pojok preview.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = showPerf, onCheckedChange = onShowPerf)
                }
                val context = LocalContext.current
                val version = remember { appVersionLabel(context) }
                Text("VEXMOTION $version", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 16.dp))
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Tutup") } },
    )
}
