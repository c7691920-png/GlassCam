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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.nativeCanvas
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
                Text("≈ ${(24 * zoom).roundToInt()} mm", color = Color.White, fontSize = 11.sp)
                Canvas(Modifier.fillMaxWidth().height(90.dp)) {
                    val r = size.width * .8f
                    val cx = size.width / 2
                    val paint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
                        color = android.graphics.Color.WHITE
                        textSize = 12.sp.toPx()
                        textAlign = android.graphics.Paint.Align.CENTER
                    }
                    // Busur skala logaritmik: tanda tengah = zoom saat ini
                    fun point(a: Float, depth: Float) = Offset(cx + (r - depth) * sin(a), 8f + r - (r - depth) * cos(a))
                    for (i in -10..50) {
                        val value = exp(i * .06f)
                        val a = (i * .06f - ln(zoom)) * .5f
                        if (value in min..max && abs(a) < .65f)
                            drawLine(Color.White.copy(alpha = .6f), point(a, 0f), point(a, 18f), 2f)
                    }
                    listOf(.6f, 1f, 2f, 3f, 5f, 10f).forEach { v ->
                        val a = (ln(v) - ln(zoom)) * .5f
                        if (v >= min - .05f && v <= max && abs(a) < .65f) {
                            drawLine(Color.White, point(a, 0f), point(a, 30f), 4f)
                            val p = point(a, 62f)
                            drawContext.canvas.nativeCanvas.drawText(if (v < 1) "0.6" else "${v.toInt()}", p.x, p.y, paint)
                        }
                    }
                    drawLine(Gold, point(0f, -8f), point(0f, 34f), 6f)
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
    val pop = remember { androidx.compose.animation.core.Animatable(1f) }
    LaunchedEffect(image) {
        if (image != null && animationsOn) {
            pop.snapTo(.5f)
            pop.animateTo(1f, androidx.compose.animation.core.spring(dampingRatio = .4f, stiffness = 300f))
        }
    }
    Box(Modifier.size(48.dp).graphicsLayer { scaleX = pop.value; scaleY = pop.value }.clip(CircleShape).background(Color.White.copy(alpha = .14f)).clickable(enabled = enabled, onClick = onClick)) {
        image?.let { Image(it, "Galeri", Modifier.fillMaxSize(), contentScale = ContentScale.Crop) }
    }
}
