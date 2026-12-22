package com.glasscam.app

import android.Manifest
import android.content.ContentValues
import android.content.pm.PackageManager
import android.provider.MediaStore
import android.widget.Toast
import androidx.camera.core.*
import androidx.camera.video.*
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.camera.view.video.AudioConfig
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner
import kotlin.math.*

@Composable
fun ZoomDial(ratio: Float, min: Float, max: Float, onZoom: (Float) -> Unit) {
    val haptic = LocalHapticFeedback.current
    val current by rememberUpdatedState(ratio)
    val angle by animateFloatAsState(ln(ratio) * 60f, label = "dial")
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(Modifier.size(240.dp, 76.dp).glass(RoundedCornerShape(topStart = 120.dp, topEnd = 120.dp, bottomStart = 24.dp, bottomEnd = 24.dp))
            .pointerInput(min, max) {
                detectHorizontalDragGestures { _, dx ->
                    val next = (current * exp(-dx / 400f)).coerceIn(min, max)
                    if ((next * 2).toInt() != (current * 2).toInt()) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onZoom(next)
                }
            }, contentAlignment = Alignment.BottomCenter) {
            Canvas(Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2, size.width / 2)
                val r = size.width / 2 - 8.dp.toPx()
                for (i in -60..60) {
                    val a = Math.toRadians((i * 6f - angle - 90f).toDouble())
                    val dir = Offset(cos(a).toFloat(), sin(a).toFloat())
                    if (dir.y < -.55f) drawLine(Color.White.copy(if (i % 5 == 0) .85f else .35f),
                        center + dir * (r - if (i % 5 == 0) 12.dp.toPx() else 7.dp.toPx()), center + dir * r, 1.dp.toPx())
                }
                drawLine(Accent, Offset(center.x, 4.dp.toPx()), Offset(center.x, 24.dp.toPx()), 3.dp.toPx(), StrokeCap.Round)
            }
            Text("%.1f×".format(ratio), Modifier.padding(bottom = 10.dp), Color.White, 22.sp, fontWeight = FontWeight.Bold)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            zoomPresets(min, max).forEach {
                GlassChip(if (it < 1) ".5" else "${it.toInt()}×", active = abs(ratio - it) < .1f) { onZoom(it.coerceAtLeast(min)) }
            }
        }
    }
}

