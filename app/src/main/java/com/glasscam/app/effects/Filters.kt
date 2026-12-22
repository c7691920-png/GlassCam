package com.glasscam.app

import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Paint

/** Filter warna; matriks yang sama dipakai untuk preview dan hasil foto. */
enum class PhotoFilter(val title: String, private val values: FloatArray?) {
    NATURAL("Natural", null),
    NOIR("Noir", floatArrayOf(.3f,.59f,.11f,0f,0f, .3f,.59f,.11f,0f,0f, .3f,.59f,.11f,0f,0f, 0f,0f,0f,1f,0f)),
    WARM("Hangat", floatArrayOf(1.1f,0f,0f,0f,8f, 0f,1.02f,0f,0f,2f, 0f,0f,.88f,0f,0f, 0f,0f,0f,1f,0f)),
    VINTAGE("Vintage", floatArrayOf(.9f,.15f,0f,0f,12f, .05f,.88f,.05f,0f,8f, 0f,.1f,.75f,0f,16f, 0f,0f,0f,1f,0f));

    fun matrix() = values?.let { ColorMatrix(it) }

    fun paint() = Paint(Paint.FILTER_BITMAP_FLAG).also { p ->
        values?.let { p.colorFilter = ColorMatrixColorFilter(ColorMatrix(it)) }
    }
}
