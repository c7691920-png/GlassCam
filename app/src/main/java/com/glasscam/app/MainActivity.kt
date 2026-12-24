package com.glasscam.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*

/** Diisi layar kamera; null berarti tombol volume bekerja seperti biasa. */
var volumeShutter: (() -> Unit)? = null

class MainActivity : ComponentActivity() {
    override fun onKeyDown(keyCode: Int, event: android.view.KeyEvent): Boolean {
        val action = volumeShutter
        if (action != null && (keyCode == android.view.KeyEvent.KEYCODE_VOLUME_UP || keyCode == android.view.KeyEvent.KEYCODE_VOLUME_DOWN)) {
            if (event.repeatCount == 0) action()
            return true
        }
        return super.onKeyDown(keyCode, event)
    }

    private var allowed by mutableStateOf(false)
    private var version by mutableIntStateOf(0)
    private val ask = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { check() }
    private val needed = buildList {
        add(Manifest.permission.CAMERA)
        add(Manifest.permission.RECORD_AUDIO)
        if (Build.VERSION.SDK_INT < 29) add(Manifest.permission.WRITE_EXTERNAL_STORAGE)
    }.toTypedArray()

    private fun check() {
        allowed = needed.all { checkSelfPermission(it) == PackageManager.PERMISSION_GRANTED }
        version++
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        check()
        glassIndex = getSharedPreferences("glasscam", 0).getInt("glass", 0).coerceIn(0, glassStyles.lastIndex)
        MarkOptions.load(this)
        accentIndex = getSharedPreferences("glasscam", 0).getInt("accent", 0).coerceIn(0, accents.lastIndex)
        setContent {
            androidx.compose.runtime.CompositionLocalProvider(androidx.compose.foundation.LocalIndication provides PressScale) {
                if (allowed) CameraScreen(this) else PermissionList(this, version) { ask.launch(arrayOf(it)) }
            }
        }
    }
}
