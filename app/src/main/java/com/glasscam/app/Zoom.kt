package com.glasscam.app

import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.util.Size
import androidx.activity.ComponentActivity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.*

/** Tombol zoom bulat; geser ke samping untuk memunculkan roda zoom. */
@Composable
fun ZoomControl(zoom: Float, min: Float, max: Float, modifier: Modifier, onZoom: (Float) -> Unit) {
    var dragging by remember { mutableStateOf(false) }
    val current by rememberUpdatedState(zoom)
    val low by rememberUpdatedState(min)
    val high by rememberUpdatedState(max)
    val send by rememberUpdatedState(onZoom)
    Column(
        modifier.fillMaxWidth().pointerInput(Unit) {
            var value = 1f
            detectHorizontalDragGestures(
                onDragStart = { value = current; dragging = true },
                onDragEnd = { dragging = false },
                onDragCancel = { dragging = false }
            ) { _, amount ->
                value = (value * exp(-amount / 350f)).coerceIn(low, high)
                send(value)
            }
        }.padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AnimatedVisibility(dragging) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("%.1f×".format(zoom), color = Gold, fontSize = 16.sp)
                Canvas(Modifier.fillMaxWidth().height(48.dp)) {
                    val radius = size.width
                    for (i in -30..30) {
                        val angle = i * .022f - (ln(zoom) * .5f % .022f)
                        val x = size.width / 2 + radius * sin(angle)
                        val y = 8f + radius * (1 - cos(angle))
                        drawLine(if (i == 0) Gold else Color.White.copy(alpha = .7f), Offset(x, y), Offset(x, y + if (i % 5 == 0) 28f else 14f), 3f)
                    }
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            listOf(.6f, 1f, 2f, 3f, 5f).forEach { z ->
                val ok = z >= min - .05f && z <= max
                val active = abs(zoom - z) < .15f
                Box(Modifier.size(if (active) 40.dp else 32.dp).clip(CircleShape).background(Color.Black.copy(alpha = .5f))
                    .clickable(enabled = ok) { onZoom(z.coerceIn(min, max)) }, Alignment.Center) {
                    Text(if (z < 1) "0.6" else if (active) "${z.toInt()}×" else "${z.toInt()}",
                        color = if (!ok) Color.Gray else if (active) Gold else Color.White, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun Thumbnail(activity: ComponentActivity, uri: Uri?, enabled: Boolean, onClick: () -> Unit) {
    var image by remember { mutableStateOf<ImageBitmap?>(null) }
    LaunchedEffect(uri) {
        image = runCatching {
            if (uri == null) null
            else if (Build.VERSION.SDK_INT >= 29) activity.contentResolver.loadThumbnail(uri, Size(200, 200), null).asImageBitmap()
            else activity.contentResolver.openInputStream(uri)!!.use {
                BitmapFactory.decodeStream(it, null, BitmapFactory.Options().apply { inSampleSize = 16 })?.asImageBitmap()
            }
        }.getOrNull()
    }
    Box(Modifier.size(48.dp).clip(CircleShape).background(Color.White.copy(alpha = .14f)).clickable(enabled = enabled, onClick = onClick)) {
        image?.let { Image(it, "Galeri", Modifier.fillMaxSize(), contentScale = ContentScale.Crop) }
    }
}
