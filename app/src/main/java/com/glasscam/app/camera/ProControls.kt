@file:androidx.annotation.OptIn(androidx.camera.camera2.interop.ExperimentalCamera2Interop::class)
package com.glasscam.app

import android.hardware.camera2.CameraCharacteristics as Info
import android.hardware.camera2.CameraMetadata as Meta
import android.hardware.camera2.CaptureRequest as Req
import androidx.camera.camera2.interop.*
import androidx.camera.view.LifecycleCameraController

data class ProCaps(val iso: IntRange?, val shutter: LongRange?, val focusMax: Float, val ev: IntRange, val wb: List<Int>)

/** null pada iso/shutter atau 0 pada fokus berarti HP tidak mendukung. */
fun LifecycleCameraController.proCaps(): ProCaps? {
    val info = cameraInfo ?: return null
    val c = Camera2CameraInfo.from(info)
    val manual = c.getCameraCharacteristic(Info.REQUEST_AVAILABLE_CAPABILITIES)
        ?.contains(Meta.REQUEST_AVAILABLE_CAPABILITIES_MANUAL_SENSOR) == true
    val iso = c.getCameraCharacteristic(Info.SENSOR_INFO_SENSITIVITY_RANGE)
    val time = c.getCameraCharacteristic(Info.SENSOR_INFO_EXPOSURE_TIME_RANGE)
    val ev = info.exposureState.exposureCompensationRange
    return ProCaps(
        if (manual) iso?.let { it.lower..it.upper } else null,
        if (manual) time?.let { it.lower..minOf(it.upper, 250_000_000L) } else null,
        c.getCameraCharacteristic(Info.LENS_INFO_MINIMUM_FOCUS_DISTANCE) ?: 0f,
        ev.lower..ev.upper,
        c.getCameraCharacteristic(Info.CONTROL_AWB_AVAILABLE_MODES)?.toList() ?: emptyList())
}

/** ISO dan shutter berlaku berpasangan karena auto exposure harus dimatikan. */
fun LifecycleCameraController.applyPro(iso: Int?, shutter: Long?, focus: Float?, wb: Int) {
    val control = cameraControl ?: return
    val o = CaptureRequestOptions.Builder()
    o.setCaptureRequestOption(Req.CONTROL_AWB_MODE, wb)
    if (iso != null && shutter != null) {
        o.setCaptureRequestOption(Req.CONTROL_AE_MODE, Meta.CONTROL_AE_MODE_OFF)
        o.setCaptureRequestOption(Req.SENSOR_SENSITIVITY, iso)
        o.setCaptureRequestOption(Req.SENSOR_EXPOSURE_TIME, shutter)
    }
    if (focus != null) {
        o.setCaptureRequestOption(Req.CONTROL_AF_MODE, Meta.CONTROL_AF_MODE_OFF)
        o.setCaptureRequestOption(Req.LENS_FOCUS_DISTANCE, focus)
    }
    Camera2CameraControl.from(control).setCaptureRequestOptions(o.build())
}
