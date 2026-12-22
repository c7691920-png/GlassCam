package com.glasscam.app

import android.graphics.*
import android.provider.MediaStore
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.*
import kotlinx.coroutines.*

/** Edit tidak merusak: hasil disimpan sebagai salinan baru. */
@Composable
fun PhotoEditor(media: Media, done: (Boolean) -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var light by remember { mutableFloatStateOf(0f) }
    var contrast by remember { mutableFloatStateOf(1f) }
    var saturation by remember { mutableFloatStateOf(1f) }
    var turns by remember { mutableIntStateOf(0) }
    var filter by remember { mutableStateOf(PhotoFilter.NATURAL) }
    var saving by remember { mutableStateOf(false) }
    val source by produceState<Bitmap?>(null, media.uri) { value = withContext(Dispatchers.IO) { loadPhoto(context, media.uri, 4096) } }
    val turned = remember(source, turns) {
        source?.let { Bitmap.createBitmap(it, 0, 0, it.width, it.height, Matrix().apply { postRotate(turns * 90f) }, true) }
    }
    fun matrix(): ColorMatrix {
        val shift = light + 128f * (1f - contrast)
        val result = ColorMatrix().apply { setSaturation(saturation) }
        result.postConcat(ColorMatrix(floatArrayOf(contrast,0f,0f,0f,shift, 0f,contrast,0f,0f,shift, 0f,0f,contrast,0f,shift, 0f,0f,0f,1f,0f)))
        filter.matrix()?.let { result.postConcat(it) }
        return result
    }
    fun save() {
        val bitmap = turned ?: return
        val color = ColorMatrixColorFilter(matrix())
        saving = true
        scope.launch {
            val ok = withContext(Dispatchers.IO) {
                try {
                    val out = Bitmap.createBitmap(bitmap.width, bitmap.height, Bitmap.Config.ARGB_8888)
                    Canvas(out).drawBitmap(bitmap, 0f, 0f, Paint(Paint.FILTER_BITMAP_FLAG).apply { colorFilter = color })
                    val r = context.contentResolver
                    val target = r.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, mediaValues("image/jpeg", "DCIM/GlassCam"))!!
                    r.openOutputStream(target)!!.use { out.compress(Bitmap.CompressFormat.JPEG, 95, it) }
                } catch (e: Exception) { false } catch (e: OutOfMemoryError) { false }
            }
            saving = false
            Toast.makeText(context, if (ok) "Salinan tersimpan" else "Gagal menyimpan", Toast.LENGTH_SHORT).show()
            if (ok) done(true)
        }
    }
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Box(Modifier.weight(1f).fillMaxWidth()) {
            turned?.let {
                Image(it.asImageBitmap(), "Pratinjau", Modifier.fillMaxSize(), contentScale = ContentScale.Fit,
                    colorFilter = androidx.compose.ui.graphics.ColorFilter.colorMatrix(androidx.compose.ui.graphics.ColorMatrix(matrix().array)))
            }
        }
        Text("Cahaya", color = androidx.compose.ui.graphics.Color.White, fontSize = 12.sp)
        Slider(light, { light = it }, valueRange = -80f..80f)
        Text("Kontras", color = androidx.compose.ui.graphics.Color.White, fontSize = 12.sp)
        Slider(contrast, { contrast = it }, valueRange = .5f..1.5f)
        Text("Saturasi", color = androidx.compose.ui.graphics.Color.White, fontSize = 12.sp)
        Slider(saturation, { saturation = it }, valueRange = 0f..2f)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            GlassChip(filter.title) { filter = PhotoFilter.entries[(filter.ordinal + 1) % PhotoFilter.entries.size] }
            GlassChip("Putar") { turns = (turns + 1) % 4 }
            GlassChip("Asli") { light = 0f; contrast = 1f; saturation = 1f; turns = 0; filter = PhotoFilter.NATURAL }
        }
        Row(Modifier.padding(top = 8.dp), Arrangement.spacedBy(6.dp)) {
            GlassChip("Batal") { done(false) }
            GlassChip(if (saving) "Menyimpan..." else "Simpan") { if (!saving) save() }
        }
    }
}
