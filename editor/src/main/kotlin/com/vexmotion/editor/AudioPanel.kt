package com.vexmotion.editor

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vexmotion.animation.Interp
import com.vexmotion.audio.AudioDoc
import com.vexmotion.audio.AudioStatus
import com.vexmotion.project.LayerDoc
import com.vexmotion.project.MediaRef
import com.vexmotion.timeline.AudioOps
import java.util.Locale
import kotlin.math.roundToInt

private val INTERP_CYCLE = listOf(Interp.HOLD, Interp.LINEAR, Interp.EASE_IN, Interp.EASE_OUT, Interp.EASE_IN_OUT)
private const val MAX_FADE_SLIDER_US = 10_000_000L

/**
 * Panel audio untuk layer yang media sumbernya punya suara (video atau berkas audio): volume (bisa dianimasikan dengan
 * keyframe di playhead, 0 sampai 200%), bisukan, serta fade masuk dan keluar. Slider memakai pola gestur: satu geseran =
 * satu langkah urungkan. Suara didekode ke cache saat media diimpor; [status] menunjukkan kemajuannya.
 */
@Composable
fun AudioPanel(
    layer: LayerDoc?,
    media: MediaRef?,
    status: AudioStatus?,
    timeUs: Long,
    tolUs: Long,
    onEditStart: () -> Unit,
    onEdit: ((List<LayerDoc>) -> List<LayerDoc>) -> Unit,
    onEditEnd: () -> Unit,
    onApply: ((List<LayerDoc>) -> List<LayerDoc>) -> Unit,
    onJump: (Long) -> Unit,
) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)) {
        Text("Audio", style = MaterialTheme.typography.titleSmall)
        val hasSound = media != null && (media.kind == MediaRef.VIDEO || media.kind == MediaRef.AUDIO)
        if (layer == null || !hasSound) {
            Text("Pilih layer video atau audio untuk mengatur suaranya.", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
            return
        }
        when (status) {
            AudioStatus.PENDING, null -> {
                Text("Memproses audio...", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
                LinearProgressIndicator(Modifier.fillMaxWidth().padding(top = 4.dp))
                return
            }
            AudioStatus.NONE -> {
                Text("Video ini tidak punya trek audio.", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
                return
            }
            AudioStatus.FAILED -> {
                Text("Audio media ini tidak bisa dibaca, jadi tidak diputar.", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                return
            }
            AudioStatus.READY -> Unit
        }
        val lid = layer.id
        val audio = layer.audio
        val volume = audio.volume
        val value = volume.valueAt(timeUs).coerceIn(0f, AudioDoc.MAX_VOLUME)
        val key = volume.keyNear(timeUs, tolUs)
        var editing by remember { mutableStateOf(false) }

        Row(Modifier.fillMaxWidth().padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Volume", Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
            if (key != null) {
                TextButton(onClick = {
                    val next = INTERP_CYCLE[(INTERP_CYCLE.indexOf(key.interp) + 1) % INTERP_CYCLE.size]
                    onApply { ls -> AudioOps.setVolumeInterp(ls, lid, timeUs, tolUs, next) }
                }) { Text(interpLabel(key.interp), fontSize = 12.sp) }
            }
            val prev = volume.prevKeyTime(timeUs, tolUs)
            val next = volume.nextKeyTime(timeUs, tolUs)
            Tap("‹", prev != null, "Keyframe sebelumnya") { prev?.let(onJump) }
            Diamond(hasKey = key != null, animated = volume.isAnimated) { onApply { ls -> AudioOps.toggleVolumeKey(ls, lid, timeUs, tolUs) } }
            Tap("›", next != null, "Keyframe berikutnya") { next?.let(onJump) }
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Slider(
                value = value,
                onValueChange = { v ->
                    if (!editing) { onEditStart(); editing = true }
                    onEdit { ls -> AudioOps.setVolume(ls, lid, timeUs, v, tolUs) }
                },
                onValueChangeFinished = { if (editing) { onEditEnd(); editing = false } },
                valueRange = 0f..AudioDoc.MAX_VOLUME,
                modifier = Modifier.weight(1f),
                colors = SliderDefaults.colors(thumbColor = MaterialTheme.colorScheme.primary, activeTrackColor = MaterialTheme.colorScheme.primary),
            )
            Text(
                "${(value * 100f).roundToInt()}%",
                Modifier.clickable { onApply { ls -> AudioOps.resetVolume(ls, lid) } }.padding(8.dp),
                color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodyMedium,
            )
        }

        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Bisukan", Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
            Switch(checked = audio.muted, onCheckedChange = { on -> onApply { ls -> AudioOps.setMuted(ls, lid, on) } })
        }

        val maxFadeUs = minOf(layer.durationUs, MAX_FADE_SLIDER_US)
        if (maxFadeUs > 0) {
            val maxFadeSec = maxFadeUs / 1_000_000f
            GestureSlider("Fade masuk", String.format(Locale.US, "%.1f dtk", audio.fadeInUs / 1_000_000f), audio.fadeInUs / 1_000_000f, 0f..maxFadeSec, onEditStart, onEditEnd) { v ->
                onEdit { ls -> AudioOps.setFadeIn(ls, lid, (v * 1_000_000f).toLong()) }
            }
            GestureSlider("Fade keluar", String.format(Locale.US, "%.1f dtk", audio.fadeOutUs / 1_000_000f), audio.fadeOutUs / 1_000_000f, 0f..maxFadeSec, onEditStart, onEditEnd) { v ->
                onEdit { ls -> AudioOps.setFadeOut(ls, lid, (v * 1_000_000f).toLong()) }
            }
        }
    }
}
