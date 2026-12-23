package com.glasscam.app

import android.content.Context
import android.graphics.*
import android.os.Build
import android.os.Handler
import android.os.HandlerThread
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import android.provider.Settings
import androidx.compose.ui.graphics.toArgb
import androidx.camera.effects.OverlayEffect
import androidx.core.util.Consumer
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun phoneName(context: Context): String =
    Settings.Global.getString(context.contentResolver, "device_name")?.takeIf { it.isNotBlank() } ?: Build.MODEL

/** Gambar watermark yang sama untuk preview, video, dan foto. */
fun drawWatermark(canvas: Canvas, width: Float, height: Float, text: String, phone: String, style: Int, position: Int) {
    val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textSize = minOf(width, height) * listOf(.026f, .035f, .046f)[MarkOptions.size]
        setShadowLayer(8f, 0f, 2f, Color.BLACK)
    }
    val date = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.US).format(Date())
    val line = listOfNotNull(text.ifBlank { "GlassCam" }, phone.takeIf { MarkOptions.phone }, date.takeIf { MarkOptions.date })
        .joinToString("  •  ")
    val margin = minOf(width, height) * .04f
    val room = width - margin * 2
    if (paint.measureText(line) > room) paint.textSize *= room / paint.measureText(line)
    paint.textAlign = listOf(Paint.Align.LEFT, Paint.Align.CENTER, Paint.Align.RIGHT)[position]
    val x = listOf(margin, width / 2, width - margin)[position]
    val y = if (MarkOptions.top) margin + paint.textSize * 1.6f else height - margin
    if (style == 1) { paint.color = 0xFFFF9F0A.toInt(); paint.typeface = Typeface.MONOSPACE }
    if (style == 2) canvas.drawRoundRect(margin / 2, y - paint.textSize * 1.6f, width - margin / 2, y + paint.textSize * .7f,
        paint.textSize, paint.textSize, Paint().apply { color = 0x66000000 })
    if (style == 3) {
        val bar = maxOf(margin * 2.5f, paint.textSize * 2.4f)
        canvas.drawRect(0f, if (MarkOptions.top) 0f else height - bar, width, if (MarkOptions.top) maxOf(bar, y + paint.textSize) else height,
            Paint().apply { color = Color.WHITE })
        paint.color = Color.BLACK
        paint.clearShadowLayer()
    }
    if (style == 4) {
        val pad = paint.textSize * .8f
        val wide = paint.measureText(line)
        val left = listOf(x, x - wide / 2, x - wide)[position] - pad
        val box = RectF(maxOf(2f, left), y - paint.textSize - pad * .7f, minOf(width - 2f, left + wide + pad * 2), y + pad * .8f)
        val radius = box.height() / 2
        val tint = glassStyles[glassIndex].accent.toArgb()
        val clear = tint and 0x00FFFFFF
        // isi kaca: warna tipis dengan pantulan di bagian atas
        canvas.drawRoundRect(box, radius, radius, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(0f, box.top, 0f, box.bottom,
                intArrayOf(0x70FFFFFF, clear or 0x38000000, 0x40FFFFFF), floatArrayOf(0f, .55f, 1f), Shader.TileMode.CLAMP)
        })
        canvas.drawRoundRect(box, radius, radius, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.style = Paint.Style.STROKE
            strokeWidth = paint.textSize * .09f
            shader = LinearGradient(box.left, box.top, box.right, box.bottom,
                intArrayOf(0xE6FFFFFF.toInt(), clear or 0x55000000, 0xB3FFFFFF.toInt()), null, Shader.TileMode.CLAMP)
        })
    }
    canvas.drawText(line, x, y, paint)
}

class LiveWatermark(private val phone: String) {
    @Volatile var text = ""
    @Volatile var style = 0
    @Volatile var position = 0
    private val thread = HandlerThread("watermark").apply { start() }
    private val effects = mutableMapOf<Int, OverlayEffect>()

    fun effect(targets: Int): OverlayEffect = effects.getOrPut(targets) {
        OverlayEffect(targets, 0, Handler(thread.looper), Consumer<Throwable> { }).apply {
            setOnDrawListener { frame ->
                val canvas = frame.overlayCanvas
                canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR)
                val crop = frame.cropRect
                val turned = frame.rotationDegrees % 180 != 0
                val w = (if (turned) crop.height() else crop.width()).toFloat()
                val h = (if (turned) crop.width() else crop.height()).toFloat()
                canvas.save()
                canvas.translate(crop.exactCenterX(), crop.exactCenterY())
                canvas.rotate(-frame.rotationDegrees.toFloat())
                if (frame.isMirroring) canvas.scale(-1f, 1f)
                canvas.translate(-w / 2, -h / 2)
                drawWatermark(canvas, w, h, text, phone, style, position)
                canvas.restore()
                true
            }
        }
    }

    fun close() {
        effects.values.forEach { it.close() }
        thread.quitSafely()
    }
}

/** Watermark di layar untuk foto: digambar di atas preview, gambar kamera tidak diproses ulang. */
@androidx.compose.runtime.Composable
fun PreviewWatermark(wide: Boolean, text: String, style: Int, position: Int) {
    val phone = phoneName(androidx.compose.ui.platform.LocalContext.current)
    androidx.compose.foundation.Canvas(androidx.compose.ui.Modifier.fillMaxSize()) {
        val ratio = if (wide) 9f / 16f else 3f / 4f
        val w = minOf(size.width, size.height * ratio)
        val h = w / ratio
        drawIntoCanvas {
            it.nativeCanvas.save()
            it.nativeCanvas.translate((size.width - w) / 2, (size.height - h) / 2)
            drawWatermark(it.nativeCanvas, w, h, text, phone, style, position)
            it.nativeCanvas.restore()
        }
    }
}

/** Ukuran asli file yang tersimpan, supaya resolusinya bisa dicek. */
fun sizeText(context: Context, uri: android.net.Uri?, video: Boolean): String {
    if (uri == null) return ""
    return runCatching {
        if (video) {
            val r = android.media.MediaMetadataRetriever()
            try {
                r.setDataSource(context, uri)
                "${r.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)}×" +
                    "${r.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)}"
            } finally { r.release() }
        } else {
            val o = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            context.contentResolver.openInputStream(uri)!!.use { BitmapFactory.decodeStream(it, null, o) }
            "${o.outWidth}×${o.outHeight} (%.1f MP)".format(o.outWidth * o.outHeight / 1_000_000f)
        }
    }.getOrDefault("")
}
