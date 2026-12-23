package com.glasscam.app

import android.graphics.Bitmap
import java.io.File

/** Terapkan LUT 3D format .cube (rentang 0..1) dengan interpolasi trilinear. */
fun applyCube(bitmap: Bitmap, file: File) {
    var n = 0
    val table = ArrayList<FloatArray>()
    file.forEachLine { raw ->
        val p = raw.trim().split(Regex("\\s+"))
        if (p[0] == "LUT_3D_SIZE") n = p[1].toInt()
        else if (p.size == 3) {
            val v = p.mapNotNull { it.toFloatOrNull() }
            if (v.size == 3) table.add(v.toFloatArray())
        }
    }
    require(n in 2..65 && table.size == n * n * n) { "LUT tidak valid" }
    val row = IntArray(bitmap.width)
    for (y in 0 until bitmap.height) {
        bitmap.getPixels(row, 0, bitmap.width, 0, y, bitmap.width, 1)
        for (x in row.indices) {
            val c = row[x]
            val r = (c shr 16 and 255) / 255f * (n - 1)
            val g = (c shr 8 and 255) / 255f * (n - 1)
            val b = (c and 255) / 255f * (n - 1)
            val r0 = r.toInt(); val g0 = g.toInt(); val b0 = b.toInt()
            var red = 0f; var green = 0f; var blue = 0f
            for (i in 0..7) {
                val dr = i and 1; val dg = i shr 1 and 1; val db = i shr 2
                val w = (if (dr == 1) r - r0 else 1 - (r - r0)) *
                        (if (dg == 1) g - g0 else 1 - (g - g0)) *
                        (if (db == 1) b - b0 else 1 - (b - b0))
                val v = table[minOf(r0 + dr, n - 1) + minOf(g0 + dg, n - 1) * n + minOf(b0 + db, n - 1) * n * n]
                red += v[0] * w; green += v[1] * w; blue += v[2] * w
            }
            fun to8(f: Float) = (f * 255).toInt().coerceIn(0, 255)
            row[x] = android.graphics.Color.rgb(to8(red), to8(green), to8(blue))
        }
        bitmap.setPixels(row, 0, bitmap.width, 0, y, bitmap.width, 1)
    }
}
