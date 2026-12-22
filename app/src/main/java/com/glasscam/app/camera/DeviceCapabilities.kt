package com.glasscam.app

/** Preset zoom yang benar-benar didukung kamera (toleransi untuk ultrawide 0.6x). */
fun zoomPresets(min: Float, max: Float) = listOf(.5f, 1f, 2f, 3f, 5f, 10f).filter { it >= min - .11f && it <= max }
