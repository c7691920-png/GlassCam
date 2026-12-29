package com.vexmotion.renderer

import com.vexmotion.animation.Transform
import com.vexmotion.core.FrameRate
import com.vexmotion.effects.EffectDoc
import com.vexmotion.text.TextDoc
import com.vexmotion.vector.MaskDoc
import com.vexmotion.vector.ShapeDoc
import java.io.File

/**
 * Satu layer dalam komposisi. Urutan daftar: indeks 0 = paling belakang.
 * [width]/[height] = ukuran tampil media (sudah memperhitungkan rotasi).
 * Layer bentuk: [shape] terisi, [file] null, dan [isVideo] false; ukuran ditentukan oleh bentuknya sendiri.
 * Layer teks: sama, dengan [text] terisi.
 * [masks] dan [effects] berlaku untuk semua jenis layer.
 * Layer audio-saja ([audioOnly]): berkas audio tanpa gambar. Ikut menentukan durasi komposisi tetapi tidak pernah dibuka sebagai
 * gambar, video, atau slot render (suaranya diputar oleh pengikut pemutaran).
 */
data class CompLayer(
    val id: String,
    val file: File?,
    val isVideo: Boolean,
    val startUs: Long,
    val inUs: Long,
    val durationUs: Long,
    val width: Int,
    val height: Int,
    val frameRate: FrameRate,
    val transform: Transform = Transform(),
    val shape: ShapeDoc? = null,
    val text: TextDoc? = null,
    val masks: List<MaskDoc> = emptyList(),
    val effects: List<EffectDoc> = emptyList(),
    val audioOnly: Boolean = false,
    /** true bila [file] adalah proxy (salinan beresolusi rendah) dari media aslinya; hanya untuk statistik. */
    val proxied: Boolean = false,
) {
    val endUs: Long get() = startUs + durationUs
    val isShape: Boolean get() = shape != null
    val isText: Boolean get() = text != null
}
