package com.glasscam.app

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.content.Context
import androidx.compose.foundation.*
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs
import kotlin.math.atan2

val accents = listOf("Ikut kaca" to Color.Unspecified, "Biru" to Color(0xFF64B5F6), "Hijau" to Color(0xFF81C784),
    "Merah muda" to Color(0xFFF48FB1), "Ungu" to Color(0xFFB39DDB), "Oranye" to Color(0xFFFFB74D))
var accentIndex by mutableIntStateOf(0)
val Gold: Color get() = if (accentIndex == 0) glassStyles[glassIndex].accent else accents[accentIndex].second

val hapticLevels = listOf("Lemah", "Sedang", "Kuat")

fun buzz(context: Context) {
    val level = context.getSharedPreferences("glasscam", 0).getInt("hapticLevel", 1).coerceIn(0, 2)
    val vibrator = context.getSystemService(android.os.Vibrator::class.java) ?: return
    vibrator.vibrate(android.os.VibrationEffect.createOneShot(listOf(15L, 30L, 60L)[level], listOf(60, 140, 255)[level]))
}

@Composable
fun Pill(text: String, active: Boolean = false, enabled: Boolean = true, onClick: () -> Unit) {
    val touch = remember { MutableInteractionSource() }
    val pressed by touch.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) .9f else 1f, spring(dampingRatio = .65f, stiffness = 500f), label = "bounce")
    val tint by animateColorAsState(if (active) Gold.copy(alpha = .28f) else Color.Transparent, Motion.open(), label = "tint")
    Text(
        text,
        color = if (!enabled) Color.Gray else if (active) Gold else Color.White,
        fontSize = 13.sp,
        modifier = Modifier.graphicsLayer(scaleX = scale, scaleY = scale).clip(CircleShape)
            .glass(CircleShape)
            .background(tint)
            .clickable(touch, null, enabled = enabled, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 9.dp)
    )
}

@Composable
fun PermissionScreen(onAsk: () -> Unit) {
    Box(Modifier.fillMaxSize().background(Color.Black), Alignment.Center) {
        Pill("Izinkan kamera & mikrofon", onClick = onAsk)
    }
}

@Composable
fun GridOverlay(golden: Boolean) {
    Canvas(Modifier.fillMaxSize()) {
        val c = Color.White.copy(alpha = .35f)
        for (f in if (golden) listOf(.382f, .618f) else listOf(1f / 3, 2f / 3)) {
            drawLine(c, androidx.compose.ui.geometry.Offset(size.width * f, 0f), androidx.compose.ui.geometry.Offset(size.width * f, size.height))
            drawLine(c, androidx.compose.ui.geometry.Offset(0f, size.height * f), androidx.compose.ui.geometry.Offset(size.width, size.height * f))
        }
    }
}

@Composable
fun Level(modifier: Modifier) {
    val context = LocalContext.current
    var roll by remember { mutableFloatStateOf(0f) }
    DisposableEffect(Unit) {
        val sm = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val listener = object : SensorEventListener {
            override fun onSensorChanged(e: SensorEvent) {
                roll = Math.toDegrees(atan2(e.values[0].toDouble(), e.values[1].toDouble())).toFloat()
            }
            override fun onAccuracyChanged(s: Sensor?, a: Int) {}
        }
        sm.registerListener(listener, sm.getDefaultSensor(Sensor.TYPE_ACCELEROMETER), SensorManager.SENSOR_DELAY_UI)
        onDispose { sm.unregisterListener(listener) }
    }
    Box(modifier.width(120.dp).height(2.dp).rotate(roll).background(if (abs(roll) < 1.5f) Gold else Color.White))
}

@Composable
fun Crosshair(modifier: Modifier) {
    Box(modifier.size(28.dp), Alignment.Center) {
        Box(Modifier.fillMaxWidth().height(1.dp).background(Color.White))
        Box(Modifier.fillMaxHeight().width(1.dp).background(Color.White))
    }
}

