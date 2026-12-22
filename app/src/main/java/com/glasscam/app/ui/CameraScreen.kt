@file:android.annotation.SuppressLint("MissingPermission", "ClickableViewAccessibility")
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch

/** Diisi layar kamera agar tombol volume bisa memotret. */
var volumeShutter: (() -> Unit)? = null

@Composable
fun CameraScreen() {
    val context = LocalContext.current
    val owner = LocalLifecycleOwner.current
    val scope = rememberCoroutineScope()
    val settings by remember { context.settingsFlow() }.collectAsState(Settings())
    var panel by remember { mutableStateOf("") }
    var paused by remember { mutableStateOf(false) }
    var countdown by remember { mutableIntStateOf(0) }
    val camera = remember { LifecycleCameraController(context) }
    var video by remember { mutableStateOf(false) }
    var recording by remember { mutableStateOf<Recording?>(null) }
    var seconds by remember { mutableLongStateOf(0) }
    var front by remember { mutableStateOf(false) }
    var flash by remember { mutableStateOf(false) }
    var focus by remember { mutableStateOf<Offset?>(null) }
    val zoom by camera.zoomState.observeAsState()

    LaunchedEffect(Unit) {
        camera.setEnabledUseCases(CameraController.IMAGE_CAPTURE)
        camera.bindToLifecycle(owner)
    }
    LaunchedEffect(settings.wide, settings.uhd) { if (recording == null) camera.applySettings(settings) }
    DisposableEffect(Unit) { onDispose { recording?.stop(); camera.unbind() } }

    fun toast(m: String) = Toast.makeText(context, m, Toast.LENGTH_SHORT).show()
    fun shoot() {
        if (countdown > 0) return
        if (video && recording != null) { recording?.stop(); return }
        panel = ""
        scope.launch {
            for (i in settings.timer downTo 1) { countdown = i; delay(1000) }
            countdown = 0
            if (!video) {
                val chosen = settings
                takePhoto(context, camera) { message, uri ->
                    toast(message)
                    if (uri != null && (chosen.filter != 0 || chosen.mark)) scope.launch {
                        val ok = withContext(Dispatchers.IO) {
                            processPhoto(context, uri, PhotoFilter.entries[chosen.filter], chosen.mark)
                        }
                        toast(if (ok) "Salinan berefek tersimpan" else "Efek gagal, foto asli aman")
                    }
                }
            }
            else {
                seconds = 0
                paused = false
                recording = startVideo(context, camera) { e ->
                    if (e is VideoRecordEvent.Status) seconds = e.recordingStats.recordedDurationNanos / 1_000_000_000
                    if (e is VideoRecordEvent.Finalize) {
                        recording = null
                        toast(if (e.hasError()) "Rekaman gagal" else "Video tersimpan")
                    }
                }
            }
        }
    }

    SideEffect { volumeShutter = if (panel == "gallery") null else ::shoot }
    DisposableEffect(Unit) { onDispose { volumeShutter = null } }

    Box(Modifier.fillMaxSize()) {
        AndroidView(update = { view ->
            val filter = if (video) PhotoFilter.NATURAL else PhotoFilter.entries[settings.filter]
            view.setLayerType(android.view.View.LAYER_TYPE_HARDWARE, filter.paint())
        }, factory = { c -> PreviewView(c).apply {
            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
            controller = camera
            scaleType = PreviewView.ScaleType.FIT_CENTER
            setOnTouchListener { _, ev ->
                if (ev.action == android.view.MotionEvent.ACTION_UP && ev.eventTime - ev.downTime < 200) focus = Offset(ev.x, ev.y)
                false
            }
        } }, modifier = Modifier.fillMaxSize())

        val ring = remember { Animatable(1f) }
        LaunchedEffect(focus) {
            if (focus != null) { ring.snapTo(1.6f); ring.animateTo(1f, spring(.5f)); delay(700); focus = null }
        }
        Canvas(Modifier.fillMaxSize()) {
            if (settings.grid) for (i in 1..2) {
                drawLine(Color.White.copy(.18f), Offset(size.width * i / 3, 0f), Offset(size.width * i / 3, size.height))
                drawLine(Color.White.copy(.18f), Offset(0f, size.height * i / 3), Offset(size.width, size.height * i / 3))
            }
            focus?.let { drawCircle(Color.White, 34.dp.toPx() * ring.value, it, style = androidx.compose.ui.graphics.drawscope.Stroke(1.5.dp.toPx())) }
        }

        Row(Modifier.fillMaxWidth().statusBarsPadding().padding(16.dp), Arrangement.SpaceBetween) {
            GlassChip("FLASH", active = flash) {
                flash = !flash
                camera.imageCaptureFlashMode = if (flash) ImageCapture.FLASH_MODE_ON else ImageCapture.FLASH_MODE_OFF
                if (video) camera.enableTorch(flash)
            }
            if (recording != null) GlassChip("● %02d:%02d".format(seconds / 60, seconds % 60), active = true) {}
            else GlassChip("PRO", active = panel == "pro") { panel = if (panel == "pro") "" else "pro" }
            GlassChip("SET") { if (recording == null) panel = "set" }
        }

        Column(Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(14.dp)) {
            if (panel == "pro") key(front, video) { ProPanel(camera) }
            else zoom?.let { z -> ZoomDial(z.zoomRatio, z.minZoomRatio, z.maxZoomRatio) { camera.setZoomRatio(it) } }
            ModeSelector(video) { v ->
                if (recording == null && countdown == 0 && v != video) {
                    panel = ""
                    video = v
                    camera.enableTorch(v && flash)
                    camera.setEnabledUseCases(if (v) CameraController.VIDEO_CAPTURE else CameraController.IMAGE_CAPTURE)
                }
            }
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceEvenly, Alignment.CenterVertically) {
                if (recording != null) GlassChip(if (paused) "LANJUT" else "JEDA", Modifier.size(64.dp)) {
                    if (paused) recording?.resume() else recording?.pause()
                    paused = !paused
                } else GlassChip("GALERI", Modifier.size(64.dp)) { if (countdown == 0) panel = "gallery" }
                Shutter(video, recording != null, ::shoot)
                GlassChip("FLIP", Modifier.size(64.dp)) {
                    val next = if (front) CameraSelector.DEFAULT_BACK_CAMERA else CameraSelector.DEFAULT_FRONT_CAMERA
                    if (recording == null && camera.initializationFuture.isDone && camera.hasCamera(next)) {
                        panel = ""; camera.cameraSelector = next; front = !front
                    }
                }
            }
        }
        if (panel == "gallery") GalleryScreen { panel = "" }
        if (countdown > 0) Text("$countdown", Modifier.align(Alignment.Center), Color.White, 96.sp)
        if (panel == "set") Box(Modifier.align(Alignment.Center)) {
            SettingsScreen(settings, camera.supports4k(), { scope.launch { context.save(it) } }) { panel = "" }
        }
    }
}
