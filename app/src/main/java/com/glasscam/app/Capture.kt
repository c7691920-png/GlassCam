package com.glasscam.app

import android.content.ContentValues
import android.graphics.Bitmap
import android.graphics.Matrix
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.view.LifecycleCameraController
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.core.content.ContextCompat
import java.util.concurrent.Executors

private val worker = Executors.newSingleThreadExecutor()

/** Ambil foto, potong ke rasio 65:24, lalu simpan. */
fun takeXpan(activity: ComponentActivity, controller: LifecycleCameraController, mirror: Boolean, values: ContentValues, done: (Uri?) -> Unit) {
    controller.takePicture(worker, object : ImageCapture.OnImageCapturedCallback() {
        override fun onCaptureSuccess(image: ImageProxy) {
            val uri = runCatching {
                val source = image.toBitmap()
                val m = Matrix().apply {
                    postRotate(image.imageInfo.rotationDegrees.toFloat())
                    if (mirror) postScale(-1f, 1f)
                }
                val upright = Bitmap.createBitmap(source, 0, 0, source.width, source.height, m, true)
                val h = minOf(upright.height, upright.width * 24 / 65)
                val pano = Bitmap.createBitmap(upright, 0, (upright.height - h) / 2, upright.width, h)
                val target = activity.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)!!
                activity.contentResolver.openOutputStream(target)!!.use { pano.compress(Bitmap.CompressFormat.JPEG, 100, it) }
                target
            }.getOrNull()
            image.close()
            ContextCompat.getMainExecutor(activity).execute { done(uri) }
        }
        override fun onError(e: ImageCaptureException) {
            ContextCompat.getMainExecutor(activity).execute { done(null) }
        }
    })
}

/** Panduan bingkai XPAN di atas preview 4:3. */
@Composable
fun XpanGuide() {
    Canvas(Modifier.fillMaxSize()) {
        val w = minOf(size.width, size.height * 3 / 4)
        val h = w * 4 / 3
        val band = w * 24 / 65
        val left = (size.width - w) / 2
        val top = (size.height - h) / 2
        val dim = Color.Black.copy(alpha = .65f)
        drawRect(dim, Offset(left, top), Size(w, (h - band) / 2))
        drawRect(dim, Offset(left, top + (h + band) / 2), Size(w, (h - band) / 2))
    }
}
