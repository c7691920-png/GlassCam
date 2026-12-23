package com.glasscam.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import android.view.KeyEvent

/** Diisi layar kamera; mengembalikan true kalau tombol volume dipakai untuk memotret. */
var hardwareShutter: (() -> Boolean)? = null

class MainActivity : ComponentActivity() {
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

    private var volumeHeld = false
    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (keyCode == KeyEvent.KEYCODE_VOLUME_UP || keyCode == KeyEvent.KEYCODE_VOLUME_DOWN) {
            if (event.repeatCount == 0) volumeHeld = hardwareShutter?.invoke() == true
            if (volumeHeld) return true
        }
        return super.onKeyDown(keyCode, event)
    }

    override fun onKeyUp(keyCode: Int, event: KeyEvent): Boolean {
        if (volumeHeld && (keyCode == KeyEvent.KEYCODE_VOLUME_UP || keyCode == KeyEvent.KEYCODE_VOLUME_DOWN)) {
            volumeHeld = false
            return true
        }
        return super.onKeyUp(keyCode, event)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        check()
        glassIndex = getSharedPreferences("glasscam", 0).getInt("glass", 0).coerceIn(0, glassStyles.lastIndex)
        MarkOptions.load(this)
        animationsOn = getSharedPreferences("glasscam", 0).getBoolean("anim", true)
        val cold = savedInstanceState == null
        splashDone = !cold || !animationsOn
        setContent {
            androidx.compose.runtime.CompositionLocalProvider(androidx.compose.foundation.LocalIndication provides PressScale) {
                Box(Modifier.fillMaxSize()) {
                    if (allowed) CameraScreen(this@MainActivity) else PermissionList(this@MainActivity, version) { ask.launch(arrayOf(it)) }
                    if (!splashDone) SplashScreen { splashDone = true }
                }
            }
        }
    }
}
