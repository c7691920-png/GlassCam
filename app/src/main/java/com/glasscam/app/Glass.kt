package com.glasscam.app

import androidx.compose.foundation.background
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

class GlassStyle(val name: String, val accent: Color, val tint: Color)

val glassStyles = listOf(
    GlassStyle("Emas", Color(0xFFFFD60A), Color(0xFFFFE9A0)),
    GlassStyle("Biru", Color(0xFF64D2FF), Color(0xFF3B9BFF)),
    GlassStyle("Ungu", Color(0xFFD19BFF), Color(0xFF9B5CFF)),
    GlassStyle("Pink", Color(0xFFFF7EB6), Color(0xFFFF4D94)),
    GlassStyle("Hijau", Color(0xFF5BE584), Color(0xFF22C55E)),
    GlassStyle("Putih", Color(0xFFFFFFFF), Color(0xFFFFFFFF))
)

var glassIndex by mutableIntStateOf(0)

/** Lapisan kaca berwarna dengan tepi lembut bertingkat. */
fun Modifier.glass(shape: Shape): Modifier {
    val tint = glassStyles[glassIndex].tint
    return clip(shape)
        .background(Brush.linearGradient(listOf(tint.copy(alpha = .24f), tint.copy(alpha = .07f), tint.copy(alpha = .18f))))
        .drawWithCache {
            val outline = shape.createOutline(size, layoutDirection, this)
            val shine = Brush.verticalGradient(0f to Color.White.copy(alpha = .26f), .5f to Color.White.copy(alpha = .03f), 1f to Color.White.copy(alpha = .12f))
            // cahaya berputar di tepi: peralihan bertahap supaya tidak ada sambungan kasar
            val rim = Brush.linearGradient(
                0f to Color.White.copy(alpha = .8f), .25f to tint.copy(alpha = .3f), .5f to Color.White.copy(alpha = .08f),
                .75f to tint.copy(alpha = .3f), 1f to Color.White.copy(alpha = .6f))
            onDrawBehind {
                drawOutline(outline, shine)
                drawOutline(outline, tint.copy(alpha = .06f), style = Stroke(7.dp.toPx()))
                drawOutline(outline, tint.copy(alpha = .1f), style = Stroke(4.dp.toPx()))
                drawOutline(outline, rim, style = Stroke(2.dp.toPx()))
            }
        }
}
