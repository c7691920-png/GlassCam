package com.vexmotion.effects

/**
 * Semua efek bawaan. Tahap 11: Kecerahan dan kontras, Rona dan saturasi, Negatif, Blur cepat (untuk menguji engine).
 * Tahap 12: Gaussian Blur, Glow, Drop Shadow, Chroma Key, Mosaik, Grain, Pisah RGB. Semua shader dites pada GPU software
 * (lihat tools/gltest) dan nilainya diperiksa per piksel.
 */
internal object EffectCatalog {
    private const val CATEGORY_COLOR = "Warna"
    private const val CATEGORY_BLUR = "Blur"
    private const val CATEGORY_LIGHT = "Cahaya"
    private const val CATEGORY_KEY = "Keying"
    private const val CATEGORY_STYLE = "Stilisasi"
    private const val MIN_BLUR = 0.05f // di bawah ini blur dianggap mati (efek dilewati)

    // ---- blur Gaussian bertingkat (dipakai Gaussian Blur, Glow, dan Drop Shadow) ----

    /** Tingkat penurunan resolusi untuk blur sebesar [units] satuan kanvas: makin besar blur makin rendah resolusi kerjanya. */
    internal fun blurLevel(units: Float): Int = when {
        units <= 6f -> 0
        units <= 14f -> 1
        units <= 32f -> 2
        else -> 3
    }

    private const val COPY = "void main() { gl_FragColor = texture2D(uTex, vTex); }"

    /**
     * Satu lintasan blur Gaussian satu dimensi. Sigma (piksel pada tingkat resolusi lintasan ini) = nilai parameter [param]
     * (satuan kanvas) x piksel per satuan / 2^shift. 25 sampel (tengah + 12 pasang); jarak antar sampel membesar bila sigma
     * besar sehingga jangkauan selalu >= 3 sigma, dan tingkat resolusi dipilih agar jaraknya tetap kecil.
     */
    private fun gaussBody(param: String, horizontal: Boolean): String {
        val dir = if (horizontal) "vec2(1.0, 0.0)" else "vec2(0.0, 1.0)"
        return """
void main() {
    float sigma = u_$param * uPxPerUnit / exp2(uShift);
    if (sigma < 0.3) {
        gl_FragColor = texture2D(uTex, vTex);
        return;
    }
    float spacing = max(1.0, sigma * 0.25);
    vec2 stepv = $dir * uTexel * spacing;
    float inv = -0.5 / (sigma * sigma);
    vec4 sum = texture2D(uTex, vTex);
    float wsum = 1.0;
    for (int i = 1; i <= 12; i++) {
        float d = float(i) * spacing;
        float w = exp(d * d * inv);
        sum += (texture2D(uTex, vTex + stepv * float(i)) + texture2D(uTex, vTex - stepv * float(i))) * w;
        wsum += 2.0 * w;
    }
    gl_FragColor = sum / wsum;
}
"""
    }

    /**
     * Rantai lintasan blur untuk parameter [param]: turun resolusi (1..3 lintasan salin), blur mendatar + tegak pada tingkat
     * yang dipilih, lalu naik lagi. Urutan statis; [active] menyaring sesuai tingkat. [on] = syarat tambahan efek pemilik.
     */
    private fun blurPasses(param: String, on: (Map<String, Float>) -> Boolean = { true }): List<EffectPass> {
        fun act(v: Map<String, Float>, level: (Int) -> Boolean): Boolean {
            val amount = v[param] ?: 0f
            return on(v) && amount > MIN_BLUR && level(blurLevel(amount))
        }
        val down = (1..3).map { k -> EffectPass(COPY, shift = k, active = { v -> act(v) { it >= k } }) }
        val blur = (0..3).flatMap { k ->
            listOf(true, false).map { h -> EffectPass(gaussBody(param, h), shift = k, active = { v -> act(v) { it == k } }) }
        }
        val up = (3 downTo 1).map { k -> EffectPass(COPY, shift = k - 1, active = { v -> act(v) { it >= k } }) }
        return down + blur + up
    }

