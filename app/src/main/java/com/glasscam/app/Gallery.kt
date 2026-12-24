package com.glasscam.app

import android.content.ContentUris
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.util.Size
import android.widget.Toast
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private data class Media(val uri: Uri, val video: Boolean, val date: Long, val name: String)

private fun load(activity: ComponentActivity): List<Media> {
    val result = mutableListOf<Media>()
    listOf(MediaStore.Images.Media.EXTERNAL_CONTENT_URI to false, MediaStore.Video.Media.EXTERNAL_CONTENT_URI to true).forEach { (table, video) ->
        activity.contentResolver.query(table, arrayOf(MediaStore.MediaColumns._ID, MediaStore.MediaColumns.DATE_ADDED, MediaStore.MediaColumns.DISPLAY_NAME),
            "${MediaStore.MediaColumns.DISPLAY_NAME} LIKE ?", arrayOf("GlassCam_%"), null)?.use {
            while (it.moveToNext()) result.add(Media(ContentUris.withAppendedId(table, it.getLong(0)), video, it.getLong(1), it.getString(2).substringBeforeLast('.')))
        }
    }
    return result.sortedBy { it.date } // terbaru di bawah seperti Foto iPhone
}

private fun thumbnail(activity: ComponentActivity, media: Media, px: Int = 360): Bitmap? = runCatching {
    // Layar penuh: baca file foto asli, bukan thumbnail, supaya tidak pecah
    if (!media.video && px > 1000 && Build.VERSION.SDK_INT >= 28)
        android.graphics.ImageDecoder.decodeBitmap(android.graphics.ImageDecoder.createSource(activity.contentResolver, media.uri)) { decoder, info, _ ->
            val longest = maxOf(info.size.width, info.size.height)
            if (longest > 4096) decoder.setTargetSize(info.size.width * 4096 / longest, info.size.height * 4096 / longest)
        }
    else if (Build.VERSION.SDK_INT >= 29) activity.contentResolver.loadThumbnail(media.uri, Size(px, px), null)
    else activity.contentResolver.openInputStream(media.uri)!!.use {
        BitmapFactory.decodeStream(it, null, BitmapFactory.Options().apply { inSampleSize = if (px > 1000) 2 else 8 })
    }
}.getOrNull()

private val Blue: Color get() = Gold

@Composable
private fun Picture(activity: ComponentActivity, media: Media, px: Int, scale: ContentScale, modifier: Modifier) {
    var image by remember(media.uri) { mutableStateOf<Bitmap?>(null) }
    LaunchedEffect(media.uri) { image = withContext(Dispatchers.IO) { thumbnail(activity, media, px) } }
    image?.let { Image(it.asImageBitmap(), null, modifier, contentScale = scale) }
}

@Composable
private fun Action(text: String, color: Color = Blue, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(modifier.clickable(onClick = onClick).padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        androidx.compose.material3.Icon(iconFor(text), text, Modifier.size(22.dp), tint = color)
        if (text != "♥" && text != "♡") Text(text.removePrefix("‹ "), color = color, fontSize = 11.sp)
    }
}

