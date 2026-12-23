package com.glasscam.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Kartu contoh untuk memilih gaya watermark. */
@Composable
fun WatermarkPicker(selected: Int, onPick: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(12.dp), Arrangement.spacedBy(10.dp)) {
        watermarkStyles.forEachIndexed { i, name ->
            Column(Modifier.clickable { onPick(i) }, horizontalAlignment = Alignment.CenterHorizontally) {
                val shape = RoundedCornerShape(12.dp)
                Box(Modifier.size(84.dp, 96.dp).clip(shape)
                    .background(Brush.verticalGradient(listOf(Color(0xFF4A6A8A), Color(0xFF8A6450))))
                    .border(2.dp, if (i == selected) Gold else Color.Transparent, shape)) {
                    val strip = when (i) { 2 -> Color(0x66000000); 3 -> Color.White; 4 -> Color.White.copy(alpha = .35f); else -> Color.Transparent }
                    Text("GlassCam", Modifier.align(Alignment.BottomCenter).fillMaxWidth().background(strip).padding(6.dp),
                        color = when (i) { 1 -> Color(0xFFFF9F0A); 3 -> Color.Black; else -> Color.White },
                        fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                Text(name, color = if (i == selected) Gold else Color.White, fontSize = 11.sp)
            }
        }
    }
}

/** Layar pembuka, hanya tampil sekali. */
@Composable
fun IntroScreen(onStart: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Color.Black).clickable(null, null) {}.systemBarsPadding().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.Bottom)) {
        Text("◉", color = Gold, fontSize = 72.sp)
        Text("Jernih di setiap jepretan.", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Foto resolusi penuh, video hingga 4K, dan mode Pro.", color = Color.Gray)
        Text("Mulai", Modifier.fillMaxWidth().clip(RoundedCornerShape(50)).background(Gold).clickable(onClick = onStart).padding(16.dp),
            color = Color.Black, fontWeight = FontWeight.Bold, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
    }
}

/** Ikon bilah atas: 0 malam, 1 kilat, 2 live, 3 menu. */
@Composable
fun IconToggle(kind: Int, active: Boolean, enabled: Boolean, onClick: () -> Unit) {
    val tint = if (!enabled) Color.Gray else if (active) Gold else Color.White
    Canvas(Modifier.size(42.dp).clickable(enabled = enabled, onClick = onClick).padding(11.dp)) {
        val u = size.width
        val line = androidx.compose.ui.graphics.drawscope.Stroke(u * .09f)
        fun at(x: Float, y: Float) = androidx.compose.ui.geometry.Offset(u * x, u * y)
        when (kind) {
            0 -> drawPath(androidx.compose.ui.graphics.Path().apply {
                moveTo(u * .55f, u * .05f)
                cubicTo(-u * .15f, u * .25f, u * .15f, u * 1.15f, u * .95f, u * .7f)
                cubicTo(u * .5f, u * .75f, u * .3f, u * .4f, u * .55f, u * .05f)
            }, tint, style = line)
            1 -> {
                drawPath(androidx.compose.ui.graphics.Path().apply {
                    moveTo(u * .6f, 0f); lineTo(u * .2f, u * .55f); lineTo(u * .45f, u * .55f)
                    lineTo(u * .38f, u); lineTo(u * .8f, u * .42f); lineTo(u * .55f, u * .42f); close()
                }, tint, style = line)
                if (!active) drawLine(tint, at(.05f, .05f), at(.95f, .95f), u * .09f)
            }
            2 -> {
                drawCircle(tint, u * .48f, style = line)
                drawCircle(tint, u * .24f, style = line)
                drawCircle(tint, u * .08f)
            }
            else -> for (x in 0..2) for (y in 0..1) drawCircle(tint, u * .1f, at(.15f + x * .35f, .32f + y * .36f))
        }
    }
}

@Composable
fun ReadyScreen() {
    Column(Modifier.fillMaxSize().background(Color.Black).padding(32.dp), Arrangement.Center) {
        Text("✓", color = Color.White, fontSize = 56.sp)
        Text("Kameramu siap.", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
    }
}

/** Deretan contoh warna untuk memilih efek. */
@Composable
fun FilterStrip(selected: Int, onPick: (Int) -> Unit) {
    val swatch = listOf(0xFF6D8FB0, 0xFF9A9A9A, 0xFFC08A5A, 0xFF5A86C0, 0xFF3FA0D0, 0xFF9C7648, 0xFF2E3A48,
        0xFF7A5AA0, 0xFFC9B8B0, 0xFFB09466, 0xFFC0705A, 0xFFA8A5A8, 0xFF505050)
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(10.dp), Arrangement.spacedBy(10.dp)) {
        filters.forEachIndexed { i, name ->
            Column(Modifier.clickable { onPick(i) }, horizontalAlignment = Alignment.CenterHorizontally) {
                val shape = RoundedCornerShape(16.dp)
                Box(Modifier.size(58.dp).clip(shape)
                    .background(Brush.verticalGradient(listOf(Color(swatch[i]), Color(0xFF15161A))))
                    .border(2.dp, if (i == selected) Gold else Color.White.copy(alpha = .2f), shape))
                Text(name, color = if (i == selected) Gold else Color.White, fontSize = 11.sp)
            }
        }
    }
}
