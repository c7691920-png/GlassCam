package com.glasscam.app

import androidx.compose.animation.*
import androidx.compose.animation.core.*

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
