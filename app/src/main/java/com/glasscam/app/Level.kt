package com.glasscam.app

import android.content.ContentValues
import android.content.Context
import android.graphics.Matrix
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.net.Uri
import android.os.Build
import android.os.SystemClock
import android.provider.MediaStore
import androidx.media3.common.MediaItem
import androidx.media3.common.util.Size
import androidx.media3.effect.MatrixTransformation
import androidx.media3.transformer.*
import java.io.File
import kotlin.math.*

/** Membaca kemiringan HP dan mencatatnya selama merekam. */
class RollTracker(context: Context) : SensorEventListener {
    private val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val samples = ArrayList<Pair<Long, Float>>()
    private var start = 0L
    var roll = 0f
        private set
    var onRoll: (Float) -> Unit = {}

    fun resume() {
        val sensor = manager.getDefaultSensor(Sensor.TYPE_GRAVITY) ?: manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        manager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_GAME)
    }
    fun pause() = manager.unregisterListener(this)
    fun begin() { samples.clear(); start = SystemClock.elapsedRealtimeNanos() }
    fun end(): List<Pair<Long, Float>> = samples.toList().also { start = 0L }

    override fun onSensorChanged(e: SensorEvent) {
        // HP hampir mendatar: arah miring tidak bisa dibaca, pertahankan nilai terakhir
        if (hypot(e.values[0], e.values[1]) > 4f) {
            val now = Math.toDegrees(atan2(e.values[0], e.values[1]).toDouble()).toFloat().coerceIn(-25f, 25f)
            roll += (now - roll) * .2f
            onRoll(roll)
        }
        if (start != 0L) samples.add((SystemClock.elapsedRealtimeNanos() - start) / 1000 to roll)
    }
    override fun onAccuracyChanged(s: Sensor?, a: Int) {}
}

/** Pembesaran minimum agar sudut hitam tidak terlihat saat gambar diputar. */
fun coverScale(degrees: Float, aspect: Float): Float {
    val a = Math.toRadians(abs(degrees).toDouble())
    return (cos(a) + aspect * sin(a)).toFloat()
}

/** Buat salinan video yang sudah diluruskan. Harus dipanggil dari thread utama. */
fun levelVideo(context: Context, source: Uri, samples: List<Pair<Long, Float>>, done: (Uri?) -> Unit) {
    if (samples.isEmpty()) return done(null)
    val temp = File(context.cacheDir, "level_${System.currentTimeMillis()}.mp4")
    val largest = samples.maxOf { abs(it.second) }
    val effect = object : MatrixTransformation {
        private var aspect = 1f
        private var zoom = 1f
        private val times = LongArray(samples.size) { samples[it].first }
        override fun configure(inputWidth: Int, inputHeight: Int): Size {
            aspect = inputWidth.toFloat() / inputHeight
            zoom = coverScale(largest, maxOf(aspect, 1f / aspect))
            return Size(inputWidth, inputHeight)
        }
        override fun getMatrix(presentationTimeUs: Long): Matrix {
            var i = times.binarySearch(presentationTimeUs)
            if (i < 0) i = (-i - 1).coerceAtMost(times.size - 1)
            return Matrix().apply {
                postScale(aspect, 1f)
                postRotate(samples[i].second)
                postScale(zoom / aspect, zoom)
            }
        }
    }
    val transformer = Transformer.Builder(context).addListener(object : Transformer.Listener {
        override fun onCompleted(composition: Composition, exportResult: ExportResult) {
            val uri = runCatching {
                val values = ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME, "GlassCam_SEIMBANG_${System.currentTimeMillis()}")
                    put(MediaStore.MediaColumns.MIME_TYPE, "video/mp4")
                    if (Build.VERSION.SDK_INT >= 29) put(MediaStore.MediaColumns.RELATIVE_PATH, "Movies/GlassCam")
                }
                val target = context.contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, values)!!
                context.contentResolver.openOutputStream(target)!!.use { out -> temp.inputStream().use { it.copyTo(out) } }
                target
            }.getOrNull()
            temp.delete()
            done(uri)
        }
        override fun onError(composition: Composition, exportResult: ExportResult, exportException: ExportException) {
            temp.delete()
            done(null)
        }
    }).build()
    val item = EditedMediaItem.Builder(MediaItem.fromUri(source))
        .setEffects(Effects(emptyList(), listOf(effect))).build()
    transformer.start(item, temp.absolutePath)
}
