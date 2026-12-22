package com.glasscam.app

import android.content.ContentValues
import android.os.Build
import android.provider.MediaStore

/** Metadata file untuk Galeri. RELATIVE_PATH baru ada di Android 10. */
fun mediaValues(mime: String, folder: String) = ContentValues().apply {
    put(MediaStore.MediaColumns.DISPLAY_NAME, "GC_${System.currentTimeMillis()}")
    put(MediaStore.MediaColumns.MIME_TYPE, mime)
    if (Build.VERSION.SDK_INT >= 29) put(MediaStore.MediaColumns.RELATIVE_PATH, folder)
}
