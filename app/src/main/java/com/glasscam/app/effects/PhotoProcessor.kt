package com.glasscam.app

import android.content.Context
import android.graphics.*
import android.media.ExifInterface
import android.net.Uri
import android.provider.MediaStore

/** Membuat salinan berfilter/watermark. Foto asli tidak diubah. */
fun processPhoto(context: Context, source: Uri, filter: PhotoFilter, mark: Boolean): Boolean = try {
    val resolver = context.contentResolver
    val degrees = resolver.openInputStream(source)!!.use {
        when (ExifInterface(it).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1)) { 3 -> 180f; 6 -> 90f; 8 -> 270f; else -> 0f }
    }
    val raw = resolver.openInputStream(source)!!.use { BitmapFactory.decodeStream(it) }!!
    val turned = Bitmap.createBitmap(raw, 0, 0, raw.width, raw.height, Matrix().apply { postRotate(degrees) }, true)
    val out = Bitmap.createBitmap(turned.width, turned.height, Bitmap.Config.ARGB_8888)
    Canvas(out).apply {
        drawBitmap(turned, 0f, 0f, filter.paint())
        if (mark) {
            val text = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.WHITE; alpha = 210; textSize = out.width * .04f
                setShadowLayer(textSize * .2f, 0f, 0f, Color.BLACK)
            }
            drawText("GlassCam", text.textSize, out.height - text.textSize, text)
        }
    }
    val target = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, mediaValues("image/jpeg", "DCIM/GlassCam"))!!
    resolver.openOutputStream(target)!!.use { out.compress(Bitmap.CompressFormat.JPEG, 95, it) }
    true
} catch (e: Exception) { false } catch (e: OutOfMemoryError) { false }
