package com.hinnka.mycamera.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/** Lapisan kaca ringan: gradasi tembus pandang dengan kilau di tepi. */
fun Modifier.glassSurface(shape: Shape): Modifier = this
    .background(
        Brush.verticalGradient(listOf(Color(0x40FFFFFF), Color(0x1A6FE7FF), Color(0x267A5CFF))),
        shape
    )
    .border(
        1.dp,
        Brush.linearGradient(listOf(Color(0x99FFFFFF), Color(0x14FFFFFF), Color(0x667A5CFF))),
        shape
    )
