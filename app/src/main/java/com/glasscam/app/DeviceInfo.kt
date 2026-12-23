package com.glasscam.app

import android.app.ActivityManager
import android.content.Context
import android.hardware.camera2.CameraCharacteristics as CC
import android.hardware.camera2.CameraManager
import android.os.Build

fun ramGb(context: Context): Float {
    val info = ActivityManager.MemoryInfo()
    (context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager).getMemoryInfo(info)
    return info.totalMem / 1_073_741_824f
}

/** Ringkasan komponen HP dan kemampuan tiap kamera. */
fun deviceReport(context: Context): List<Pair<String, String>> {
    val rows = mutableListOf(
        "HP" to "${Build.MANUFACTURER} ${Build.MODEL}",
        "Chipset" to if (Build.VERSION.SDK_INT >= 31) Build.SOC_MODEL else Build.HARDWARE,
        "Android" to "${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})",
        "RAM" to "%.1f GB".format(ramGb(context))
    )
    runCatching {
        val manager = context.getSystemService(Context.CAMERA_SERVICE) as CameraManager
        manager.cameraIdList.forEach { id ->
            val c = manager.getCameraCharacteristics(id)
            val side = if (c.get(CC.LENS_FACING) == CC.LENS_FACING_FRONT) "depan" else "belakang"
            val size = c.get(CC.SENSOR_INFO_PIXEL_ARRAY_SIZE)
            val mp = if (size == null) "?" else "%.1f".format(size.width * size.height / 1e6)
            val focal = c.get(CC.LENS_INFO_AVAILABLE_FOCAL_LENGTHS)?.joinToString { "$it mm" } ?: "?"
            val ois = c.get(CC.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION)?.contains(CC.LENS_OPTICAL_STABILIZATION_MODE_ON) == true
            val manual = c.get(CC.REQUEST_AVAILABLE_CAPABILITIES)?.contains(CC.REQUEST_AVAILABLE_CAPABILITIES_MANUAL_SENSOR) == true
            val fps = c.get(CC.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)?.maxOfOrNull { it.upper } ?: 0
            rows.add("Kamera $id ($side)" to
                "$mp MP, lensa $focal\nOIS: ${if (ois) "ada" else "tidak"}, manual: ${if (manual) "ada" else "tidak"}, maks $fps fps")
        }
    }
    return rows
}
