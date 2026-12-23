package com.glasscam.app

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp

/** Satu mode pada bilah: posisi di layar dan aksi memilihnya. */
class ModeEntry(var x: Float, var active: Boolean, var enabled: Boolean, var pick: () -> Unit)

val modeEntries = mutableMapOf<String, ModeEntry>()

/** Tekan dan tahan bilah, lalu geser untuk berpindah mode. */
fun Modifier.slideModes(): Modifier = composed {
    val haptic = LocalHapticFeedback.current
    var held by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (held) 1.08f else 1f, label = "tahan")
    graphicsLayer { scaleX = scale; scaleY = scale }.pointerInput(Unit) {
        var order = emptyList<ModeEntry>()
        var index = 0
        var moved = 0f
        detectDragGesturesAfterLongPress(
            onDragStart = {
                held = true
                moved = 0f
                order = modeEntries.values.filter { it.enabled }.sortedBy { it.x }
                index = order.indexOfFirst { it.active }.coerceAtLeast(0)
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            },
            onDragEnd = { held = false },
            onDragCancel = { held = false },
            onDrag = { change, amount ->
                change.consume()
                moved += amount.x
                val step = 56.dp.toPx()
                while (kotlin.math.abs(moved) >= step && order.isNotEmpty()) {
                    val direction = if (moved > 0) 1 else -1
                    moved -= direction * step
                    val next = (index + direction).coerceIn(0, order.size - 1)
                    if (next != index) {
                        index = next
                        order[index].pick()
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    }
                }
            })
    }
}
