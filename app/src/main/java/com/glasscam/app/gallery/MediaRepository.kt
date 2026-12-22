package com.glasscam.app

import android.content.ContentUris
import android.content.Context
import android.graphics.*
import android.media.ExifInterface
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.util.Size

data class Media(val uri: Uri, val video: Boolean, val added: Long, val name: String, val size: Long)

/** Semua foto dan video buatan GlassCam, terbaru dulu. */
fun loadMedia(context: Context): List<Media> = listOf(
    MediaStore.Images.Media.EXTERNAL_CONTENT_URI to false,
    MediaStore.Video.Media.EXTERNAL_CONTENT_URI to true
).flatMap { (base, video) ->
    val columns = arrayOf("_id", "date_added", "_display_name", "_size")
    context.contentResolver.query(base, columns, "_display_name LIKE 'GC@_%' ESCAPE '@'", null, null)?.use { c ->
        buildList {
            while (c.moveToNext()) add(Media(ContentUris.withAppendedId(base, c.getLong(0)), video,
                c.getLong(1), c.getString(2), c.getLong(3)))
        }
    } ?: emptyList()
}.sortedByDescending { it.added }

/** Foto diperkecil sampai sisi terpanjang <= max, orientasinya sudah benar. */
fun loadPhoto(context: Context, uri: Uri, max: Int): Bitmap? = try {
    val r = context.contentResolver
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    r.openInputStream(uri)!!.use { BitmapFactory.decodeStream(it, null, bounds) }
    val options = BitmapFactory.Options()
    options.inSampleSize = 1
    while (maxOf(bounds.outWidth, bounds.outHeight) / options.inSampleSize > max) options.inSampleSize *= 2
    val degrees = r.openInputStream(uri)!!.use {
        when (ExifInterface(it).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1)) { 3 -> 180f; 6 -> 90f; 8 -> 270f; else -> 0f }
    }
    val b = r.openInputStream(uri)!!.use { BitmapFactory.decodeStream(it, null, options) }!!
    Bitmap.createBitmap(b, 0, 0, b.width, b.height, Matrix().apply { postRotate(degrees) }, true)
} catch (e: Exception) { null } catch (e: OutOfMemoryError) { null }

@Suppress("DEPRECATION")
fun thumbnail(context: Context, m: Media): Bitmap? = try {
    if (Build.VERSION.SDK_INT >= 29) context.contentResolver.loadThumbnail(m.uri, Size(320, 320), null)
    else if (m.video) MediaStore.Video.Thumbnails.getThumbnail(context.contentResolver,
        ContentUris.parseId(m.uri), MediaStore.Video.Thumbnails.MINI_KIND, null)
    else loadPhoto(context, m.uri, 640)
} catch (e: Exception) { null }