    private val brightnessContrast = EffectDef(
        id = "brightness_contrast", name = "Kecerahan dan kontras", category = CATEGORY_COLOR,
        params = listOf(
            ParamDef("brightness", "Kecerahan", 0f, -1f, 1f, ParamUnit.PERCENT, displayFactor = 100f),
            ParamDef("contrast", "Kontras", 0f, -1f, 1f, ParamUnit.PERCENT, displayFactor = 100f),
        ),
        passes = listOf(
            EffectPass(
                """
void main() {
    vec4 c = unpremul(texture2D(uTex, vTex));
    vec3 rgb = c.rgb + u_brightness;
    rgb = (rgb - 0.5) * (1.0 + u_contrast) + 0.5;
    gl_FragColor = premul(vec4(clamp(rgb, 0.0, 1.0), c.a));
}
""",
            ),
        ),
    )

    private val hueSaturation = EffectDef(
        id = "hue_saturation", name = "Rona dan saturasi", category = CATEGORY_COLOR,
        params = listOf(
            ParamDef("hue", "Rona", 0f, -180f, 180f, ParamUnit.DEGREES),
            ParamDef("saturation", "Saturasi", 0f, -1f, 1f, ParamUnit.PERCENT, displayFactor = 100f),
        ),
        passes = listOf(
            EffectPass(
                """
vec3 hueRotate(vec3 c, float a) {
    float cs = cos(a);
    float sn = sin(a);
    // matriks hue-rotate (seperti CSS), ditulis per kolom karena mat3 GLSL berurutan kolom
    mat3 m = mat3(
        0.213 + cs * 0.787 - sn * 0.213, 0.213 - cs * 0.213 + sn * 0.143, 0.213 - cs * 0.213 - sn * 0.787,
        0.715 - cs * 0.715 - sn * 0.715, 0.715 + cs * 0.285 + sn * 0.140, 0.715 - cs * 0.715 + sn * 0.715,
        0.072 - cs * 0.072 + sn * 0.928, 0.072 - cs * 0.072 - sn * 0.283, 0.072 + cs * 0.928 + sn * 0.072);
    return m * c;
}
void main() {
    vec4 c = unpremul(texture2D(uTex, vTex));
    vec3 rgb = hueRotate(c.rgb, u_hue * 0.01745329);
    rgb = mix(vec3(luma(rgb)), rgb, 1.0 + u_saturation);
    gl_FragColor = premul(vec4(clamp(rgb, 0.0, 1.0), c.a));
}
""",
            ),
        ),
    )

    private val invert = EffectDef(
        id = "invert", name = "Negatif", category = CATEGORY_COLOR,
        params = listOf(ParamDef("amount", "Jumlah", 1f, 0f, 1f, ParamUnit.PERCENT, displayFactor = 100f)),
        passes = listOf(
            EffectPass(
                """
void main() {
    vec4 c = unpremul(texture2D(uTex, vTex));
    gl_FragColor = premul(vec4(mix(c.rgb, 1.0 - c.rgb, u_amount), c.a));
}
""",
            ),
        ),
    )

    /** Blur kotak dua lintasan (mendatar lalu tegak). Cepat tetapi kasar pada radius besar; Gaussian Blur menyusul di Tahap 12. */
    private val boxBlur = EffectDef(
        id = "box_blur", name = "Blur cepat", category = CATEGORY_BLUR,
        params = listOf(ParamDef("radius", "Radius", 10f, 0f, 60f, ParamUnit.PIXELS)),
        padding = { it["radius"] ?: 0f },
        passes = List(2) {
            EffectPass(
                """
void main() {
    float r = u_radius * uPxPerUnit;
    if (r < 0.5) {
        gl_FragColor = texture2D(uTex, vTex);
        return;
    }
    vec2 dir = uPass < 0.5 ? vec2(1.0, 0.0) : vec2(0.0, 1.0);
    vec4 sum = vec4(0.0);
    for (int i = -8; i <= 8; i++) {
        float o = float(i) / 8.0 * r;
        sum += texture2D(uTex, vTex + dir * o * uTexel);
    }
    gl_FragColor = sum / 17.0;
}
""",
            )
        },
    )

    private val gaussianBlur = EffectDef(
        id = "gaussian_blur", name = "Gaussian Blur", category = CATEGORY_BLUR,
        params = listOf(ParamDef("amount", "Jumlah", 10f, 0f, 100f, ParamUnit.PIXELS)),
        padding = { 3f * (it["amount"] ?: 0f) },
        passes = blurPasses("amount"),
    )

