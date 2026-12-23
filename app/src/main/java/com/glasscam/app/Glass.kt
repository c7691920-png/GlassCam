package com.glasscam.app

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/** Lapisan kaca: isi bening, pantulan cahaya di atas, dan tepi berkilau. */
fun Modifier.glass(shape: Shape): Modifier = clip(shape)
    .background(Brush.verticalGradient(0f to Color.White.copy(alpha = .24f), .45f to Color.White.copy(alpha = .08f), 1f to Color.White.copy(alpha = .15f)))
    .border(1.dp, Brush.linearGradient(listOf(Color.White.copy(alpha = .7f), Color.White.copy(alpha = .05f), Color.White.copy(alpha = .35f))), shape)
