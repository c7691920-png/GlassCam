package com.glasscam.app

import android.hardware.camera2.CameraCharacteristics as CC
import android.hardware.camera2.CameraMetadata
import android.hardware.camera2.CaptureRequest as CR
import androidx.activity.ComponentActivity
import androidx.camera.camera2.interop.Camera2CameraControl
import androidx.camera.camera2.interop.Camera2CameraInfo
import androidx.camera.camera2.interop.CaptureRequestOptions
import androidx.camera.extensions.ExtensionsManager
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.LifecycleCameraController
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

@Composable
fun rememberExtensions(activity: ComponentActivity): ExtensionsManager? {
    var manager by remember { mutableStateOf<ExtensionsManager?>(null) }
    LaunchedEffect(Unit) {
        val main = ContextCompat.getMainExecutor(activity)
        val provider = ProcessCameraProvider.getInstance(activity)
        provider.addListener({
            val future = ExtensionsManager.getInstanceAsync(activity, provider.get())
            future.addListener({ manager = runCatching { future.get() }.getOrNull() }, main)
        }, main)
    }
    return manager
}

val whiteBalances = listOf(
    "Auto" to CR.CONTROL_AWB_MODE_AUTO,
    "Tungsten" to CR.CONTROL_AWB_MODE_INCANDESCENT,
    "Neon" to CR.CONTROL_AWB_MODE_FLUORESCENT,
    "Siang" to CR.CONTROL_AWB_MODE_DAYLIGHT,
    "Mendung" to CR.CONTROL_AWB_MODE_CLOUDY_DAYLIGHT,
    "Teduh" to CR.CONTROL_AWB_MODE_SHADE
)

data class Manual(val iso: Float? = null, val shutter: Float = .4f, val focus: Float? = null)

private fun <T : Any> read(info: androidx.camera.core.CameraInfo, key: CC.Key<T>): T? =
    Camera2CameraInfo.from(info).getCameraCharacteristic(key)

fun manualSupported(info: androidx.camera.core.CameraInfo?) = info != null &&
    read(info, CC.REQUEST_AVAILABLE_CAPABILITIES)?.contains(CameraMetadata.REQUEST_AVAILABLE_CAPABILITIES_MANUAL_SENSOR) == true

fun shutterNanos(info: androidx.camera.core.CameraInfo, x: Float): Long {
    val range = read(info, CC.SENSOR_INFO_EXPOSURE_TIME_RANGE) ?: return 10_000_000L
    val low = maxOf(range.lower, 125_000L).toDouble()
    val high = minOf(range.upper, 250_000_000L).toDouble()
    return (low * Math.pow(high / low, x.toDouble())).toLong()
}

fun applyControls(
    control: androidx.camera.core.CameraControl, info: androidx.camera.core.CameraInfo,
    manual: Manual?, wb: Int, locked: Boolean, cinema: Boolean, fps: Int, stabilize: Boolean
) {
    val b = CaptureRequestOptions.Builder()
    if (read(info, CC.CONTROL_AWB_AVAILABLE_MODES)?.contains(wb) == true) b.setCaptureRequestOption(CR.CONTROL_AWB_MODE, wb)
    if (locked) {
        b.setCaptureRequestOption(CR.CONTROL_AE_LOCK, true)
        b.setCaptureRequestOption(CR.CONTROL_AWB_LOCK, true)
    }
    if (cinema) read(info, CC.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)?.firstOrNull { it.lower == 24 && it.upper == 24 }
        ?.let { b.setCaptureRequestOption(CR.CONTROL_AE_TARGET_FPS_RANGE, it) }
    if (fps > 0 && !cinema) read(info, CC.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)?.firstOrNull { it.lower == fps && it.upper == fps }
        ?.let { b.setCaptureRequestOption(CR.CONTROL_AE_TARGET_FPS_RANGE, it) }
    if (stabilize && read(info, CC.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)?.contains(CR.CONTROL_VIDEO_STABILIZATION_MODE_ON) == true)
        b.setCaptureRequestOption(CR.CONTROL_VIDEO_STABILIZATION_MODE, CR.CONTROL_VIDEO_STABILIZATION_MODE_ON)
    // Foto: minta pemrosesan terbaik dari sensor agar tidak bernoda dan tetap tajam
    if (fps == 0) {
        val hqNr = CR.NOISE_REDUCTION_MODE_HIGH_QUALITY
        if (read(info, CC.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES)?.contains(hqNr) == true)
            b.setCaptureRequestOption(CR.NOISE_REDUCTION_MODE, hqNr)
        val hqEdge = CR.EDGE_MODE_HIGH_QUALITY
        if (read(info, CC.EDGE_AVAILABLE_EDGE_MODES)?.contains(hqEdge) == true)
            b.setCaptureRequestOption(CR.EDGE_MODE, hqEdge)
        b.setCaptureRequestOption(CR.JPEG_QUALITY, 100.toByte())
    }
    val ois = CR.LENS_OPTICAL_STABILIZATION_MODE_ON
    if (read(info, CC.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION)?.contains(ois) == true)
        b.setCaptureRequestOption(CR.LENS_OPTICAL_STABILIZATION_MODE, ois)
    if (manual != null && manualSupported(info)) {
        val range = read(info, CC.SENSOR_INFO_SENSITIVITY_RANGE)
        if (manual.iso != null && range != null) {
            b.setCaptureRequestOption(CR.CONTROL_AE_MODE, CR.CONTROL_AE_MODE_OFF)
            b.setCaptureRequestOption(CR.SENSOR_SENSITIVITY, (range.lower + manual.iso * (range.upper - range.lower)).toInt())
            b.setCaptureRequestOption(CR.SENSOR_EXPOSURE_TIME, shutterNanos(info, manual.shutter))
        }
        val nearest = read(info, CC.LENS_INFO_MINIMUM_FOCUS_DISTANCE) ?: 0f
        if (manual.focus != null && nearest > 0f) {
            b.setCaptureRequestOption(CR.CONTROL_AF_MODE, CR.CONTROL_AF_MODE_OFF)
            b.setCaptureRequestOption(CR.LENS_FOCUS_DISTANCE, manual.focus * nearest)
        }
    }
    Camera2CameraControl.from(control).setCaptureRequestOptions(b.build())
}

@Composable
fun ProPanel(info: androidx.camera.core.CameraInfo?, manual: Manual, onChange: (Manual) -> Unit) {
    if (!manualSupported(info)) {
        Text("HP ini tidak mendukung ISO/shutter/fokus manual", color = Gold, modifier = Modifier.padding(16.dp))
        return
    }
    val time = shutterNanos(info!!, manual.shutter)
    Column(Modifier.padding(horizontal = 24.dp)) {
        Text(if (manual.iso == null) "ISO & shutter: AUTO (geser)" else "ISO ${(manual.iso * 100).toInt()}%  Shutter 1/${1_000_000_000L / time}", color = Gold)
        Slider(manual.iso ?: .2f, { onChange(manual.copy(iso = it)) })
        if (manual.iso != null) Slider(manual.shutter, { onChange(manual.copy(shutter = it)) })
        Text(if (manual.focus == null) "Fokus: AUTO (geser)" else "Fokus manual (kiri = jauh)", color = Gold)
        Slider(manual.focus ?: 0f, { onChange(manual.copy(focus = it)) })
        Pill("Reset ke Auto") { onChange(Manual()) }
    }
}
