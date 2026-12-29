package com.vexmotion.export

import com.vexmotion.animation.Transform
import com.vexmotion.core.FrameRate
import com.vexmotion.renderer.CompLayer
import java.io.File

/**
 * Membuat proxy sebuah video: salinan beresolusi rendah dengan keyframe rapat ([ProxyPlan]) lewat jalur ekspor yang sama
 * (dekode berurutan, gambar ulang, encode H.264), tanpa audio. Berjalan di thread pemanggil (memblokir). Hasil ditulis ke [dst]
 * hanya bila selesai; yang setengah jadi dihapus. [width] x [height] = ukuran tampil sumber (sudah memperhitungkan rotasi).
 */
object ProxyGenerator {
    fun generate(
        src: File, width: Int, height: Int, fps: FrameRate, durationUs: Long, dst: File,
        onProgress: (Float) -> Unit, isCancelled: () -> Boolean,
    ): ExportResult {
        val settings = ProxyPlan.settings(width, height, fps)
        val tmp = File(dst.path + ".tmp")
        val layer = CompLayer(
            id = "proxy", file = src, isVideo = true, startUs = 0, inUs = 0, durationUs = durationUs,
            width = width, height = height, frameRate = fps, transform = Transform(),
        )
        val req = ExportRequest(listOf(layer), emptyList(), settings.width, settings.height, durationUs, settings, tmp)
        val r = Exporter.run(req, onProgress, isCancelled)
        if (r is ExportResult.Done) {
            dst.delete()
            if (!tmp.renameTo(dst)) { tmp.delete(); return ExportResult.Failed("Gagal menyimpan proxy") }
            return ExportResult.Done(dst, r.warnings, r.elapsedMs, r.frames)
        }
        tmp.delete()
        return r
    }
}
