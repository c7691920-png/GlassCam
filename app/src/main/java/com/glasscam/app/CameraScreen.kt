package com.glasscam.app

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Intent
import android.media.MediaActionSound
import android.os.Environment
import android.os.StatFs
import android.view.MotionEvent
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.view.HapticFeedbackConstants
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.resolutionselector.AspectRatioStrategy
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.video.*
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.camera.view.video.AudioConfig
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("MissingPermission")
@Composable
fun CameraScreen(activity: ComponentActivity) {
    val controller = remember {
        LifecycleCameraController(activity).apply {
            videoCaptureQualitySelector = QualitySelector.from(Quality.UHD, FallbackStrategy.higherQualityOrLowerThan(Quality.UHD))
            imageCaptureMode = ImageCapture.CAPTURE_MODE_MAXIMIZE_QUALITY
            bindToLifecycle(activity)
        }
    }
    val main = ContextCompat.getMainExecutor(activity)
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    var video by remember { mutableStateOf(false) }
    var mode by remember { mutableIntStateOf(0) } // 0 = biasa, -1 = Pro, -2 = Sinematik, -3 = XPAN, -4 = Time-lapse, lainnya = ekstensi
    var live by remember { mutableStateOf(false) }
    var quality by remember { mutableStateOf("4K") }
    val extensions = rememberExtensions(activity)
    var front by remember { mutableStateOf(false) }
    val prefs = remember { activity.getSharedPreferences("glasscam", 0) }
    var filter by remember { mutableIntStateOf(prefs.getInt("filter", 0)) }
    var mark by remember { mutableStateOf(prefs.getBoolean("mark", false)) }
    var markText by remember { mutableStateOf(prefs.getString("text", "Shot on GlassCam") ?: "") }
    var markPos by remember { mutableIntStateOf(prefs.getInt("pos", 0)) }
    val pickLut = androidx.activity.compose.rememberLauncherForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) runCatching {
            activity.contentResolver.openInputStream(uri)!!.use { input ->
                java.io.File(activity.filesDir, "lut.cube").outputStream().use { input.copyTo(it) }
            }
        }
    }
    var markStyle by remember { mutableIntStateOf(prefs.getInt("style", 0)) }
    var grid by remember { mutableIntStateOf(prefs.getInt("grid", 1)) } // 0 mati, 1 3x3, 2 golden
    var cross by remember { mutableStateOf(prefs.getBoolean("cross", false)) }
    var mirror by remember { mutableStateOf(prefs.getBoolean("mirror", true)) }
    var fps by remember { mutableIntStateOf(30) }
    var stabilize by remember { mutableStateOf(false) }
    var histogram by remember { mutableStateOf(false) }
    var qr by remember { mutableStateOf(false) }
    var settings by remember { mutableStateOf(false) }
    var haptic by remember { mutableStateOf(prefs.getBoolean("haptic", true)) }
    var more by remember { mutableStateOf(false) }
    var effects by remember { mutableStateOf(false) }
    var gallery by remember { mutableStateOf(false) }
    var intro by remember { mutableStateOf(!prefs.getBoolean("intro", false)) }
    var lapsing by remember { mutableStateOf(false) }
    var burst by remember { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var locked by remember { mutableStateOf(false) }
    var wb by remember { mutableIntStateOf(0) }
    var manual by remember { mutableStateOf(Manual()) }
    var level by remember { mutableStateOf(true) }
    var flash by remember { mutableIntStateOf(ImageCapture.FLASH_MODE_OFF) }
    var wide by remember { mutableStateOf(false) }
    var timer by remember { mutableIntStateOf(prefs.getInt("timer", 0)) }
    var count by remember { mutableIntStateOf(0) }
    var ev by remember { mutableFloatStateOf(0f) }
    var zoom by remember { mutableFloatStateOf(1f) }
    var minZoom by remember { mutableFloatStateOf(1f) }
    var maxZoom by remember { mutableFloatStateOf(1f) }
    var recording by remember { mutableStateOf<Recording?>(null) }
    var seconds by remember { mutableIntStateOf(0) }
    var last by remember { mutableStateOf<Uri?>(null) }

    var liveName by remember { mutableStateOf<String?>(null) }
    fun toast(s: String) = Toast.makeText(activity, s, Toast.LENGTH_SHORT).show()
    var sound by remember { mutableStateOf(prefs.getBoolean("sound", true)) }
    var volumeKey by remember { mutableStateOf(prefs.getBoolean("volume", true)) }
    var keepOn by remember { mutableStateOf(prefs.getBoolean("awake", true)) }
    var checkOnStart by remember { mutableStateOf(prefs.getBoolean("check", true)) }
    var shot by remember { mutableIntStateOf(0) }
    var fly by remember { mutableStateOf<Uri?>(null) }
    var thumbAt by remember { mutableStateOf(androidx.compose.ui.geometry.Offset.Zero) }
    var liveActive by remember { mutableStateOf(false) }
    var paused by remember { mutableStateOf(false) }
    var lapseCount by remember { mutableIntStateOf(0) }
    var countJob by remember { mutableStateOf<kotlinx.coroutines.Job?>(null) }
    var focusAt by remember { mutableStateOf<androidx.compose.ui.geometry.Offset?>(null) }
    var focusTap by remember { mutableIntStateOf(0) }
    val sounds = remember { MediaActionSound() }
    DisposableEffect(Unit) { onDispose { sounds.release() } }
    fun play(which: Int) { if (sound) sounds.play(which) }
    fun spaceLeft(): Boolean {
        val free = runCatching { StatFs(Environment.getExternalStorageDirectory().path).availableBytes }.getOrDefault(Long.MAX_VALUE)
        if (free < 200L * 1024 * 1024) { toast("Memori hampir penuh, kosongkan dulu"); return false }
        return true
    }
    fun values(mime: String, folder: String) = ContentValues().apply {
        put(MediaStore.MediaColumns.DISPLAY_NAME, liveName ?: "GlassCam_${System.currentTimeMillis()}")
        put(MediaStore.MediaColumns.MIME_TYPE, mime)
        if (Build.VERSION.SDK_INT >= 29) put(MediaStore.MediaColumns.RELATIVE_PATH, "$folder/GlassCam")
    }

    DisposableEffect(Unit) {
        val o = androidx.lifecycle.Observer<androidx.camera.core.ZoomState> {
            zoom = it.zoomRatio; minZoom = it.minZoomRatio; maxZoom = it.maxZoomRatio
        }
        controller.zoomState.observe(activity, o)
        onDispose { controller.zoomState.removeObserver(o) }
    }
    LaunchedEffect(video, front, mode, live, histogram, qr, extensions) {
        val base = if (front) CameraSelector.DEFAULT_FRONT_CAMERA else CameraSelector.DEFAULT_BACK_CAMERA
        controller.cameraSelector = base
        val uses = when {
            video -> CameraController.VIDEO_CAPTURE
            live && mode == 0 -> CameraController.IMAGE_CAPTURE or CameraController.VIDEO_CAPTURE
            mode == 0 && (histogram || qr) -> CameraController.IMAGE_CAPTURE or CameraController.IMAGE_ANALYSIS
            else -> CameraController.IMAGE_CAPTURE
        }
        runCatching { controller.setEnabledUseCases(uses) }.onFailure { live = false; toast("Foto Live tidak didukung HP ini") }
        if (!video && mode > 0 && extensions?.isExtensionAvailable(base, mode) == true)
            controller.cameraSelector = extensions.getExtensionEnabledCameraSelector(base, mode)
    }
    LaunchedEffect(mode, video, front, quality, live, extensions, wb, manual, locked, fps, stabilize) {
        delay(400) // tunggu kamera selesai dipasang ulang
        val control = controller.cameraControl ?: return@LaunchedEffect
        val info = controller.cameraInfo ?: return@LaunchedEffect
        if (mode > 0) androidx.camera.camera2.interop.Camera2CameraControl.from(control).clearCaptureRequestOptions()
        else applyControls(control, info, if (mode == -1) manual else null, whiteBalances[wb].second, locked, mode == -2, if (video) fps else 0, video && (stabilize || mode == -6))
    }
    LaunchedEffect(mode, video, front) {
        if (locked) { locked = false; controller.cameraControl?.cancelFocusAndMetering() }
        if (mode == -3) wide = false
        controller.isTapToFocusEnabled = true
    }
    LaunchedEffect(quality) {
        val q = when (quality) { "4K" -> Quality.UHD; "1080p" -> Quality.FHD; else -> Quality.HD }
        controller.videoCaptureQualitySelector = QualitySelector.from(q, FallbackStrategy.higherQualityOrLowerThan(q))
    }
    val liveMark = remember { LiveWatermark(phoneName(activity)) }
    DisposableEffect(Unit) { onDispose { controller.clearEffects(); liveMark.close() } }
    SideEffect { liveMark.text = markText; liveMark.style = markStyle; liveMark.position = markPos }
    LaunchedEffect(mark, video, mode, live, front) {
        controller.clearEffects()
        // Mode Seimbang, XPAN, Potret AI, dan mode ekstensi diberi watermark tanpa preview langsung
        if (mark && mode in listOf(0, -1, -2, -4)) {
            var targets = androidx.camera.core.CameraEffect.PREVIEW
            if (video || (live && mode == 0)) targets = targets or androidx.camera.core.CameraEffect.VIDEO_CAPTURE
            runCatching { controller.setEffects(setOf(liveMark.effect(targets))) }
                .onFailure { toast("Watermark langsung tidak didukung HP ini") }
        }
    }
    LaunchedEffect(wide) {
        val s = ResolutionSelector.Builder().setAspectRatioStrategy(
            if (wide) AspectRatioStrategy.RATIO_16_9_FALLBACK_AUTO_STRATEGY else AspectRatioStrategy.RATIO_4_3_FALLBACK_AUTO_STRATEGY
        ).build()
        controller.previewResolutionSelector = s
        controller.imageCaptureResolutionSelector = ResolutionSelector.Builder()
            .setAspectRatioStrategy(s.aspectRatioStrategy)
            .setResolutionStrategy(androidx.camera.core.resolutionselector.ResolutionStrategy.HIGHEST_AVAILABLE_STRATEGY)
            .build()
    }
    LaunchedEffect(recording) { seconds = 0; while (recording != null) { delay(1000); if (!paused) seconds++ } }

    LaunchedEffect(filter, mark, markText, markPos, grid, cross, mirror, timer) {
        prefs.edit().putString("text", markText).putInt("pos", markPos).apply()
        prefs.edit().putInt("filter", filter).putBoolean("mark", mark).putInt("grid", grid)
            .putBoolean("cross", cross).putBoolean("mirror", mirror).putInt("timer", timer).apply()
    }
    fun finish(uri: Uri?, then: () -> Unit) {
        if (uri == null || (filter == 0 && !mark)) then()
        else applyEffects(activity, uri, filter, mark, markText, markPos) { if (!it) toast("Efek gagal, foto asli disimpan"); then() }
    }
    fun photo(left: Int = 1) {
        controller.imageCaptureFlashMode = flash
        busy = true
        shot++
        if (!liveActive) play(MediaActionSound.SHUTTER_CLICK) // jangan sampai terekam di klip Live
        if (mode == -4) lapseCount++
        if (mode == -3) {
            takeXpan(activity, controller, front && mirror, values("image/jpeg", "Pictures")) {
                if (it == null) busy = false
                if (it != null) finish(it) { busy = false; last = it; if (animationsOn) fly = it; toast("XPAN tersimpan") } else toast("XPAN gagal")
            }
            return
        }
        val out = ImageCapture.OutputFileOptions.Builder(activity.contentResolver,
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values("image/jpeg", "Pictures"))
            .setMetadata(ImageCapture.Metadata().apply { isReversedHorizontal = front && mirror }).build()
        controller.takePicture(out, main, object : ImageCapture.OnImageSavedCallback {
            override fun onImageSaved(r: ImageCapture.OutputFileResults) {
                last = r.savedUri
                val next = { finish(r.savedUri) { if (left > 1) photo(left - 1) else { busy = false; if (animationsOn) fly = r.savedUri; toast(if (liveActive) "Foto Live tersimpan" else "Foto tersimpan") } } }
                val saved = r.savedUri
                if (mode == -5 && saved != null) applyPortrait(activity, saved) {
                    if (!it) toast("Orang tidak terdeteksi, foto asli disimpan")
                    next()
                } else next()
            }
            override fun onError(e: ImageCaptureException) { busy = false; toast("Gagal: ${e.message}") }
        })
    }
    fun toggleLock() {
        val control = controller.cameraControl ?: return
        if (locked) control.cancelFocusAndMetering()
        else {
            val center = androidx.camera.core.SurfaceOrientedMeteringPointFactory(1f, 1f).createPoint(.5f, .5f)
            control.startFocusAndMetering(androidx.camera.core.FocusMeteringAction.Builder(center).disableAutoCancel().build())
        }
        controller.isTapToFocusEnabled = locked
        locked = !locked
    }
    LaunchedEffect(lapsing) {
        while (lapsing) { if (!busy) photo(); delay(3000) }
    }
    val tracker = remember { RollTracker(activity) }
    var tilt by remember { mutableFloatStateOf(0f) }
    DisposableEffect(mode) {
        if (mode == -6) { tracker.onRoll = { tilt = it }; tracker.resume() }
        onDispose { tracker.pause() }
    }
    fun record() {
        recording?.let { it.stop(); return }
        val balanced = mode == -6
        val isLive = liveName != null
        if (!spaceLeft()) return
        if (!isLive) play(MediaActionSound.START_VIDEO_RECORDING)
        val out = MediaStoreOutputOptions.Builder(activity.contentResolver, MediaStore.Video.Media.EXTERNAL_CONTENT_URI)
            .setContentValues(values("video/mp4", "Movies")).build()
        controller.enableTorch(flash == ImageCapture.FLASH_MODE_ON)
        recording = controller.startRecording(out, AudioConfig.create(true), main) { e ->
            if (e is VideoRecordEvent.Start && balanced) tracker.begin()
            if (e is VideoRecordEvent.Finalize) {
                recording = null
                paused = false
                liveActive = false
                controller.enableTorch(false)
                if (!isLive) play(MediaActionSound.STOP_VIDEO_RECORDING)
                if (e.hasError()) toast("Video gagal (${e.error})") else {
                    val raw = e.outputResults.outputUri
                    if (!isLive) last = raw
                    if (isLive) Unit else if (!balanced) toast("Video tersimpan") else {
                        busy = true
                        toast("Meluruskan video, jangan tutup aplikasi")
                        levelVideo(activity, raw, tracker.end()) {
                            busy = false
                            if (it == null) toast("Gagal meluruskan, video asli disimpan")
                            else {
                                last = it
                                activity.contentResolver.delete(raw, null, null)
                                toast("Video seimbang tersimpan")
                            }
                        }
                    }
                }
            }
        }
    }
    fun livePhoto() {
        liveName = "GlassCam_LIVE_${System.currentTimeMillis()}"
        record()
        if (recording == null) { liveName = null; return }
        liveActive = true
        scope.launch { delay(1500); liveName = "GlassCam_LIVE_" + liveName!!.substringAfterLast('_'); photo(); liveName = null; delay(1500); recording?.stop() }
    }
    fun shutter() {
        if (mode == -4) {
            if (!lapsing) { if (!spaceLeft()) return; lapseCount = 0 }
            lapsing = !lapsing; return
        }
        if (count > 0) { countJob?.cancel(); count = 0; toast("Timer dibatalkan"); return }
        if (busy) return
        if (haptic) view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
        if (recording != null) { if (video) record(); return }
        if (!video && !spaceLeft()) return
        countJob = scope.launch {
            count = timer
            while (count > 0) { play(MediaActionSound.FOCUS_COMPLETE); delay(1000); count-- }
            if (video) record() else if (live && mode == 0) livePhoto() else photo(if (burst && mode == 0) 5 else 1)
        }
    }
    val idle = recording == null && count == 0 && !busy && !lapsing
    var ready by remember { mutableStateOf(checkOnStart) }
    SideEffect {
        view.keepScreenOn = keepOn || recording != null || lapsing
        hardwareShutter = {
            val free = volumeKey && splashDone && !gallery && !settings && !intro && !ready
            if (free) shutter()
            free
        }
    }
    DisposableEffect(Unit) { onDispose { hardwareShutter = null; view.keepScreenOn = false } }

    Column(Modifier.fillMaxSize().background(Color.Black).systemBarsPadding()) {
        Row(Modifier.fillMaxWidth().padding(10.dp), Arrangement.SpaceBetween, Alignment.CenterVertically) {
            Text("EV %.1f".format(ev), color = Color.White, fontSize = 11.sp)
            Row(Modifier.glass(CircleShape).padding(horizontal = 6.dp)) {
                val cam = if (front) CameraSelector.DEFAULT_FRONT_CAMERA else CameraSelector.DEFAULT_BACK_CAMERA
                IconToggle(0, mode == 3, idle && extensions?.isExtensionAvailable(cam, 3) == true) { video = false; mode = if (mode == 3) 0 else 3 }
                IconToggle(1, flash != ImageCapture.FLASH_MODE_OFF, idle) {
                    flash = if (flash == ImageCapture.FLASH_MODE_OFF) ImageCapture.FLASH_MODE_ON else ImageCapture.FLASH_MODE_OFF
                }
                IconToggle(2, live, idle && !video && mode == 0) { live = !live }
                IconToggle(3, more, idle) { more = !more }
            }
        }
        AnimatedVisibility(more, enter = Motion.panelIn, exit = Motion.panelOut) {
        MenuGrid {
            MenuTile("⚙", enabled = idle) { settings = true }
            MenuTile("LIVE", live, idle && !video && mode == 0) { live = !live }
            val flashName = when (flash) { ImageCapture.FLASH_MODE_ON -> "ON"; ImageCapture.FLASH_MODE_AUTO -> "AUTO"; else -> "OFF" }
            MenuTile("Flash $flashName", flash != ImageCapture.FLASH_MODE_OFF, idle) {
                flash = when (flash) { ImageCapture.FLASH_MODE_OFF -> ImageCapture.FLASH_MODE_ON; ImageCapture.FLASH_MODE_ON -> ImageCapture.FLASH_MODE_AUTO; else -> ImageCapture.FLASH_MODE_OFF }
            }
            MenuTile(if (timer == 0) "Timer" else "${timer}s", timer > 0, idle) { timer = when (timer) { 0 -> 3; 3 -> 10; else -> 0 } }
            MenuTile(if (wide) "16:9" else "4:3", wide, idle && !video && mode != -3) { wide = !wide }
            MenuTile(listOf("Grid", "3×3", "Golden")[grid], grid > 0) { grid = (grid + 1) % 3 }
            MenuTile("Bidik", cross) { cross = !cross }
            MenuTile("Histogram", histogram, idle && !video && mode == 0 && !live) { histogram = !histogram }
            MenuTile("Scan QR", qr, idle && !video && mode == 0 && !live) { qr = !qr }
            MenuTile("Filter ${filters[filter]}", filter > 0, idle && !video) { filter = (filter + 1) % filters.size }
            MenuTile("Impor LUT", enabled = idle && !video) { pickLut.launch("*/*") }
            MenuTile("Watermark", mark, idle) { mark = !mark }
            MenuTile("WB ${whiteBalances[wb].first}", wb > 0, mode <= 0) { wb = (wb + 1) % whiteBalances.size }
            MenuTile("AE/AF Lock", locked, mode <= 0) { toggleLock() }
            MenuTile("Burst ×5", burst, idle && !video && mode == 0) { burst = !burst }
            MenuTile("Mirror", mirror, idle && front) { mirror = !mirror }
        }
        }
        Box(Modifier.weight(1f).fillMaxWidth().clip(RoundedCornerShape(28.dp))) {
            key(mode == -6) {
                AndroidView({ PreviewView(it).apply {
                    if (mode == -6) implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                    this.controller = controller
                    scaleType = PreviewView.ScaleType.FIT_CENTER
                    var downAt = 0L
                    var fingers = 1
                    setOnTouchListener { _, e ->
                        if (e.actionMasked == MotionEvent.ACTION_DOWN) { downAt = e.eventTime; fingers = 1 }
                        fingers = maxOf(fingers, e.pointerCount)
                        if (e.actionMasked == MotionEvent.ACTION_UP && fingers == 1 && e.eventTime - downAt < 300 && controller.isTapToFocusEnabled) {
                            focusAt = androidx.compose.ui.geometry.Offset(e.x, e.y); focusTap++
                        }
                        false // biarkan PreviewView tetap mengurus fokus dan cubit zoom
                    }
                } }, Modifier.fillMaxSize().graphicsLayer {
                    if (mode == -6) {
                        rotationZ = -tilt
                        val s = coverScale(tilt, 16f / 9f)
                        scaleX = s; scaleY = s
                    }
                })
            }
            FocusRing(focusAt, focusTap)
            CaptureAnimation(shot)
            if (liveActive) LiveAnimation()
            if (grid > 0) GridOverlay(grid == 2)
            if (cross) Crosshair(Modifier.align(Alignment.Center))
            if (mode == -3) XpanGuide()
            if (!video && mode == 0 && !live && (histogram || qr)) ScanOverlay(activity, controller, histogram, qr, Modifier.align(Alignment.TopStart))
            if (count > 0) Countdown(count, Modifier.align(Alignment.Center))
            if (recording != null && !liveActive) {
                Text((if (paused) "❚❚ JEDA " else "● ") + "%02d:%02d".format(seconds / 60, seconds % 60), color = if (paused) Gold else Color.Red,
                    modifier = Modifier.align(Alignment.TopCenter).padding(12.dp))
                // Mode Seimbang tidak bisa dijeda karena data kemiringan harus berjalan terus
                if (mode != -6) Box(Modifier.align(Alignment.TopEnd).padding(8.dp)) {
                    Pill(if (paused) "Lanjut" else "Jeda", paused) {
                        if (paused) recording?.resume() else recording?.pause()
                        paused = !paused
                    }
                }
            }
            if (lapsing) Text("Selang waktu: $lapseCount foto", color = Gold, modifier = Modifier.align(Alignment.TopCenter).padding(12.dp))
            if (busy && !lapsing) Row(Modifier.align(Alignment.TopEnd).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                androidx.compose.material3.CircularProgressIndicator(Modifier.size(16.dp), color = Gold, strokeWidth = 2.dp)
                Text("  Memproses", color = Color.White, fontSize = 11.sp)
            }
            if (!video) Box(Modifier.align(Alignment.BottomEnd).padding(end = 12.dp, bottom = 70.dp).size(40.dp)
                .glass(CircleShape).clickable(enabled = idle) { effects = !effects }, Alignment.Center) {
                Text("✦", color = if (filter > 0) Gold else Color.White, fontSize = 18.sp)
            }
            ZoomControl(zoom, minZoom, maxZoom, Modifier.align(Alignment.BottomCenter)) { controller.setZoomRatio(it) }
        }
        AnimatedVisibility(effects && !video, enter = Motion.panelIn, exit = Motion.panelOut) {
            FilterStrip(filter) { filter = it }
        }
        AnimatedVisibility(more || mode == -1 || mark, enter = Motion.panelIn, exit = Motion.panelOut) {
            Column {
        if (mark) Row(Modifier.padding(horizontal = 16.dp), Arrangement.spacedBy(8.dp), Alignment.CenterVertically) {
            androidx.compose.material3.OutlinedTextField(markText, { markText = it.take(30) }, singleLine = true,
                textStyle = androidx.compose.ui.text.TextStyle(color = Color.White), modifier = Modifier.weight(1f))
            Pill(listOf("Kiri", "Tengah", "Kanan")[markPos]) { markPos = (markPos + 1) % 3 }
        }
        if (mark) WatermarkPicker(markStyle) {
            markStyle = it
            prefs.edit().putInt("style", it).apply()
        }
        if (mark) MarkControls()
        Box(Modifier.animateContentSize(Motion.open())) {
        if (mode == -1 && !video) ProPanel(controller.cameraInfo, manual) { manual = it }
        else Row(Modifier.fillMaxWidth().padding(horizontal = 24.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("EV", color = Gold)
            Slider(ev, { v ->
                ev = v
                controller.cameraInfo?.exposureState?.takeIf { it.isExposureCompensationSupported }?.let {
                    val r = it.exposureCompensationRange
                    controller.cameraControl?.setExposureCompensationIndex((v * r.upper).toInt().coerceIn(r.lower, r.upper))
                }
            }, valueRange = -1f..1f, modifier = Modifier.padding(start = 12.dp))
        }
        }
            }
        }
        Box(Modifier.fillMaxWidth().padding(10.dp), Alignment.Center) {
            val press by animateFloatAsState(if (recording != null || lapsing) .6f else 1f, Motion.open(), label = "shutter")
            Box(Modifier.size(78.dp).border(4.dp, Color.White, CircleShape).padding(8.dp).clickable { shutter() }, Alignment.Center) {
                Box(Modifier.fillMaxSize(press).clip(if (recording != null || lapsing) RoundedCornerShape(10.dp) else CircleShape)
                    .background(if (video) Color.Red else Color.White))
            }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.onGloballyPositioned {
                thumbAt = it.positionInWindow() + androidx.compose.ui.geometry.Offset(it.size.width / 2f, it.size.height / 2f)
            }) { Thumbnail(activity, last, idle) { gallery = true } }
        Row(Modifier.weight(1f).padding(horizontal = 10.dp).slideModes().glass(CircleShape).horizontalScroll(rememberScrollState()).padding(4.dp), Arrangement.spacedBy(8.dp)) {
            val base = if (front) CameraSelector.DEFAULT_FRONT_CAMERA else CameraSelector.DEFAULT_BACK_CAMERA
            ModeText("VIDEO", video && mode == 0, idle) { video = true; mode = 0 }
            ModeText("SEIMBANG", mode == -6, idle && !front) { video = true; mode = -6 }
            ModeText("SINEMATIK", mode == -2, idle) { video = true; mode = -2 }
            ModeText("FOTO", !video && mode == 0, idle) { video = false; mode = 0 }
            ModeText("POTRET AI", mode == -5, idle) { video = false; mode = -5 }
            listOf("MALAM" to 3, "POTRET" to 1, "HDR" to 2).forEach { (name, id) ->
                val ok = extensions?.isExtensionAvailable(base, id) == true
                ModeText(name, !video && mode == id, idle && ok) { video = false; mode = id }
            }
            ModeText("PRO", !video && mode == -1, idle) { video = false; mode = -1 }
            ModeText("XPAN", mode == -3, idle) { video = false; mode = -3 }
            ModeText("SELANG WAKTU", mode == -4, idle) { video = false; mode = -4 }
            if (video) {
                ModeText("$fps fps", fps == 60, idle && mode == 0) { fps = if (fps == 30) 60 else 30 }
                ModeText("Stabil", stabilize, idle) { stabilize = !stabilize }
            }
            if (video) ModeText(quality, true, idle) { quality = when (quality) { "4K" -> "1080p"; "1080p" -> "720p"; else -> "4K" } }
        }
            Box(Modifier.size(48.dp).clip(CircleShape).background(Color.White.copy(alpha = .14f)).clickable(enabled = idle) {
                val next = if (front) CameraSelector.DEFAULT_BACK_CAMERA else CameraSelector.DEFAULT_FRONT_CAMERA
                if (controller.hasCamera(next)) { front = !front; ev = 0f; mode = 0; manual = Manual(); locked = false }
            }, Alignment.Center) { Text("⟳", color = Color.White, fontSize = 24.sp) }
        }
    }
    FlyingShot(activity, fly, thumbAt) { fly = null }
    AnimatedVisibility(gallery, enter = Motion.screenIn, exit = Motion.screenOut) {
        GalleryScreen(activity) { gallery = false }
    }
    AnimatedVisibility(settings, enter = Motion.sheetIn, exit = Motion.sheetOut) {
    SettingsPanel(haptic,
        extra = {
            fun save(key: String, on: Boolean) = prefs.edit().putBoolean(key, on).apply()
            fun label(name: String, on: Boolean) = "$name: ${if (on) "ON" else "OFF"}"
            Pill(label("Suara jepret", sound), sound) { sound = !sound; save("sound", sound) }
            Pill(label("Tombol volume untuk memotret", volumeKey), volumeKey) { volumeKey = !volumeKey; save("volume", volumeKey) }
            Pill(label("Layar tetap menyala", keepOn), keepOn) { keepOn = !keepOn; save("awake", keepOn) }
            Pill(label("Animasi", animationsOn), animationsOn) { animationsOn = !animationsOn; save("anim", animationsOn) }
            Pill(label("Periksa HP saat dibuka", checkOnStart), checkOnStart) { checkOnStart = !checkOnStart; save("check", checkOnStart) }
        },
        onHaptic = { haptic = !haptic; prefs.edit().putBoolean("haptic", haptic).apply() },
        onReset = {
            filter = 0; mark = false; markText = "Shot on GlassCam"; markPos = 0; grid = 1
            cross = false; mirror = true; timer = 0; haptic = true
            sound = true; volumeKey = true; keepOn = true; checkOnStart = true; animationsOn = true
            prefs.edit().putBoolean("haptic", true).putBoolean("sound", true).putBoolean("volume", true)
                .putBoolean("awake", true).putBoolean("check", true).putBoolean("anim", true).apply()
        },
        onClose = { settings = false })
    }
    AnimatedVisibility(!intro && ready, enter = fadeIn(), exit = fadeOut()) { CheckScreen(activity) { ready = false } }
    if (intro) IntroScreen { intro = false; prefs.edit().putBoolean("intro", true).apply() }
}
