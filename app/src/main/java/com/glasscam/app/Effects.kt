package com.glasscam.app

import android.graphics.*
import android.media.ExifInterface
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.core.content.ContextCompat
import java.util.concurrent.Executors

val watermarkStyles = listOf("Klasik", "Film", "Kaca", "Bingkai")
val filters = listOf("Asli", "B&W", "Hangat", "Dingin", "Vivid", "Sepia", "Vignette", "LUT")
private val worker = Executors.newSingleThreadExecutor()

private fun matrixFor(filter: Int) = ColorMatrix().apply {
    when (filter) {
        1 -> setSaturation(0f)
        2 -> setScale(1.1f, 1.02f, .88f, 1f)
        3 -> setScale(.9f, 1f, 1.12f, 1f)
        4 -> setSaturation(1.35f)
        5 -> { setSaturation(0f); postConcat(ColorMatrix().apply { setScale(1.15f, 1f, .8f, 1f) }) }
    }
}

/** Terapkan filter dan watermark ke foto yang sudah tersimpan. */
fun applyEffects(activity: ComponentActivity, uri: Uri, filter: Int, watermark: Boolean, text: String, position: Int, done: (Boolean) -> Unit) {
    worker.execute {
        val ok = runCatching {
            val cr = activity.contentResolver
            val orientation = cr.openInputStream(uri)!!.use {
                ExifInterface(it).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1)
            }
            val source = cr.openInputStream(uri)!!.use { BitmapFactory.decodeStream(it) }
            val m = Matrix()
            when (orientation) {
                2 -> m.postScale(-1f, 1f)
                3 -> m.postRotate(180f)
                4 -> m.postScale(1f, -1f)
                5 -> { m.postRotate(90f); m.postScale(-1f, 1f) }
                6 -> m.postRotate(90f)
                7 -> { m.postRotate(270f); m.postScale(-1f, 1f) }
                8 -> m.postRotate(270f)
            }
            val upright = Bitmap.createBitmap(source, 0, 0, source.width, source.height, m, true)
            val out = Bitmap.createBitmap(upright.width, upright.height, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(out)
            canvas.drawBitmap(upright, 0f, 0f, Paint().apply { colorFilter = ColorMatrixColorFilter(matrixFor(filter)) })
            if (filter == 7) applyCube(out, java.io.File(activity.filesDir, "lut.cube"))
            if (filter == 6) {
                val radius = maxOf(out.width, out.height) * .7f
                canvas.drawRect(0f, 0f, out.width.toFloat(), out.height.toFloat(), Paint().apply {
                    shader = RadialGradient(out.width / 2f, out.height / 2f, radius,
                        intArrayOf(Color.TRANSPARENT, Color.TRANSPARENT, 0xCC000000.toInt()),
                        floatArrayOf(0f, .55f, 1f), Shader.TileMode.CLAMP)
                })
            }
            if (watermark) {
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.WHITE
                    textSize = out.width * .035f
                    setShadowLayer(8f, 0f, 2f, Color.BLACK)
                }
                val date = java.text.SimpleDateFormat("dd/MM/yyyy HH:mm", java.util.Locale.US).format(java.util.Date())
                val line = "${text.ifBlank { "GlassCam" }}  •  $date"
                val margin = out.width * .04f
                paint.textAlign = listOf(Paint.Align.LEFT, Paint.Align.CENTER, Paint.Align.RIGHT)[position]
                val x = listOf(margin, out.width / 2f, out.width - margin)[position]
                val style = activity.getSharedPreferences("glasscam", 0).getInt("style", 0)
                val y = out.height - margin
                if (style == 1) { paint.color = 0xFFFF9F0A.toInt(); paint.typeface = Typeface.MONOSPACE }
                if (style == 2) canvas.drawRoundRect(margin / 2, y - paint.textSize * 1.6f, out.width - margin / 2, y + paint.textSize * .7f,
                    paint.textSize, paint.textSize, Paint().apply { color = 0x66000000 })
                if (style == 3) {
                    canvas.drawRect(0f, out.height - margin * 2.5f, out.width.toFloat(), out.height.toFloat(), Paint().apply { color = Color.WHITE })
                    paint.color = Color.BLACK
                    paint.clearShadowLayer()
                }
                canvas.drawText(line, x, y, paint)
            }
            cr.openOutputStream(uri, "wt")!!.use { out.compress(Bitmap.CompressFormat.JPEG, 100, it) }
        }.isSuccess
        ContextCompat.getMainExecutor(activity).execute { done(ok) }
    }
}