@Composable
fun SettingsPanel(haptic: Boolean, onHaptic: () -> Unit, onReset: () -> Unit, onClose: () -> Unit) {
    androidx.activity.compose.BackHandler(onBack = onClose)
    val context = LocalContext.current
    var info by remember { mutableStateOf(false) }
    Column(
        Modifier.fillMaxSize().background(Color.Black).clickable(null, null) {}.systemBarsPadding()
            .verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Pengaturan", color = Color.White, fontSize = 30.sp)
        Pill(if (haptic) "Getar saat jepret: ON" else "Getar saat jepret: OFF", haptic, onClick = onHaptic)
        var level by remember { mutableIntStateOf(context.getSharedPreferences("glasscam", 0).getInt("hapticLevel", 1)) }
        if (haptic) Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            hapticLevels.forEachIndexed { i, name ->
                Pill(name, level == i) {
                    level = i
                    context.getSharedPreferences("glasscam", 0).edit().putInt("hapticLevel", i).apply()
                    buzz(context)
                }
            }
        }
        Pill("Kembalikan pengaturan awal") {
            level = 1; accentIndex = 0
            context.getSharedPreferences("glasscam", 0).edit().putInt("hapticLevel", 1).putInt("accent", 0).apply()
            onReset()
        }
        Text("Warna aksen", color = Color.White)
        Row(Modifier.horizontalScroll(rememberScrollState()), Arrangement.spacedBy(8.dp)) {
            accents.forEachIndexed { i, accent ->
                Pill(accent.first, accentIndex == i) {
                    accentIndex = i
                    context.getSharedPreferences("glasscam", 0).edit().putInt("accent", i).apply()
                }
            }
        }
        Text("Warna kaca", color = Color.White)
        Row(Modifier.horizontalScroll(rememberScrollState()), Arrangement.spacedBy(8.dp)) {
            glassStyles.forEachIndexed { i, style ->
                Pill(style.name, glassIndex == i) {
                    glassIndex = i
                    context.getSharedPreferences("glasscam", 0).edit().putInt("glass", i).apply()
                }
            }
        }
        var about by remember { mutableStateOf(false) }
        Pill("Tentang & privasi", about) { about = !about }
        if (about) {
            val name = remember { context.packageManager.getPackageInfo(context.packageName, 0).versionName }
            Text("GlassCam $name\n\nAplikasi ini tidak meminta izin internet. Foto dan video disimpan di HP kamu.", color = Color.White)
        }
        Pill("Info komponen HP", info) { info = !info }
        androidx.compose.animation.AnimatedVisibility(info) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                remember { deviceReport(context) }.forEach { (name, value) ->
                    Column {
                        Text(name, color = Gold, fontSize = 12.sp)
                        Text(value, color = Color.White, fontSize = 14.sp)
                    }
                }
            }
        }
        Text("Privasi: GlassCam tidak meminta izin internet. Foto dan video disimpan di HP kamu.", color = Color.Gray)
        Pill("Kembali", onClick = onClose)
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ModeText(text: String, active: Boolean = false, enabled: Boolean = true, onClick: () -> Unit) {
    val color by animateColorAsState(if (!enabled) Color.Gray else if (active) Gold else Color.White, Motion.open(), label = "mode")
    val requester = remember { androidx.compose.foundation.relocation.BringIntoViewRequester() }
    var width by remember { mutableIntStateOf(0) }
    val entry = remember { ModeEntry(0f, active, enabled, onClick) }
    SideEffect { entry.active = active; entry.enabled = enabled; entry.pick = onClick }
    DisposableEffect(text) {
        modeEntries[text] = entry
        onDispose { modeEntries.remove(text) }
    }
    LaunchedEffect(active, width) {
        if (active && width > 0) requester.bringIntoView(androidx.compose.ui.geometry.Rect(-250f, 0f, width + 250f, 1f))
    }
    Text(
        text, color = color, fontSize = 13.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold,
        modifier = Modifier.onGloballyPositioned { entry.x = it.positionInWindow().x }.bringIntoViewRequester(requester).onSizeChanged { width = it.width }.clip(CircleShape).background(if (active) Color.White.copy(alpha = .14f) else Color.Transparent)
            .clickable(enabled = enabled, onClick = onClick).padding(horizontal = 10.dp, vertical = 9.dp)
    )
}
