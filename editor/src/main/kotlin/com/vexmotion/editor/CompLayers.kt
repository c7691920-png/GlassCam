package com.vexmotion.editor

import com.vexmotion.core.FrameRate
import com.vexmotion.project.LayerDoc
import com.vexmotion.project.MediaRef
import com.vexmotion.renderer.CompLayer
import java.io.File

/**
 * Mengubah layer proyek menjadi layer komposisi untuk penggambar. Dipakai bersama oleh preview dan ekspor supaya keduanya
 * menggambar persis sama. Layer yang sumbernya hilang dilewati. [fps] = laju bingkai proyek (untuk layer tanpa media).
 * [mediaFile] = berkas asli; [previewFile] = berkas yang dipakai untuk video (proxy bila ada). Ekspor memakai berkas asli untuk keduanya.
 */
internal fun toCompLayers(
    layers: List<LayerDoc>, media: List<MediaRef>, fps: FrameRate,
    mediaFile: (MediaRef) -> File, previewFile: (MediaRef) -> File = mediaFile,
): List<CompLayer> {
    val byId = media.associateBy { it.id }
    return layers.mapNotNull { l ->
        val sh = l.shape
        val tx = l.text
        if (tx != null) {
            // layer teks: tanpa file; ukuran ditentukan hasil tata letak teksnya
            CompLayer(l.id, null, false, l.startUs, 0, l.durationUs, 1, 1, fps, l.transform, text = tx, masks = l.masks, effects = l.effects)
        } else if (sh != null) {
            // layer bentuk: tanpa file; ukuran ditentukan bentuknya sendiri
            CompLayer(l.id, null, false, l.startUs, 0, l.durationUs, 1, 1, fps, l.transform, sh, masks = l.masks, effects = l.effects)
        } else {
            byId[l.mediaId]?.let { m ->
                if (m.kind == MediaRef.AUDIO) {
                    // berkas audio murni: tanpa gambar, hanya ikut menentukan durasi
                    return@let CompLayer(l.id, null, false, l.startUs, l.inUs, l.durationUs, 1, 1, fps, l.transform, audioOnly = true)
                }
                val f = if (m.kind == MediaRef.VIDEO) previewFile(m) else mediaFile(m)
                CompLayer(l.id, f, m.kind == MediaRef.VIDEO, l.startUs, l.inUs, l.durationUs,
                    m.width, m.height, FrameRate(m.fpsNum, m.fpsDen), l.transform, masks = l.masks, effects = l.effects,
                    proxied = m.kind == MediaRef.VIDEO && f != mediaFile(m))
            }
        }
    }
}
