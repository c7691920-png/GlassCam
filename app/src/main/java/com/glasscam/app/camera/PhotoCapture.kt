package com.glasscam.app

import android.content.Context
import android.provider.MediaStore
import androidx.camera.core.*
import androidx.camera.view.LifecycleCameraController
import androidx.core.content.ContextCompat

fun takePhoto(context: Context, camera: LifecycleCameraController, done: (String, android.net.Uri?) -> Unit) {
    val out = ImageCapture.OutputFileOptions.Builder(context.contentResolver,
        MediaStore.Images.Media.EXTERNAL_CONTENT_URI, mediaValues("image/jpeg", "DCIM/GlassCam")).build()
    camera.takePicture(out, ContextCompat.getMainExecutor(context), object : ImageCapture.OnImageSavedCallback {
        override fun onImageSaved(r: ImageCapture.OutputFileResults) = done("Foto tersimpan", r.savedUri)
        override fun onError(e: ImageCaptureException) = done("Gagal memotret", null)
    })
}
