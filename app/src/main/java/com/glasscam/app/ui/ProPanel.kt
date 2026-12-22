package com.glasscam.app

import androidx.camera.view.LifecycleCameraController
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.*

@Composable
fun ProPanel(camera: LifecycleCameraController) {
    val caps = remember { camera.proCaps() } ?: return
    var iso by remember { mutableStateOf<Float?>(null) }
    var time by remember { mutableStateOf<Float?>(null) }
    var focus by remember { mutableStateOf<Float?>(null) }
    var ev by remember { mutableFloatStateOf(0f) }
    var wb by remember { mutableIntStateOf(1) }
    fun apply() {
        val manual = iso != null || time != null
        camera.applyPro(
            if (manual) caps.iso?.let { (iso ?: 100f).toInt().coerceIn(it.first, it.last) } else null,
            if (manual) caps.shutter?.let { ((time ?: 16f) * 1_000_000).toLong().coerceIn(it.first, it.last) } else null,
            focus, wb)
    }
    @Composable fun line(label: String, value: Float, range: ClosedFloatingPointRange<Float>?, set: (Float) -> Unit) {
        Text(if (range == null) "$label: tidak didukung HP ini" else label, color = Color.White, fontSize = 12.sp)
        if (range != null) Slider(value.coerceIn(range), { set(it) }, valueRange = range)
    }
    Column(Modifier.padding(horizontal = 16.dp).glass(RoundedCornerShape(24.dp)).padding(14.dp)) {
        line("ISO ${iso?.toInt() ?: "auto"}", iso ?: 100f, caps.iso?.let { it.first.toFloat()..it.last.toFloat() }) { iso = it; apply() }
        line("Shutter ${time?.let { "%.1f ms".format(it) } ?: "auto"}", time ?: 16f,
            caps.shutter?.let { it.first / 1e6f..it.last / 1e6f }) { time = it; apply() }
        line("Fokus ${if (focus == null) "auto" else "manual"}", focus ?: 0f,
            if (caps.focusMax > 0f) 0f..caps.focusMax else null) { focus = it; apply() }
        line("EV ${ev.toInt()}", ev, if (caps.ev.first < caps.ev.last) caps.ev.first.toFloat()..caps.ev.last.toFloat() else null) {
            ev = it; camera.cameraControl?.setExposureCompensationIndex(it.toInt())
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf(1 to "Auto", 5 to "Siang", 6 to "Mendung", 2 to "Lampu").filter { it.first in caps.wb }.forEach { (mode, name) ->
                GlassChip(name, active = wb == mode) { wb = mode; apply() }
            }
        }
        GlassChip("Reset") { iso = null; time = null; focus = null; ev = 0f; wb = 1; apply(); camera.cameraControl?.setExposureCompensationIndex(0) }
    }
}
