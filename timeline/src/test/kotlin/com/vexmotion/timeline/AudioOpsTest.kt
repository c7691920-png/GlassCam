package com.vexmotion.timeline

import com.vexmotion.animation.Interp
import com.vexmotion.audio.AudioDoc
import com.vexmotion.project.LayerDoc
import com.vexmotion.project.MediaRef
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AudioOpsTest {
    private val sec = 1_000_000L
    private val song = MediaRef("a-1", "Lagu", MediaRef.AUDIO, "lagu.mp3", durationUs = 30 * sec, width = 0, height = 0, hasAudio = true)
    private fun base(): List<LayerDoc> = TimelineOps.add(emptyList(), "l1", song, 2 * sec)
    private fun a(ls: List<LayerDoc>) = ls.first { it.id == "l1" }.audio

    @Test fun audioMediaBecomesALayerWithItsFullDuration() {
        val l = base().single()
        assertEquals(30 * sec, l.durationUs)
        assertEquals(2 * sec, l.startUs)
        assertEquals(0L, l.inUs)
        assertEquals("a-1", l.mediaId)
        assertEquals(AudioDoc(), l.audio)
        assertEquals(32 * sec, TimelineOps.totalDuration(base()))
    }

    @Test fun audioLayerCannotBeExtendedPastItsMediaButCanBeTrimmed() {
        val ext = TimelineOps.trimEnd(base(), "l1", 100 * sec, song.durationUs)
        assertEquals(30 * sec, ext.single().durationUs)
        val cut = TimelineOps.trimStart(base(), "l1", 12 * sec, song.durationUs)
        assertEquals(10 * sec, cut.single().inUs)
        assertEquals(20 * sec, cut.single().durationUs)
    }

    @Test fun staticVolumeChangesTheBaseValue() {
        val l = AudioOps.setVolume(base(), "l1", 5 * sec, 0.4f, 1000)
        assertEquals(0.4f, a(l).volume.valueAt(0), 0f)
        assertEquals(0.4f, a(l).volume.valueAt(20 * sec), 0f)
        assertTrue(a(l).isValid())
    }

    @Test fun volumeIsClampedAndNonFiniteIgnored() {
        assertEquals(AudioDoc.MAX_VOLUME, a(AudioOps.setVolume(base(), "l1", 0, 99f, 1000)).volume.valueAt(0), 0f)
        assertEquals(0f, a(AudioOps.setVolume(base(), "l1", 0, -4f, 1000)).volume.valueAt(0), 0f)
        val kept = AudioOps.setVolume(base(), "l1", 0, 0.7f, 1000)
        assertEquals(kept, AudioOps.setVolume(kept, "l1", 0, Float.NaN, 1000))
    }

    @Test fun volumeKeyframesAutoKeyAndToggle() {
        var l = AudioOps.toggleVolumeKey(base(), "l1", 4 * sec, 1000)
        assertEquals(1, a(l).volume.keys.size)
        l = AudioOps.setVolume(l, "l1", 4 * sec, 0.2f, 1000)
        l = AudioOps.setVolume(l, "l1", 8 * sec, 1.0f, 1000) // auto-key di waktu baru
        assertEquals(listOf(4 * sec, 8 * sec), a(l).volume.keys.map { it.timeUs })
        assertEquals(0.2f, a(l).volume.valueAt(4 * sec), 0f)
        l = AudioOps.toggleVolumeKey(l, "l1", 8 * sec, 1000)
        assertEquals(1, a(l).volume.keys.size)
    }

    @Test fun interpChangesAndResetRestoresUnity() {
        var l = AudioOps.toggleVolumeKey(base(), "l1", 0, 1000)
        l = AudioOps.setVolumeInterp(l, "l1", 0, 1000, Interp.HOLD)
        assertEquals(Interp.HOLD, a(l).volume.keys.single().interp)
        l = AudioOps.resetVolume(l, "l1")
        assertEquals(AudioDoc().volume, a(l).volume)
    }

    @Test fun muteToggles() {
        val m = AudioOps.setMuted(base(), "l1", true)
        assertTrue(a(m).muted)
        assertFalse(a(AudioOps.setMuted(m, "l1", false)).muted)
    }

    @Test fun fadesAreClampedToTheLayerDuration() {
        var l = AudioOps.setFadeIn(base(), "l1", 3 * sec)
        l = AudioOps.setFadeOut(l, "l1", 500 * sec)
        assertEquals(3 * sec, a(l).fadeInUs)
        assertEquals(30 * sec, a(l).fadeOutUs)
        assertEquals(0L, a(AudioOps.setFadeIn(base(), "l1", -5L)).fadeInUs)
        assertTrue(a(l).isValid())
    }

    @Test fun splitKeepsFadeInOnTheFirstHalfAndFadeOutOnTheSecond() {
        var l = AudioOps.setFadeIn(base(), "l1", 2 * sec)
        l = AudioOps.setFadeOut(l, "l1", 3 * sec)
        val s = TimelineOps.split(l, "l1", 12 * sec, "l2")!!
        assertEquals(2 * sec, s[0].audio.fadeInUs); assertEquals(0L, s[0].audio.fadeOutUs)
        assertEquals(0L, s[1].audio.fadeInUs); assertEquals(3 * sec, s[1].audio.fadeOutUs)
        assertEquals(10 * sec, s[1].inUs)
    }

    @Test fun movingTheLayerShiftsVolumeKeyframes() {
        var l = AudioOps.toggleVolumeKey(base(), "l1", 4 * sec, 1000)
        l = AudioOps.setVolume(l, "l1", 6 * sec, 0.5f, 1000)
        val moved = TimelineOps.move(l, "l1", 5 * sec)
        assertEquals(listOf(7 * sec, 9 * sec), a(moved).volume.keys.map { it.timeUs })
    }

    @Test fun duplicateCopiesAudioSettings() {
        val l = AudioOps.setMuted(AudioOps.setVolume(base(), "l1", 0, 0.3f, 1000), "l1", true)
        assertEquals(a(l), TimelineOps.duplicate(l, "l1", "l2")!![1].audio)
    }

    @Test fun opsAreIdempotentAndIgnoreUnknownIds() {
        val b = base()
        assertEquals(AudioOps.setVolume(b, "l1", 0, 0.6f, 1000), AudioOps.setVolume(b, "l1", 0, 0.6f, 1000))
        assertEquals(b, AudioOps.setVolume(b, "tidak-ada", 0, 0.6f, 1000))
        assertEquals(b, AudioOps.setMuted(b, "tidak-ada", true))
    }
}
