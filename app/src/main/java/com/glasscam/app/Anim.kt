package com.glasscam.app

import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.util.Size as PixelSize
import androidx.activity.ComponentActivity
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.*

/** true setelah animasi pembuka selesai, supaya layar berikutnya tidak berjalan di belakangnya. */
var splashDone by mutableStateOf(false)
var animationsOn by mutableStateOf(true)

/** Animasi pembuka: ikon membal, cincin lensa terisi, nama muncul per huruf. Ketuk untuk melewati. */
@Composable
fun SplashScreen(onDone: () -> Unit) {
    val pop = remember { Animatable(.3f) }
    val ring = remember { Animatable(0f) }
    val out = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) {
        scope.launch { pop.animateTo(1f, spring(dampingRatio = .55f, stiffness = 180f)) }
        ring.animateTo(1f, tween(1100, easing = FastOutSlowInEasing))
        out.animateTo(1f, tween(350))
        onDone()
    }
    Box(Modifier.fillMaxSize().graphicsLayer { alpha = 1f - out.value }.background(Color.Black)
        .clickable(null, null) { onDone() }, Alignment.Center) {
        Column(Modifier.graphicsLayer { val s = 1f + out.value * .25f; scaleX = s; scaleY = s },
            horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(180.dp), Alignment.Center) {
                Canvas(Modifier.fillMaxSize()) {
                    val stroke = Stroke(4.dp.toPx(), cap = StrokeCap.Round)
                    for (i in 0 until 6) drawArc(Gold, -90f + i * 60f + ring.value * 120f, 46f * ring.value, false, style = stroke)
                    drawCircle(Gold.copy(alpha = (1f - ring.value) * .5f), size.minDimension / 2 * (.5f + ring.value * .7f), style = stroke)
                }
                Image(painterResource(R.drawable.ic_camera), null, Modifier.size(150.dp).graphicsLayer {
                    scaleX = pop.value; scaleY = pop.value; rotationZ = (1f - pop.value) * -45f
                })
            }
            Row(Modifier.padding(top = 18.dp)) {
                "GlassCam".forEachIndexed { i, c ->
                    Text("$c", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.graphicsLayer {
                            val p = ((ring.value - i * .07f) / .35f).coerceIn(0f, 1f)
                            alpha = p; translationY = (1f - p) * 24.dp.toPx()
                        })
                }
            }
        }
    }
}

/** Bilah rana menutup lalu membuka, diikuti kilatan. Dipicu setiap nilai [shot] bertambah. */
@Composable
fun CaptureAnimation(shot: Int) {
    val close = remember { Animatable(0f) }
    val flash = remember { Animatable(0f) }
    LaunchedEffect(shot) {
        if (shot == 0) return@LaunchedEffect
        if (animationsOn) {
            close.snapTo(0f)
            close.animateTo(1f, tween(110, easing = FastOutLinearInEasing))
            close.animateTo(0f, tween(180, easing = LinearOutSlowInEasing))
        }
        flash.snapTo(.55f)
        flash.animateTo(0f, tween(260))
    }
    Canvas(Modifier.fillMaxSize()) {
        if (flash.value > 0f) drawRect(Color.White.copy(alpha = flash.value))
        val c = close.value
        if (c > 0f) {
            val full = hypot(size.width, size.height) / 2 * 1.2f
            val r = full * (1f - c * .9f)
            fun corner(i: Int, radius: Float): Offset {
                val a = (i * 60f + c * 50f) * (PI.toFloat() / 180f)
                return center + Offset(cos(a) * radius, sin(a) * radius)
            }
            val path = Path().apply {
                fillType = PathFillType.EvenOdd
                addRect(Rect(Offset.Zero, size))
                moveTo(corner(0, r).x, corner(0, r).y)
                for (i in 1 until 6) lineTo(corner(i, r).x, corner(i, r).y)
                close()
            }
            drawPath(path, Color.Black.copy(alpha = .92f))
            for (i in 0 until 6) {
                val from = corner(i, r)
                drawLine(Color.White.copy(alpha = .25f), from, from + (corner(i, r) - corner((i + 5) % 6, r)) * 2f, 1.5.dp.toPx())
            }
        }
    }
}