    /** Glow: ambil bagian terang (ambang), blur, lalu tambahkan ke gambar asli dengan warna dan intensitas. */
    private val glow = EffectDef(
        id = "glow", name = "Glow", category = CATEGORY_LIGHT,
        params = listOf(
            ParamDef("threshold", "Ambang", 0.5f, 0f, 1f, ParamUnit.PERCENT, displayFactor = 100f),
            ParamDef("radius", "Radius", 20f, 0f, 100f, ParamUnit.PIXELS),
            ParamDef("intensity", "Intensitas", 1f, 0f, 4f, ParamUnit.PERCENT, displayFactor = 100f),
        ),
        colors = listOf(ColorParamDef("tint", "Warna", 0xFFFFFFFF.toInt())),
        padding = { 3f * (it["radius"] ?: 0f) },
        passes = run {
            val on = { v: Map<String, Float> -> (v["radius"] ?: 0f) > MIN_BLUR && (v["intensity"] ?: 0f) > 0f }
            listOf(
                EffectPass(
                    """
void main() {
    vec4 c = unpremul(texture2D(uTex, vTex));
    float m = max(max(c.r, c.g), c.b);
    float k = clamp((m - u_threshold) / max(1.0 - u_threshold, 0.001), 0.0, 1.0);
    gl_FragColor = premul(vec4(c.rgb, c.a * k));
}
""",
                    active = on,
                ),
            ) + blurPasses("radius", on) + listOf(
                EffectPass(
                    """
void main() {
    vec4 o = texture2D(uOrig, vTex);
    vec4 g = texture2D(uTex, vTex);
    float a = clamp(o.a + g.a * u_intensity, 0.0, 1.0);
    gl_FragColor = vec4(min(o.rgb + g.rgb * u_tint.rgb * u_intensity, vec3(a)), a);
}
""",
                    usesOrig = true, active = on,
                ),
            )
        },
    )

    /** Bayangan jatuh: siluet alfa digeser (arah dalam ruang lokal layer), diblur, diwarnai, lalu diletakkan di bawah gambar asli. */
    private val dropShadow = EffectDef(
        id = "drop_shadow", name = "Bayangan", category = CATEGORY_LIGHT,
        params = listOf(
            ParamDef("offset_x", "Geser X", 10f, -100f, 100f, ParamUnit.PIXELS),
            ParamDef("offset_y", "Geser Y", 10f, -100f, 100f, ParamUnit.PIXELS),
            ParamDef("blur", "Blur", 8f, 0f, 60f, ParamUnit.PIXELS),
            ParamDef("opacity", "Opasitas", 0.6f, 0f, 1f, ParamUnit.PERCENT, displayFactor = 100f),
        ),
        colors = listOf(ColorParamDef("color", "Warna", 0xFF000000.toInt())),
        padding = { 3f * (it["blur"] ?: 0f) + maxOf(kotlin.math.abs(it["offset_x"] ?: 0f), kotlin.math.abs(it["offset_y"] ?: 0f)) },
        passes = run {
            val on = { v: Map<String, Float> -> (v["opacity"] ?: 0f) > 0f }
            listOf(
                EffectPass(
                    """
void main() {
    vec2 off = vec2(u_offset_x, u_offset_y) * uPxPerUnit * uTexel;
    float a = texture2D(uTex, vTex - off).a;
    gl_FragColor = vec4(u_color.rgb * a, a) * u_color.a;
}
""",
                    active = on,
                ),
            ) + blurPasses("blur", on) + listOf(
                EffectPass(
                    """
void main() {
    vec4 o = texture2D(uOrig, vTex);
    vec4 s = texture2D(uTex, vTex) * u_opacity;
    gl_FragColor = o + s * (1.0 - o.a);
}
""",
                    usesOrig = true, active = on,
                ),
            )
        },
    )

