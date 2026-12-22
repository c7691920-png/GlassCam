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
fun ModeSelector(video: Boolean, onSelect: (Boolean) -> Unit) {
    val x by animateDpAsState(if (video) 100.dp else 0.dp, spring(.7f, 350f), label = "mode")
    Box(Modifier.glass().padding(4.dp)) {
        Box(Modifier.offset(x = x).size(100.dp, 40.dp).glass())
        Row {
            listOf("PHOTO", "VIDEO").forEachIndexed { i, name ->
                Box(Modifier.size(100.dp, 40.dp).clip(CircleShape).clickable { onSelect(i == 1) }, Alignment.Center) {
                    Text(name, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun Shutter(video: Boolean, recording: Boolean, onClick: () -> Unit) {
    val inner by animateDpAsState(if (recording) 30.dp else 64.dp, spring(.6f), label = "inner")
    val corner by animateDpAsState(if (recording) 8.dp else 32.dp, label = "corner")
    Box(Modifier.size(84.dp).press(onClick = onClick).glass(), Alignment.Center) {
        Box(Modifier.size(inner).clip(RoundedCornerShape(corner)).background(if (video) Accent else Color.White))
    }
}
