package com.glasscam.app

import android.content.Context
import android.content.pm.PackageManager
import android.hardware.camera2.CameraCharacteristics as CC
import android.hardware.camera2.CameraManager
import android.media.CamcorderProfile
import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloat
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private data class Item(val label: String, val ok: Boolean)

private fun checks(context: Context): List<Item> {
    val pm = context.packageManager
    val manager = context.getSystemService(Context.CAMERA_SERVICE) as CameraManager
    val cameras = runCatching { manager.cameraIdList.map { it to manager.getCameraCharacteristics(it) } }.getOrDefault(emptyList())
    val back = cameras.firstOrNull { it.second.get(CC.LENS_FACING) == CC.LENS_FACING_BACK }
    val hasFront = cameras.any { it.second.get(CC.LENS_FACING) == CC.LENS_FACING_FRONT }
    val uhd = back?.first?.toIntOrNull()?.let { runCatching { CamcorderProfile.hasProfile(it, CamcorderProfile.QUALITY_2160P) }.getOrDefault(false) } == true
    val ois = back?.second?.get(CC.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION)?.contains(CC.LENS_OPTICAL_STABILIZATION_MODE_ON) == true
    val manual = back?.second?.get(CC.REQUEST_AVAILABLE_CAPABILITIES)?.contains(CC.REQUEST_AVAILABLE_CAPABILITIES_MANUAL_SENSOR) == true
    return listOf(
        Item("HP: ${phoneName(context)}", true),
        Item("RAM %.1f GB".format(ramGb(context)), true),
        Item("Kamera belakang", back != null),
        Item("Kamera depan", hasFront),
        Item("Flash", pm.hasSystemFeature(PackageManager.FEATURE_CAMERA_FLASH)),
        Item("Mikrofon", pm.hasSystemFeature(PackageManager.FEATURE_MICROPHONE)),
        Item("Video 4K", uhd),
        Item("Stabilisasi optik (OIS)", ois),
        Item("Mode Pro (kontrol manual)", manual)
    )
}

/** Animasi pemeriksaan komponen setiap aplikasi dibuka. Ketuk untuk melewati. */
@Composable
fun CheckScreen(context: Context, onDone: () -> Unit) {
    val items = remember { checks(context) }
    var shown by remember { mutableIntStateOf(0) }
    LaunchedEffect(splashDone) {
        if (!splashDone) return@LaunchedEffect
        while (shown < items.size) { delay(220); shown++ }
        delay(900)
        onDone()
    }
    Column(Modifier.fillMaxSize().background(Color.Black).clickable(null, null) { onDone() }.systemBarsPadding().padding(32.dp),
        Arrangement.spacedBy(14.dp, Alignment.CenterVertically)) {
        ApertureRing(shown.toFloat() / items.size, Modifier.align(Alignment.CenterHorizontally))
        Text(if (shown < items.size) "Memeriksa HP kamu…" else "Kameramu siap.", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        items.forEachIndexed { i, item ->
            AnimatedVisibility(i < shown, enter = fadeIn(Motion.open()) + slideInHorizontally(Motion.open()) { -it / 3 }) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    val pop = remember { androidx.compose.animation.core.Animatable(0f) }
                    LaunchedEffect(i < shown) { if (i < shown) pop.animateTo(1f, androidx.compose.animation.core.spring(dampingRatio = .45f, stiffness = 350f)) }
                    Box(Modifier.size(24.dp).graphicsLayer(scaleX = pop.value, scaleY = pop.value)
                        .background((if (item.ok) Color(0xFF30D158) else Color.Gray).copy(alpha = .22f), CircleShape), Alignment.Center) {
                        Text(if (item.ok) "✓" else "✕", color = if (item.ok) Color(0xFF30D158) else Color.Gray, fontSize = 15.sp)
                    }
                    Text(item.label + if (item.ok) "" else " (tidak tersedia)", color = if (item.ok) Color.White else Color.Gray)
                }
            }
        }
    }
}

/** Cincin lensa berputar yang terisi sesuai kemajuan pemeriksaan. */
@Composable
private fun ApertureRing(progress: Float, modifier: Modifier) {
    val spin by androidx.compose.animation.core.rememberInfiniteTransition(label = "spin").animateFloat(
        0f, 360f, androidx.compose.animation.core.infiniteRepeatable(
            androidx.compose.animation.core.tween(2600, easing = androidx.compose.animation.core.LinearEasing)), label = "angle")
    val filled by androidx.compose.animation.core.animateFloatAsState(progress, Motion.open(), label = "progress")
    Canvas(modifier.size(110.dp)) {
        val stroke = androidx.compose.ui.graphics.drawscope.Stroke(6.dp.toPx(), cap = androidx.compose.ui.graphics.StrokeCap.Round)
        drawCircle(Color.White.copy(alpha = .12f), style = stroke)
        drawArc(Gold, -90f, 360f * filled, false, style = stroke)
        for (i in 0 until 6) drawArc(Color.White.copy(alpha = .55f), spin + i * 60f, 34f, false,
            topLeft = androidx.compose.ui.geometry.Offset(size.width * .2f, size.height * .2f), size = size * .6f, style = stroke)
        drawCircle(Gold, size.width * .07f * (.7f + filled * .3f))
    }
}