    /** Chroma Key: warna kunci dijadikan transparan berdasarkan jarak kroma (Cb/Cr), dengan tepi lembut dan penekanan tumpahan warna. */
    private val chromaKey = EffectDef(
        id = "chroma_key", name = "Chroma Key", category = CATEGORY_KEY,
        params = listOf(
            ParamDef("similarity", "Kemiripan", 0.35f, 0f, 1f, ParamUnit.PERCENT, displayFactor = 100f),
            ParamDef("smoothness", "Kehalusan tepi", 0.1f, 0f, 1f, ParamUnit.PERCENT, displayFactor = 100f),
            ParamDef("spill", "Tekan tumpahan", 0.3f, 0f, 1f, ParamUnit.PERCENT, displayFactor = 100f),
        ),
        colors = listOf(ColorParamDef("key", "Warna kunci", 0xFF00FF00.toInt())),
        passes = listOf(
            EffectPass(
                """
// Kroma (Cb, Cr) dibagi kecerahan (kanal terbesar): hijau gelap dan hijau terang punya jarak yang sama ke warna kunci,
// sedangkan warna kurang jenuh (abu-abu kehijauan) tetap jauh darinya.
vec2 chroma(vec3 c) {
    float y = luma(c);
    float m = max(max(c.r, max(c.g, c.b)), 0.1);
    return vec2((c.b - y) * 0.565, (c.r - y) * 0.713) / m;
}
void main() {
    vec4 c = unpremul(texture2D(uTex, vTex));
    float dist = distance(chroma(c.rgb), chroma(u_key.rgb));
    float sim = u_similarity * 0.5;
    float soft = max(u_smoothness * 0.5, 0.0001);
    float keep = clamp((dist - sim) / soft, 0.0, 1.0);
    float zone = 1.0 - smoothstep(sim, sim + soft + 0.2, dist);
    vec3 rgb = mix(c.rgb, vec3(luma(c.rgb)), zone * u_spill);
    gl_FragColor = premul(vec4(rgb, c.a * keep));
}
""",
            ),
        ),
    )

    private val pixelate = EffectDef(
        id = "pixelate", name = "Mosaik", category = CATEGORY_STYLE,
        params = listOf(ParamDef("size", "Ukuran kotak", 16f, 1f, 200f, ParamUnit.PIXELS)),
        passes = listOf(
            EffectPass(
                """
void main() {
    float cell = max(u_size * uPxPerUnit, 1.0);
    vec2 snapped = (floor(vTex * uSize / cell) + 0.5) * cell;
    gl_FragColor = texture2D(uTex, snapped / uSize);
}
""",
            ),
        ),
    )

    /** Butiran film yang berganti 24 kali per detik (bergantung waktu). */
    private val grain = EffectDef(
        id = "grain", name = "Grain", category = CATEGORY_STYLE,
        params = listOf(
            ParamDef("amount", "Jumlah", 0.2f, 0f, 1f, ParamUnit.PERCENT, displayFactor = 100f),
            ParamDef("size", "Ukuran butir", 1.5f, 1f, 20f, ParamUnit.PIXELS, decimals = 1),
        ),
        usesTime = true,
        passes = listOf(
            EffectPass(
                """
void main() {
    vec4 c = unpremul(texture2D(uTex, vTex));
    float cell = max(u_size * uPxPerUnit, 1.0);
    vec2 id = floor(vTex * uSize / cell);
    float n = hash(id + vec2(floor(uTime * 24.0) * 17.0, 3.0)) - 0.5;
    gl_FragColor = premul(vec4(clamp(c.rgb + n * u_amount, 0.0, 1.0), c.a));
}
""",
            ),
        ),
    )

    private val rgbSplit = EffectDef(
        id = "rgb_split", name = "Pisah RGB", category = CATEGORY_STYLE,
        params = listOf(
            ParamDef("amount", "Jarak", 8f, 0f, 60f, ParamUnit.PIXELS),
            ParamDef("angle", "Arah", 0f, -180f, 180f, ParamUnit.DEGREES),
        ),
        padding = { it["amount"] ?: 0f },
        passes = listOf(
            EffectPass(
                """
void main() {
    float a = u_angle * 0.01745329;
    vec2 d = vec2(cos(a), sin(a)) * u_amount * uPxPerUnit * uTexel;
    vec4 r = texture2D(uTex, vTex + d);
    vec4 g = texture2D(uTex, vTex);
    vec4 b = texture2D(uTex, vTex - d);
    gl_FragColor = vec4(r.r, g.g, b.b, max(max(r.a, g.a), b.a));
}
""",
            ),
        ),
    )

    val defs: List<EffectDef> = listOf(
        brightnessContrast, hueSaturation, invert, gaussianBlur, boxBlur,
        glow, dropShadow, chromaKey, pixelate, grain, rgbSplit,
    )
}