/** Selama Foto Live: tepi bercahaya, gelombang, label LIVE, dan bilah kemajuan. */
@Composable
fun LiveAnimation(duration: Int = 3000) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) { progress.animateTo(1f, tween(duration, easing = LinearEasing)) }
    val wave by rememberInfiniteTransition(label = "live").animateFloat(
        0f, 1f, infiniteRepeatable(tween(1000, easing = LinearEasing)), label = "wave")
    Box(Modifier.fillMaxSize()) {
        Canvas(Modifier.fillMaxSize()) {
            val glow = .5f + .5f * sin(wave * 2 * PI.toFloat())
            drawRoundRect(Gold.copy(alpha = .35f + glow * .5f), cornerRadius = CornerRadius(28.dp.toPx()), style = Stroke(5.dp.toPx()))
            if (animationsOn) for (i in 0 until 3) {
                val p = (wave + i / 3f) % 1f
                drawCircle(Color.White.copy(alpha = (1f - p) * .35f), 24.dp.toPx() + p * size.width * .4f, style = Stroke(2.dp.toPx()))
            }
            val y = size.height - 8.dp.toPx()
            val left = size.width * .2f
            drawLine(Color.White.copy(alpha = .25f), Offset(left, y), Offset(size.width - left, y), 4.dp.toPx(), StrokeCap.Round)
            drawLine(Gold, Offset(left, y), Offset(left + (size.width - left * 2) * progress.value, y), 4.dp.toPx(), StrokeCap.Round)
        }
        Text("◎ LIVE", color = Color.Black, fontSize = 13.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.TopCenter).padding(12.dp).clip(CircleShape).background(Gold).padding(horizontal = 14.dp, vertical = 6.dp))
    }
}

/** Hasil foto mengecil lalu terbang ke tombol galeri. */
@Composable
fun FlyingShot(activity: ComponentActivity, uri: Uri?, target: Offset, onDone: () -> Unit) {
    var image by remember(uri) { mutableStateOf<ImageBitmap?>(null) }
    var origin by remember { mutableStateOf(Offset.Zero) }
    var area by remember { mutableStateOf(Offset.Zero) }
    val move = remember(uri) { Animatable(0f) }
    LaunchedEffect(uri) {
        if (uri == null) return@LaunchedEffect
        val bitmap: Bitmap? = withContext(Dispatchers.IO) {
            if (Build.VERSION.SDK_INT >= 29) runCatching { activity.contentResolver.loadThumbnail(uri, PixelSize(480, 480), null) }.getOrNull() else null
        }
        if (bitmap != null) {
            image = bitmap.asImageBitmap()
            move.animateTo(1f, tween(650, delayMillis = 120, easing = FastOutSlowInEasing))
        }
        onDone()
    }
    Box(Modifier.fillMaxSize().onGloballyPositioned {
        origin = it.positionInWindow(); area = Offset(it.size.width.toFloat(), it.size.height.toFloat())
    }) {
        val shown = image ?: return@Box
        val px = with(LocalDensity.current) { 220.dp.toPx() }
        Image(shown, null, Modifier
            .offset {
                val start = Offset(area.x / 2, area.y * .42f)
                val at = start + (target - origin - start) * move.value
                IntOffset((at.x - px / 2).roundToInt(), (at.y - px / 2).roundToInt())
            }
            .size(220.dp)
            .graphicsLayer {
                val s = 1f - move.value * .8f
                scaleX = s; scaleY = s; rotationZ = sin(move.value * PI.toFloat()) * -10f
            }
            .clip(RoundedCornerShape(24.dp))
            .border(3.dp, Color.White, RoundedCornerShape(24.dp)), contentScale = ContentScale.Crop)
    }
}

/** Kotak fokus yang mengecil di titik ketukan. */
@Composable
fun FocusRing(at: Offset?, tap: Int) {
    val a = remember { Animatable(1f) }
    LaunchedEffect(tap) { if (tap > 0) { a.snapTo(0f); a.animateTo(1f, tween(900)) } }
    Canvas(Modifier.fillMaxSize()) {
        if (at == null || a.value >= 1f) return@Canvas
        val r = 34.dp.toPx() * (1.5f - .5f * (a.value * 3f).coerceAtMost(1f))
        drawCircle(Gold.copy(alpha = ((1f - a.value) * 3f).coerceAtMost(1f)), r, at, style = Stroke(2.dp.toPx()))
        drawCircle(Gold.copy(alpha = 1f - a.value), 3.dp.toPx(), at)
    }
}

/** Angka hitung mundur yang membal setiap detik. */
@Composable
fun Countdown(count: Int, modifier: Modifier) {
    val pop = remember { Animatable(1f) }
    LaunchedEffect(count) { pop.snapTo(1.8f); pop.animateTo(1f, spring(dampingRatio = .5f, stiffness = 300f)) }
    Text("$count", color = Color.White, fontSize = 110.sp, fontWeight = FontWeight.Bold,
        modifier = modifier.graphicsLayer { scaleX = pop.value; scaleY = pop.value })
}