@Composable
fun GalleryScreen(activity: ComponentActivity, onClose: () -> Unit) {
    val prefs = remember { activity.getSharedPreferences("glasscam", 0) }
    var items by remember { mutableStateOf(emptyList<Media>()) }
    var favorites by remember { mutableStateOf(prefs.getStringSet("fav", emptySet())!!.toSet()) }
    var tab by remember { mutableIntStateOf(0) } // 0 semua, 1 favorit, 2 video
    var open by remember { mutableIntStateOf(-1) }
    var confirm by remember { mutableStateOf(false) }
    var version by remember { mutableIntStateOf(0) }
    var selecting by remember { mutableStateOf(false) }
    var picked by remember { mutableStateOf(emptySet<String>()) }
    fun stopSelecting() { selecting = false; picked = emptySet() }
    var newestFirst by remember { mutableStateOf(prefs.getBoolean("newestFirst", false)) }
    var slideshow by remember { mutableStateOf(false) }
    var info by remember { mutableStateOf<Media?>(null) }
    var confirmAll by remember { mutableStateOf(false) }
    var query by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val grid = rememberLazyGridState()
    var album by remember { mutableStateOf("") }
    var adding by remember { mutableStateOf<String?>(null) }
    // Sampah: disimpan sebagai "uri|waktuHapus", dibersihkan setelah 7 hari
    var trash by remember { mutableStateOf(prefs.getStringSet("trash", emptySet())!!.toSet()) }
    val trashed = trash.map { it.substringBeforeLast('|') }.toSet()
    fun saveTrash(next: Set<String>) { trash = next; prefs.edit().putStringSet("trash", next).apply() }
    LaunchedEffect(version) {
        val limit = System.currentTimeMillis() - 7L * 24 * 60 * 60 * 1000
        val expired = trash.filter { it.substringAfterLast('|').toLong() < limit }.toSet()
        withContext(Dispatchers.IO) {
            expired.forEach { runCatching { activity.contentResolver.delete(Uri.parse(it.substringBeforeLast('|')), null, null) } }
        }
        if (expired.isNotEmpty()) saveTrash(trash - expired)
        items = withContext(Dispatchers.IO) { load(activity) }
    }
    // Disembunyikan hanya di galeri GlassCam; file tetap ada di HP
    var hidden by remember { mutableStateOf(prefs.getStringSet("hidden", emptySet())!!.toSet()) }
    val alive = items.filter { it.uri.toString() !in trashed && it.uri.toString() !in hidden }
    fun toggleHidden(media: Media) {
        // Live Photo: foto dan klipnya disembunyikan bersama
        val keys = items.filter { it.uri == media.uri || (media.name.startsWith("GlassCam_LIVE_") && it.name == media.name) }
            .map { it.uri.toString() }.toSet()
        hidden = if (media.uri.toString() in hidden) hidden - keys else hidden + keys
        prefs.edit().putStringSet("hidden", hidden).apply()
    }
    val shown = when (tab) {
        1 -> alive.filter { it.uri.toString() in favorites }
        2 -> alive.filter { it.video }
        3 -> items.filter { it.uri.toString() in trashed }
        5 -> items.filter { it.uri.toString() in hidden && it.uri.toString() !in trashed }
        4 -> albumItems(prefs, album).let { set -> alive.filter { it.uri.toString() in set } }
        else -> alive
    }.let { list ->
        // Cari berdasarkan tanggal, contoh: "24 Desember" atau "2026"
        if (query.isBlank()) list else {
            val format = SimpleDateFormat("d MMMM yyyy", Locale("id"))
            list.filter { format.format(Date(it.date * 1000)).contains(query.trim(), ignoreCase = true) }
        }
    }.let { if (newestFirst) it.asReversed() else it }
    val months = remember(shown) {
        val format = SimpleDateFormat("MMMM yyyy", Locale("id"))
        shown.groupBy { format.format(Date(it.date * 1000)) }
    }
    adding?.let { AlbumDialog(prefs, it) { adding = null } }
    info?.let { m ->
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { info = null },
            title = { Text("Info") },
            text = {
                val date = SimpleDateFormat("d MMMM yyyy, HH.mm.ss", Locale("id")).format(Date(m.date * 1000))
                Text("Nama: ${m.name}\nJenis: ${if (m.video) "Video" else "Foto"}\nTanggal: $date\nResolusi: ${sizeText(activity, m.uri, m.video)}")
            },
            confirmButton = { androidx.compose.material3.TextButton({ info = null }) { Text("Tutup") } }
        )
    }
    LaunchedEffect(shown.size, tab, newestFirst) {
        if (shown.isNotEmpty()) grid.scrollToItem(if (newestFirst) 0 else shown.size + months.size - 1)
    }
    BackHandler { slideshow = false; if (open >= 0) open = -1 else if (selecting) stopSelecting() else onClose() }
    fun toast(t: String) = Toast.makeText(activity, t, Toast.LENGTH_SHORT).show()
    fun duplicate(media: Media) {
        scope.launch {
            val ok = withContext(Dispatchers.IO) {
                val cr = activity.contentResolver
                var target: Uri? = null
                runCatching {
                    val values = android.content.ContentValues().apply {
                        put(MediaStore.MediaColumns.DISPLAY_NAME, "GlassCam_${System.currentTimeMillis()}")
                        put(MediaStore.MediaColumns.MIME_TYPE, cr.getType(media.uri) ?: "image/jpeg")
                        if (Build.VERSION.SDK_INT >= 29) put(MediaStore.MediaColumns.RELATIVE_PATH, "Pictures/GlassCam")
                    }
                    val created = cr.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)!!
                    target = created
                    cr.openInputStream(media.uri)!!.use { input -> cr.openOutputStream(created)!!.use { input.copyTo(it) } }
                }.onFailure { target?.let { cr.delete(it, null, null) } }.isSuccess
            }
            toast(if (ok) "Foto diduplikat" else "Gagal menduplikat")
            if (ok) version++
        }
    }
    fun send(action: String, media: Media) {
        val type = if (media.video) "video/*" else "image/*"
        val intent = Intent(action).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        if (action == Intent.ACTION_SEND) intent.setType(type).putExtra(Intent.EXTRA_STREAM, media.uri)
        else intent.setDataAndType(media.uri, type)
        runCatching { activity.startActivity(Intent.createChooser(intent, "Pilih aplikasi")) }.onFailure { toast("Tidak ada aplikasi") }
    }

    Column(Modifier.fillMaxSize().background(Color.Black).pointerInput(Unit) { detectTapGestures { } }.systemBarsPadding()) {
        if (open >= 0 && shown.isNotEmpty()) {
            val pager = rememberPagerState(initialPage = open.coerceIn(0, shown.lastIndex)) { shown.size }
            val media = shown[pager.currentPage.coerceIn(0, shown.lastIndex)]
            val key = media.uri.toString()
            LaunchedEffect(pager.currentPage) { confirm = false; open = pager.currentPage }
            // Slideshow: pindah tiap 3 detik, kembali ke awal setelah yang terakhir
            LaunchedEffect(slideshow, pager.settledPage) {
                if (slideshow) { delay(3000); pager.animateScrollToPage((pager.settledPage + 1) % shown.size) }
            }
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                Pill("‹") { slideshow = false; open = -1 }
                Text(SimpleDateFormat("d MMM yyyy  HH.mm", Locale("id")).format(Date(media.date * 1000)), color = Color.White, fontSize = 13.sp, modifier = Modifier.padding(12.dp))
            }
            Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp).horizontalScroll(rememberScrollState()), Arrangement.spacedBy(8.dp)) {
                if (tab != 3) Pill(if (key in hidden) "Tampilkan" else "Sembunyikan") {
                    slideshow = false; toggleHidden(media); open = -1
                }
                if (!media.video && tab != 3) Pill("Duplikat") { slideshow = false; duplicate(media) }
                Pill("Info") { slideshow = false; info = media }
                Pill(if (slideshow) "Stop" else "Slideshow", slideshow) { slideshow = !slideshow }
            }
            HorizontalPager(pager, Modifier.weight(1f).fillMaxWidth()) { page ->
                val m = shown.getOrNull(page) ?: return@HorizontalPager
                Box(Modifier.fillMaxSize(), Alignment.Center) {
                    var scale by remember { mutableFloatStateOf(1f) }
                    Picture(activity, m, 2048, ContentScale.Fit, Modifier.fillMaxSize()
                        .pointerInput(Unit) {
                            awaitEachGesture {
                                awaitFirstDown(requireUnconsumed = false)
                                do {
                                    val event = awaitPointerEvent()
                                    if (event.changes.size > 1) {
                                        scale = (scale * event.calculateZoom()).coerceIn(1f, 4f)
                                        event.changes.forEach { it.consume() }
                                    }
                                } while (event.changes.any { it.pressed })
                            }
                        }
                        .graphicsLayer(scaleX = scale, scaleY = scale))
                    val clipUri = if (!m.video && m.name.startsWith("GlassCam_LIVE_")) items.firstOrNull { it.video && it.name == m.name }?.uri else null
                    if (clipUri != null) {
                        var playing by remember { mutableStateOf(false) }
                        Box(Modifier.fillMaxSize().pointerInput(Unit) {
                            detectTapGestures(onLongPress = { playing = true }, onPress = { tryAwaitRelease(); playing = false })
                        })
                        androidx.compose.animation.AnimatedVisibility(playing, enter = androidx.compose.animation.fadeIn(), exit = androidx.compose.animation.fadeOut()) {
                            androidx.compose.ui.viewinterop.AndroidView({ context ->
                                android.widget.VideoView(context).apply {
                                    setVideoURI(clipUri)
                                    setOnPreparedListener { player -> player.isLooping = true; start() }
                                }
                            })
                        }
                        Text("◎ LIVE · tahan untuk memutar", color = Color.White, fontSize = 12.sp,
                            modifier = Modifier.align(Alignment.TopStart).padding(12.dp).glass(androidx.compose.foundation.shape.CircleShape).padding(10.dp))
                    }
                    if (m.video) Text("▶", color = Color.White, fontSize = 56.sp, modifier = Modifier.clickable { send(Intent.ACTION_VIEW, m) })
                }
            }
            Row(Modifier.fillMaxWidth().padding(12.dp).glass(androidx.compose.foundation.shape.CircleShape), Arrangement.SpaceEvenly) {
                Action("+ Album") { adding = key }
                Action("Bagikan") { send(Intent.ACTION_SEND, media) }
                Action(if (key in favorites) "♥" else "♡") {
                    favorites = if (key in favorites) favorites - key else favorites + key
                    prefs.edit().putStringSet("fav", favorites).apply()
                }
                if (tab == 3) Action("Pulihkan") {
                    saveTrash(trash.filterNot { it.substringBeforeLast('|') == key }.toSet()); open = -1
                }
                Action(if (tab != 3) "Hapus" else if (confirm) "Yakin?" else "Hapus permanen", if (confirm) Color.Red else Blue) {
                    if (tab != 3) { saveTrash(trash + "$key|${System.currentTimeMillis()}"); open = -1 }
                    else if (!confirm) confirm = true
                    else {
                        runCatching { activity.contentResolver.delete(media.uri, null, null) }.onFailure { toast("Tidak bisa dihapus") }
                        saveTrash(trash.filterNot { it.substringBeforeLast('|') == key }.toSet())
                        open = -1; confirm = false; version++
                    }
                }
            }
        } else {
            Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                Text(listOf("Pustaka", "Favorit", "Video", "Baru Dihapus", "Album", "Tersembunyi")[tab], color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(12.dp))
                Row(Modifier.padding(end = 12.dp), Arrangement.spacedBy(8.dp)) {
                    Pill(if (selecting) "Batal" else "Pilih") { if (selecting) stopSelecting() else selecting = true }
                    Pill("Kamera", onClick = onClose)
                }
            }
            Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp), Arrangement.spacedBy(8.dp)) {
                Pill(if (newestFirst) "Terbaru di atas" else "Terbaru di bawah") {
                    newestFirst = !newestFirst
                    prefs.edit().putBoolean("newestFirst", newestFirst).apply()
                }
                if (tab == 3 && shown.isNotEmpty() && query.isBlank()) {
                    Pill("Pulihkan semua") { saveTrash(emptySet()); confirmAll = false; stopSelecting() }
                    Pill(if (confirmAll) "Yakin hapus?" else "Hapus semua", confirmAll) {
                        if (!confirmAll) confirmAll = true
                        else {
                            val failed = shown.filter {
                                runCatching { activity.contentResolver.delete(it.uri, null, null) }.isFailure
                            }.map { it.uri.toString() }.toSet()
                            // Yang gagal dihapus tetap berada di Baru Dihapus
                            saveTrash(trash.filter { it.substringBeforeLast('|') in failed }.toSet())
                            if (failed.isNotEmpty()) toast("${failed.size} tidak bisa dihapus")
                            confirmAll = false; stopSelecting(); version++
                        }
                    }
                }
            }
            androidx.compose.material3.OutlinedTextField(query, { query = it.take(20); stopSelecting(); confirmAll = false },
                singleLine = true, placeholder = { Text("Cari tanggal, mis. Desember", color = Color.Gray) },
                textStyle = androidx.compose.ui.text.TextStyle(color = Color.White),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp))
            if (tab == 4) Row(Modifier.horizontalScroll(rememberScrollState()).padding(8.dp), Arrangement.spacedBy(8.dp)) {
                albumNames(prefs).forEach { name -> Pill(name, album == name) { album = name } }
                if (albumNames(prefs).isEmpty()) Text("Buka foto lalu ketuk + Album", color = Color.Gray)
            }
            LazyVerticalGrid(GridCells.Fixed(4), Modifier.weight(1f), grid) {
                months.forEach { (month, list) ->
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Text(month, color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(12.dp))
                    }
                    items(list, key = { it.uri.toString() }) { media ->
                        Box(Modifier.aspectRatio(1f).padding(.75.dp).animateItem().background(Color.DarkGray).clickable {
                            val k = media.uri.toString()
                            if (!selecting) open = shown.indexOf(media)
                            else picked = if (k in picked) picked - k else picked + k
                        }) {
                            Picture(activity, media, 360, ContentScale.Crop, Modifier.fillMaxSize())
                            if (media.uri.toString() in picked) Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = .5f)), Alignment.Center) {
                                Text("✓", color = Blue, fontSize = 28.sp)
                            }
                            if (media.video) Text("▶", color = Color.White, modifier = Modifier.align(Alignment.BottomEnd).padding(4.dp))
                            if (media.uri.toString() in favorites) Text("♥", color = Color.White, modifier = Modifier.align(Alignment.BottomStart).padding(4.dp))
                        }
                    }
                }
            }
            if (shown.isEmpty()) Text("Belum ada foto atau video", color = Color.Gray, modifier = Modifier.padding(24.dp))
            androidx.compose.animation.AnimatedVisibility(selecting && picked.isNotEmpty()) {
                Row(Modifier.fillMaxWidth().padding(8.dp), Arrangement.SpaceEvenly, Alignment.CenterVertically) {
                    Pill("Bagikan") {
                        val intent = Intent(Intent.ACTION_SEND_MULTIPLE).setType("*/*")
                            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            .putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(picked.map { Uri.parse(it) }))
                        runCatching { activity.startActivity(Intent.createChooser(intent, "Bagikan")) }
                    }
                    Text("${picked.size} dipilih", color = Color.White)
                    if (tab != 3) Pill("Hapus") {
                        val now = System.currentTimeMillis()
                        saveTrash(trash + picked.map { "$it|$now" })
                        stopSelecting()
                    }
                }
            }
            Row(Modifier.fillMaxWidth().padding(12.dp).glass(androidx.compose.foundation.shape.CircleShape), Arrangement.SpaceEvenly) {
                listOf("Semua", "Favorit", "Video", "Dihapus", "Album", "Sembunyi").forEachIndexed { i, name ->
                    Action(name, if (tab == i) Blue else Color.Gray) { tab = i; confirmAll = false; stopSelecting() }
                }
            }
        }
    }
}
