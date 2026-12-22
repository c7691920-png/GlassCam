package com.glasscam.app

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*

val Ink = Color(0xFF050505)
val Accent = Color(0xFF7FD4FF)

/** Lapisan kaca: bayangan, tint gelap, gradien, kilau atas, tepi pantulan. */
fun Modifier.glass(shape: Shape = CircleShape) = this
    .shadow(12.dp, shape, clip = false, ambientColor = Color.Black.copy(.4f))
    .clip(shape)
    .background(Color.Black.copy(.28f))
    .background(Brush.linearGradient(listOf(Color.White.copy(.20f), Color.White.copy(.05f), Color.White.copy(.11f))))
    .drawWithContent {
        drawRect(Brush.verticalGradient(listOf(Color.White.copy(.16f), Color.Transparent), endY = size.height * .45f))
        drawContent()
    }
    .border(1.dp, Brush.linearGradient(listOf(Color.White.copy(.55f), Color.White.copy(.08f), Color.White.copy(.30f)),
        start = Offset.Zero, end = Offset.Infinite), shape)

/** Umpan balik tekan dengan pegas. */
@Composable
fun Modifier.press(enabled: Boolean = true, onClick: () -> Unit): Modifier {
    val source = remember { MutableInteractionSource() }
    val down by source.collectIsPressedAsState()
    val s by animateFloatAsState(if (down) .9f else 1f, spring(dampingRatio = .45f, stiffness = 500f), label = "press")
    return scale(s).clickable(source, null, enabled = enabled, onClick = onClick)
}

@Composable
fun GlassChip(text: String, modifier: Modifier = Modifier, active: Boolean = false, onClick: () -> Unit) {
    Box(modifier.press(onClick = onClick).glass().defaultMinSize(48.dp, 48.dp).padding(horizontal = 14.dp),
        contentAlignment = Alignment.Center) {
        Text(text, color = if (active) Accent else Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
    }
}
