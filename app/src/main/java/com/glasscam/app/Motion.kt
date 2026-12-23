package com.glasscam.app

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize

/** Satu gaya gerak untuk semua buka-tutup: lembut, tanpa sentakan. */
object Motion {
    private val ease = CubicBezierEasing(.2f, .8f, .2f, 1f)
    fun <T> open() = tween<T>(420, easing = ease)
    fun <T> close() = tween<T>(260, easing = ease)

    val panelIn = fadeIn(open()) + expandVertically(open())
    val panelOut = fadeOut(close()) + shrinkVertically(close())
    val screenIn = fadeIn(open()) + scaleIn(open(), initialScale = .94f)
    val screenOut = fadeOut(close()) + scaleOut(close(), targetScale = .94f)
    val sheetIn = slideInVertically(open()) { it } + fadeIn(open())
    val sheetOut = slideOutVertically(close()) { it } + fadeOut(close())
}

/** Kilatan singkat saat foto diambil. */
@androidx.compose.runtime.Composable
fun ShutterFlash(active: Boolean) {
    val alpha = androidx.compose.runtime.remember { Animatable(0f) }
    androidx.compose.runtime.LaunchedEffect(active) {
        if (active) { alpha.snapTo(.85f); alpha.animateTo(0f, tween(320)) }
    }
    androidx.compose.foundation.layout.Box(androidx.compose.ui.Modifier.fillMaxSize()
        .background(androidx.compose.ui.graphics.Color.Black.copy(alpha = alpha.value)))
}
