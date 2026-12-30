package com.vexmotion.audio

import com.vexmotion.animation.AnimatedFloat
import kotlinx.serialization.Serializable

/**
 * Pengaturan audio sebuah layer media (video dengan trek audio, atau berkas audio). [volume] = penguat linear (1 = asli,
 * 0..[MAX_VOLUME]) dan bisa dianimasikan dengan keyframe. [fadeInUs]/[fadeOutUs] = lama naik/turun linear di awal/akhir layer.
 * [muted] membisukan layer sepenuhnya. Layer tanpa audio (bentuk, teks, gambar) mengabaikan pengaturan ini.
 */
@Serializable
data class AudioDoc(
    val volume: AnimatedFloat = AnimatedFloat(1f),
    val muted: Boolean = false,
    val fadeInUs: Long = 0,
    val fadeOutUs: Long = 0,
) {
    fun isValid(): Boolean = volume.isValid() && fadeInUs in 0..MAX_FADE_US && fadeOutUs in 0..MAX_FADE_US

    /** Penguat total pada [timeUs] untuk layer yang membentang [startUs]..[endUs]: volume (dipotong ke rentang) x fade x bisu. */
    fun gainAt(timeUs: Long, startUs: Long, endUs: Long): Float {
        if (muted) return 0f
        var g = volume.valueAt(timeUs).let { if (it.isFinite()) it.coerceIn(0f, MAX_VOLUME) else 1f }
        if (fadeInUs > 0) g *= ((timeUs - startUs).toFloat() / fadeInUs).coerceIn(0f, 1f)
        if (fadeOutUs > 0) g *= ((endUs - timeUs).toFloat() / fadeOutUs).coerceIn(0f, 1f)
        return g
    }

    /** Menggeser keyframe volume sebesar [deltaUs] (dipanggil saat layer dipindah di timeline). */
    fun shifted(deltaUs: Long): AudioDoc = if (deltaUs == 0L || !volume.isAnimated) this else copy(volume = volume.shifted(deltaUs))

    companion object {
        const val MAX_VOLUME = 2f
        const val MAX_FADE_US = 3_600_000_000L
    }
}
