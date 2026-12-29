package com.vexmotion.timeline

import com.vexmotion.animation.AnimatedFloat
import com.vexmotion.animation.Interp
import com.vexmotion.audio.AudioDoc
import com.vexmotion.project.LayerDoc

/**
 * Operasi murni atas pengaturan audio sebuah layer. Seperti [EffectOps], idempoten terhadap daftar layer dasar sehingga cocok
 * di dalam gestur seret (satu gestur = satu entri riwayat). Volume statis mengubah nilai dasar; volume beranimasi mengubah atau
 * membuat keyframe di waktu yang diberikan (auto-key), seperti properti transform. Id yang tidak ada dibiarkan.
 */
object AudioOps {
    fun edit(layers: List<LayerDoc>, id: String, f: (AudioDoc) -> AudioDoc): List<LayerDoc> =
        layers.map { l -> if (l.id == id) l.copy(audio = f(l.audio)) else l }

    private fun editVolume(layers: List<LayerDoc>, id: String, f: (AnimatedFloat) -> AnimatedFloat): List<LayerDoc> =
        edit(layers, id) { it.copy(volume = f(it.volume)) }

    /** Volume linear (1 = asli) di [timeUs], dipotong ke 0..[AudioDoc.MAX_VOLUME]. Nilai tak hingga/NaN diabaikan. */
    fun setVolume(layers: List<LayerDoc>, id: String, timeUs: Long, value: Float, tolUs: Long): List<LayerDoc> =
        editVolume(layers, id) { a -> if (value.isFinite()) a.withValueAt(timeUs, value.coerceIn(0f, AudioDoc.MAX_VOLUME), tolUs) else a }

    /** Ada keyframe volume di [timeUs]: hapus. Belum ada: tambah dengan nilai saat ini. */
    fun toggleVolumeKey(layers: List<LayerDoc>, id: String, timeUs: Long, tolUs: Long): List<LayerDoc> =
        editVolume(layers, id) { a -> if (a.indexNear(timeUs, tolUs) >= 0) a.withoutKeyAt(timeUs, tolUs) else a.withKeyAt(timeUs, tolUs) }

    fun setVolumeInterp(layers: List<LayerDoc>, id: String, timeUs: Long, tolUs: Long, interp: Interp): List<LayerDoc> =
        editVolume(layers, id) { a -> a.withInterpAt(timeUs, tolUs, interp) }

    /** Mengembalikan volume ke 100% dan menghapus keyframe-nya. */
    fun resetVolume(layers: List<LayerDoc>, id: String): List<LayerDoc> = editVolume(layers, id) { AnimatedFloat(1f) }

    fun setMuted(layers: List<LayerDoc>, id: String, on: Boolean): List<LayerDoc> = edit(layers, id) { it.copy(muted = on) }

    /** Lama fade masuk, dipotong ke 0..durasi layer. */
    fun setFadeIn(layers: List<LayerDoc>, id: String, us: Long): List<LayerDoc> =
        layers.map { l -> if (l.id == id) l.copy(audio = l.audio.copy(fadeInUs = us.coerceIn(0L, l.durationUs))) else l }

    /** Lama fade keluar, dipotong ke 0..durasi layer. */
    fun setFadeOut(layers: List<LayerDoc>, id: String, us: Long): List<LayerDoc> =
        layers.map { l -> if (l.id == id) l.copy(audio = l.audio.copy(fadeOutUs = us.coerceIn(0L, l.durationUs))) else l }
}
