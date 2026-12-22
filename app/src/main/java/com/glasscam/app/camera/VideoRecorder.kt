@file:android.annotation.SuppressLint("MissingPermission")
package com.glasscam.app

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.provider.MediaStore
import androidx.camera.video.*
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.video.AudioConfig
import androidx.core.content.ContextCompat

fun startVideo(context: Context, camera: LifecycleCameraController, event: (VideoRecordEvent) -> Unit): Recording {
    val out = MediaStoreOutputOptions.Builder(context.contentResolver, MediaStore.Video.Media.EXTERNAL_CONTENT_URI)
        .setContentValues(mediaValues("video/mp4", "Movies/GlassCam")).build()
    val mic = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
    return camera.startRecording(out, AudioConfig.create(mic), ContextCompat.getMainExecutor(context)) { event(it) }
}
