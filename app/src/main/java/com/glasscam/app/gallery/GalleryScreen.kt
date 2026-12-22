package com.glasscam.app

import android.content.Intent
import android.text.format.DateFormat
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun GalleryScreen(close: () -> Unit) {
    val context = LocalContext.current
    var version by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<Media?>(null) }
    var editing by remember { mutableStateOf(false) }
    var confirm by remember { mutableStateOf(false) }
    val all by produceState(emptyList<Media>(), version) { value = withContext(Dispatchers.IO) { loadMedia(context) } }
    fun back() {
        confirm = false
        if (editing) editing = false else if (selected != null) selected = null else close()
    }
    BackHandler { back() }

    Box(Modifier.fillMaxSize().background(Ink).clickable(remember { androidx.compose.foundation.interaction.MutableInteractionSource() }, null) {}.systemBarsPadding()) {
        val m = selected
        if (m == null) {
            Column {
                GlassChip("Kembali", Modifier.padding(12.dp)) { close() }
                if (all.isEmpty()) Text("Belum ada foto atau video.", Modifier.padding(16.dp), Color.White)
                LazyVerticalGrid(GridCells.Adaptive(110.dp), horizontalArrangement = Arrangement.spacedBy(2.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    all.groupBy { DateFormat.format("d MMMM yyyy", it.added * 1000).toString() }.forEach { (day, list) ->
                        item(span = { GridItemSpan(maxLineSpan) }) { Text(day, Modifier.padding(12.dp), Color.White, 15.sp) }
                        items(list, key = { it.uri.toString() }) { media ->
                            Box(Modifier.aspectRatio(1f).clickable { selected = media }, Alignment.BottomEnd) {
                                val thumb by produceState<android.graphics.Bitmap?>(null, media.uri) {
                                    value = withContext(Dispatchers.IO) { thumbnail(context, media) }
                                }
                                thumb?.let { Image(it.asImageBitmap(), media.name, Modifier.fillMaxSize(), contentScale = ContentScale.Crop) }
                                if (media.video) Text("▶", Modifier.padding(6.dp), Color.White)
                            }
                        }
                    }
                }
            }
        } else if (editing) {
            PhotoEditor(m) { saved -> editing = false; if (saved) { selected = null; version++ } }
        } else {
            val photo by produceState<android.graphics.Bitmap?>(null, m.uri) {
                value = withContext(Dispatchers.IO) { if (m.video) thumbnail(context, m) else loadPhoto(context, m.uri, 2048) }
            }
            photo?.let { Image(it.asImageBitmap(), m.name, Modifier.fillMaxSize(), contentScale = ContentScale.Fit) }
            Text("${m.name}\n${DateFormat.format("d MMM yyyy, HH:mm", m.added * 1000)} · ${"%.1f".format(m.size / 1e6)} MB",
                Modifier.align(Alignment.TopCenter).padding(12.dp), Color.White, 12.sp)
            Row(Modifier.align(Alignment.BottomCenter).padding(12.dp), Arrangement.spacedBy(8.dp)) {
                GlassChip("Kembali") { back() }
                if (m.video) GlassChip("Putar") {
                    try {
                        context.startActivity(Intent(Intent.ACTION_VIEW).setDataAndType(m.uri, "video/mp4")
                            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION))
                    } catch (e: android.content.ActivityNotFoundException) {
                        Toast.makeText(context, "Tidak ada pemutar video", Toast.LENGTH_SHORT).show()
                    }
                } else GlassChip("Edit") { editing = true }
                GlassChip("Bagikan") {
                    val send = Intent(Intent.ACTION_SEND).setType(if (m.video) "video/mp4" else "image/jpeg")
                        .putExtra(Intent.EXTRA_STREAM, m.uri).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    context.startActivity(Intent.createChooser(send, "Bagikan"))
                }
                GlassChip(if (confirm) "Yakin?" else "Hapus", active = confirm) {
                    if (!confirm) confirm = true else {
                        val ok = try { context.contentResolver.delete(m.uri, null, null) > 0 } catch (e: SecurityException) { false }
                        if (!ok) Toast.makeText(context, "Tidak bisa dihapus dari sini", Toast.LENGTH_SHORT).show()
                        confirm = false; selected = null; version++
                    }
                }
            }
        }
    }
}
