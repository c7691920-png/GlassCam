package com.glasscam.app

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.camera.core.ImageAnalysis
import androidx.camera.view.LifecycleCameraController
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.google.zxing.BinaryBitmap
import com.google.zxing.PlanarYUVLuminanceSource
import com.google.zxing.common.HybridBinarizer
import com.google.zxing.qrcode.QRCodeReader
import java.util.concurrent.Executors

private val analysisThread = Executors.newSingleThreadExecutor()

/** Satu analyzer untuk histogram kecerahan dan pembaca QR. */
@Composable
fun ScanOverlay(activity: ComponentActivity, controller: LifecycleCameraController, histogram: Boolean, qr: Boolean, modifier: Modifier) {
    var bins by remember { mutableStateOf(FloatArray(32)) }
    var result by remember { mutableStateOf<String?>(null) }
    DisposableEffect(histogram, qr) {
        val main = ContextCompat.getMainExecutor(activity)
        controller.setImageAnalysisAnalyzer(analysisThread, ImageAnalysis.Analyzer { image ->
            image.use {
                val plane = it.planes[0]
                val data = ByteArray(plane.rowStride * it.height)
                plane.buffer.get(data, 0, minOf(plane.buffer.remaining(), data.size))
                if (histogram) {
                    val counts = IntArray(32)
                    for (y in 0 until it.height step 8) for (x in 0 until it.width step 8)
                        counts[(data[y * plane.rowStride + x].toInt() and 255) / 8]++
                    val top = maxOf(1, counts.maxOrNull() ?: 1).toFloat()
                    val next = FloatArray(32) { i -> counts[i] / top }
                    main.execute { bins = next }
                }
                if (qr) runCatching {
                    val source = PlanarYUVLuminanceSource(data, plane.rowStride, it.height, 0, 0, it.width, it.height, false)
                    val text = QRCodeReader().decode(BinaryBitmap(HybridBinarizer(source))).text
                    main.execute { result = text }
                }
            }
        })
        onDispose { controller.clearImageAnalysisAnalyzer(); result = null }
    }
    Column(modifier.padding(12.dp)) {
        if (histogram) Canvas(Modifier.size(128.dp, 56.dp)) {
            val w = size.width / 32
            drawRect(Color.Black.copy(alpha = .5f))
            bins.forEachIndexed { i, v -> drawRect(Color.White, Offset(i * w, size.height * (1 - v)), Size(w, size.height * v)) }
        }
        val text = result
        if (qr && text != null) Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Pill("QR: ${text.take(40)}", true) {
                val clip = activity.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                clip.setPrimaryClip(ClipData.newPlainText("QR", text))
                Toast.makeText(activity, "Disalin", Toast.LENGTH_SHORT).show()
            }
            if (text.startsWith("http://") || text.startsWith("https://")) Pill("Buka tautan") {
                runCatching { activity.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(text))) }
            }
            Pill("Tutup") { result = null }
        }
    }
}
