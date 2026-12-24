package com.glasscam.app

import android.graphics.*
import android.media.ExifInterface
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.core.content.ContextCompat
import com.google.android.gms.tasks.Tasks
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.segmentation.Segmentation
import com.google.mlkit.vision.segmentation.selfie.SelfieSegmenterOptions
import java.util.concurrent.Executors

private val worker = Executors.newSingleThreadExecutor()

/** Buramkan latar belakang foto. done(false) berarti foto asli dibiarkan. */
fun applyPortrait(activity: ComponentActivity, uri: Uri, done: (Boolean) -> Unit) {
    worker.execute {
        val ok = try {
            // Coba resolusi tinggi dulu; turunkan hanya kalau memori HP tidak cukup
            try { blurBackground(activity, uri, 4096) }
            catch (e: OutOfMemoryError) { blurBackground(activity, uri, 3072) }
        } catch (e: Throwable) {
            false
        }
        ContextCompat.getMainExecutor(activity).execute { done(ok) }
    }
}

private fun blurBackground(activity: ComponentActivity, uri: Uri, limit: Int): Boolean {
    val cr = activity.contentResolver
    val orientation = cr.openInputStream(uri)!!.use {
        ExifInterface(it).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1)
    }
    // Batasi sisi panjang sekitar 4096 px agar memori HP cukup
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    cr.openInputStream(uri)!!.use { BitmapFactory.decodeStream(it, null, bounds) }
    var sample = 1
    while (maxOf(bounds.outWidth, bounds.outHeight) / sample > limit) sample *= 2
    val source = cr.openInputStream(uri)!!.use {
        BitmapFactory.decodeStream(it, null, BitmapFactory.Options().apply { inSampleSize = sample })
    }!!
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
    val sharp = Bitmap.createBitmap(source, 0, 0, source.width, source.height, m, true)
    val w = sharp.width
    val h = sharp.height

    val scale = 1024f / maxOf(w, h)
    val small = Bitmap.createScaledBitmap(sharp, (w * scale).toInt(), (h * scale).toInt(), true)
    val segmenter = Segmentation.getClient(SelfieSegmenterOptions.Builder()
        .setDetectorMode(SelfieSegmenterOptions.SINGLE_IMAGE_MODE).build())
    val result = try {
        Tasks.await(segmenter.process(InputImage.fromBitmap(small, 0)))
    } finally {
        segmenter.close()
    }
    val confidence = result.buffer.apply { rewind() }.asFloatBuffer()
    var person = 0
    val alpha = IntArray(result.width * result.height) {
        // Tepi dibuat bertahap supaya potongan rambut dan bahu tidak kasar
        val a = ((confidence.get() - .3f) / .4f).coerceIn(0f, 1f)
        if (a > .5f) person++
        (a * 255).toInt() shl 24
    }
    if (person < alpha.size / 50) return false // tidak ada orang
    val mask = Bitmap.createBitmap(alpha, result.width, result.height, Bitmap.Config.ARGB_8888)

    // Buram: perkecil bertahap lalu perbesar kembali
    var soft = sharp
    for (size in listOf(640, 240, 100)) {
        val s = size.toFloat() / maxOf(w, h)
        soft = Bitmap.createScaledBitmap(soft, (w * s).toInt(), (h * s).toInt(), true)
    }
    soft = Bitmap.createScaledBitmap(soft, soft.width * 3, soft.height * 3, true)

    val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(out)
    val full = Rect(0, 0, w, h)
    val smooth = Paint(Paint.FILTER_BITMAP_FLAG)
    canvas.drawBitmap(soft, null, full, smooth)
    val layer = canvas.saveLayer(0f, 0f, w.toFloat(), h.toFloat(), null)
    canvas.drawBitmap(sharp, 0f, 0f, null)
    canvas.drawBitmap(mask, null, full, Paint(Paint.FILTER_BITMAP_FLAG).apply {
        xfermode = PorterDuffXfermode(PorterDuff.Mode.DST_IN)
    })
    canvas.restoreToCount(layer)
    cr.openOutputStream(uri, "wt")!!.use { out.compress(Bitmap.CompressFormat.JPEG, 100, it) }
    return true
}
