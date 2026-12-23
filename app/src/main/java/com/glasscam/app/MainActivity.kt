package com.glasscam.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {
    private var allowed by mutableStateOf(false)
    private val ask = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { check() }
    private val needed = buildList {
        add(Manifest.permission.CAMERA)
        add(Manifest.permission.RECORD_AUDIO)
        if (Build.VERSION.SDK_INT < 29) add(Manifest.permission.WRITE_EXTERNAL_STORAGE)
    }.toTypedArray()

    private fun check() {
        allowed = needed.all { checkSelfPermission(it) == PackageManager.PERMISSION_GRANTED }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        check()
        if (!allowed) ask.launch(needed)
        glassIndex = getSharedPreferences("glasscam", 0).getInt("glass", 0).coerceIn(0, glassStyles.lastIndex)
        MarkOptions.load(this)
        setContent {
            androidx.compose.runtime.CompositionLocalProvider(androidx.compose.foundation.LocalIndication provides PressScale) {
                if (allowed) CameraScreen(this) else PermissionScreen { ask.launch(needed) }
            }
        }
    }
}
