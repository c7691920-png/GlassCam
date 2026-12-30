package com.vexmotion.audio

import com.vexmotion.animation.AnimatedFloat
import com.vexmotion.animation.Interp
import com.vexmotion.animation.Keyframe
import java.io.File
import java.nio.file.Files
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

private fun sine(frames: Int, rate: Int, hz: Double, amp: Double, channels: Int = 2): ShortArray {
    val s = ShortArray(frames * channels)
    for (i in 0 until frames) { val v = (amp * sin(2 * PI * hz * i / rate)).toInt().toShort(); for (c in 0 until channels) s[i * channels + c] = v }
    return s
}

private fun tmpDir(): File = Files.createTempDirectory("vexaudio").toFile()

class PcmConverterTest {
    @Test fun nativeRateStereoIsCopiedExactly() {
        val src = ShortArray(20) { (it * 100 - 900).toShort() }
        val out = PcmConverter(48_000, 2).feed(src, 10)
        assertEquals(src.toList(), out.toList())
    }

    @Test fun monoIsDuplicatedToBothChannels() {
        val out = PcmConverter(48_000, 1).feed(shortArrayOf(1, 2, 3), 3)
        assertEquals(listOf<Short>(1, 1, 2, 2, 3, 3), out.toList())
    }

    @Test fun moreThanTwoChannelsKeepFrontLeftAndRight() {
        // 6 kanal: L R C LFE Ls Rs
        val out = PcmConverter(48_000, 6).feed(shortArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12), 2)
        assertEquals(listOf<Short>(1, 2, 7, 8), out.toList())
    }

    @Test fun downsamplingByTwoPicksEverySecondFrame() {
        val src = ShortArray(200) { (it / 2 * 3).toShort() } // stereo: frame i = 3i di kedua kanal
        val out = PcmConverter(96_000, 2).feed(src, 100)
        assertTrue(out.size / 2 in 49..50)
        for (k in 0 until out.size / 2) assertEquals("frame $k", 6 * k, out[2 * k].toInt())
    }

    @Test fun resampledLengthFollowsTheRateRatio() {
        val n = 44_100
        val out = PcmConverter(44_100, 2).feed(sine(n, 44_100, 440.0, 10000.0), n)
        assertTrue("panjang ${out.size / 2}", abs(out.size / 2 - 48_000) <= 2)
    }

    @Test fun resampledSinePreservesFrequencyAndAmplitude() {
        val n = 44_100
        val out = PcmConverter(44_100, 2).feed(sine(n, 44_100, 1000.0, 20000.0), n)
        var worst = 0.0
        for (k in 0 until out.size / 2) {
            val expect = 20000.0 * sin(2 * PI * 1000.0 * k / 48_000)
            worst = maxOf(worst, abs(out[2 * k] - expect))
        }
        assertTrue("galat terbesar $worst", worst < 200) // interpolasi linear: < 1% dari amplitudo
    }

    @Test fun constantSignalStaysConstant() {
        val out = PcmConverter(22_050, 1).feed(ShortArray(500) { 1234 }, 500)
        assertTrue(out.all { it.toInt() == 1234 })
    }

    @Test fun resultDoesNotDependOnHowTheInputIsChunked() {
        val n = 30_000
        val src = sine(n, 44_100, 523.0, 15000.0)
        val whole = PcmConverter(44_100, 2).feed(src, n)
        for (chunk in listOf(1, 7, 1000, 4410, 29_999)) {
            val conv = PcmConverter(44_100, 2)
            val parts = ArrayList<Short>()
            var i = 0
            while (i < n) { val m = minOf(chunk, n - i); parts += conv.feed(src.copyOfRange(i * 2, (i + m) * 2), m).toList(); i += m }
            assertTrue("chunk $chunk: panjang ${parts.size} vs ${whole.size}", abs(parts.size - whole.size) <= 2)
            val common = minOf(parts.size, whole.size)
            var worst = 0
            for (k in 0 until common) worst = maxOf(worst, abs(parts[k] - whole[k]))
            assertTrue("chunk $chunk: selisih $worst", worst <= 1)
        }
    }

    @Test fun emptyInputGivesEmptyOutput() {
        assertEquals(0, PcmConverter(44_100, 2).feed(ShortArray(0), 0).size)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsInvalidFormat() { PcmConverter(0, 2) }
}

class PcmReaderTest {
    @Test fun shortArrayReaderRespectsBounds() {
        val r = ShortArrayPcmReader(shortArrayOf(1, 2, 3, 4, 5, 6)) // 3 frame
        assertEquals(3L, r.frames)
        val out = ShortArray(6)
        assertEquals(2, r.read(1, out, 0, 10))
        assertEquals(listOf<Short>(3, 4, 5, 6), out.take(4))
        assertEquals(0, r.read(3, out, 0, 1))
        assertEquals(0, r.read(-1, out, 0, 1))
    }

    @Test fun fileReaderReadsLittleEndianAtAnyOffset() {
        val dir = tmpDir(); val f = File(dir, "a.pcm")
        val bytes = ByteArray(40)
        for (i in 0 until 20) { val v = (i * 1000 - 5000); bytes[2 * i] = (v and 0xFF).toByte(); bytes[2 * i + 1] = ((v shr 8) and 0xFF).toByte() }
        f.writeBytes(bytes)
        FilePcmReader(f).use { r ->
            assertEquals(10L, r.frames)
            val out = ShortArray(8)
            assertEquals(3, r.read(7, out, 2, 8)) // hanya 3 frame tersisa
            assertEquals(listOf((14 * 1000 - 5000), (15 * 1000 - 5000), (16 * 1000 - 5000), (17 * 1000 - 5000), (18 * 1000 - 5000), (19 * 1000 - 5000)), out.drop(2).map { it.toInt() })
            assertEquals(0, r.read(10, out, 0, 1))
        }
    }

    @Test fun fileReaderHandlesLargeRequests() {
        val dir = tmpDir(); val f = File(dir, "b.pcm")
        f.writeBytes(ByteArray(Pcm.BYTES_PER_FRAME * 10_000) { (it % 100).toByte() })
        FilePcmReader(f).use { assertEquals(10_000, it.read(0, ShortArray(20_000), 0, 10_000)) }
    }
}

private class Const(val v: Short, override val frames: Long) : PcmReader {
    override fun read(frame: Long, out: ShortArray, outOffset: Int, count: Int): Int {
        if (frame < 0 || frame >= frames) return 0
        val n = minOf(count.toLong(), frames - frame).toInt()
        for (i in 0 until n * 2) out[outOffset + i] = v
        return n
    }
}

/** Sumber yang nilainya = nomor frame (untuk memeriksa penempatan dan pemotongan). */
private class Ramp(override val frames: Long) : PcmReader {
    override fun read(frame: Long, out: ShortArray, outOffset: Int, count: Int): Int {
        if (frame < 0 || frame >= frames) return 0
        val n = minOf(count.toLong(), frames - frame).toInt()
        for (i in 0 until n) { out[outOffset + 2 * i] = (frame + i).toShort(); out[outOffset + 2 * i + 1] = (-(frame + i)).toShort() }
        return n
    }
}

class AudioMixerTest {
    private val sec = 1_000_000L
    private fun mixOf(tracks: List<MixTrack>, start: Long, n: Int): ShortArray { val o = ShortArray(n * 2); AudioMixer().mix(tracks, start, n, o); return o }
    private fun track(r: PcmReader, startUs: Long = 0, inUs: Long = 0, durUs: Long = sec, audio: AudioDoc = AudioDoc()) = MixTrack(r, startUs, inUs, durUs, audio)

    @Test fun noTracksGiveSilence() {
        assertTrue(mixOf(emptyList(), 0, 100).all { it.toInt() == 0 })
    }

    @Test fun singleTrackAtUnityGainPassesThrough() {
        val out = mixOf(listOf(track(Const(1000, 48_000))), 0, 200)
        assertTrue(out.all { it.toInt() == 1000 })
    }

    @Test fun trackIsPlacedAtItsStartTime() {
        val t = track(Const(500, 48_000), startUs = 20_000) // frame 960
        val out = mixOf(listOf(t), 900, 200)
        for (i in 0 until 200) assertEquals("frame ${900 + i}", if (900 + i >= 960) 500 else 0, out[2 * i].toInt())
    }

    @Test fun inPointSelectsTheSourceFrame() {
        val t = track(Ramp(100_000), startUs = sec, inUs = 500_000L, durUs = 100_000L) // mulai frame 48000, sumber dari frame 24000
        val out = mixOf(listOf(t), 48_000, 10)
        for (i in 0 until 10) { assertEquals(24_000 + i, out[2 * i].toInt()); assertEquals(-(24_000 + i), out[2 * i + 1].toInt()) }
    }

    @Test fun trackEndsAtItsDuration() {
        val t = track(Const(700, 480_000), durUs = 10_000) // 480 frame
        val out = mixOf(listOf(t), 400, 200)
        for (i in 0 until 200) assertEquals(if (400 + i < 480) 700 else 0, out[2 * i].toInt())
    }

    @Test fun sourceShorterThanItsSlotIsFollowedBySilence() {
        val t = track(Const(900, 100), durUs = sec)
        val out = mixOf(listOf(t), 0, 300)
        for (i in 0 until 300) assertEquals(if (i < 100) 900 else 0, out[2 * i].toInt())
    }

    @Test fun tracksAreSummed() {
        val out = mixOf(listOf(track(Const(1000, 48_000)), track(Const(2500, 48_000))), 0, 50)
        assertTrue(out.all { it.toInt() == 3500 })
    }

    @Test fun sumIsClippedToSixteenBits() {
        val out = mixOf(listOf(track(Const(30_000, 48_000)), track(Const(30_000, 48_000))), 0, 50)
        assertTrue(out.all { it.toInt() == 32767 })
        val neg = mixOf(listOf(track(Const(-30_000, 48_000)), track(Const(-30_000, 48_000))), 0, 50)
        assertTrue(neg.all { it.toInt() == -32768 })
    }

    @Test fun mutedTrackIsSilent() {
        assertTrue(mixOf(listOf(track(Const(1000, 48_000), audio = AudioDoc(muted = true))), 0, 100).all { it.toInt() == 0 })
    }

    @Test fun staticVolumeScalesTheSignal() {
        val out = mixOf(listOf(track(Const(1000, 48_000), audio = AudioDoc(AnimatedFloat(0.5f)))), 0, 100)
        assertTrue(out.all { it.toInt() == 500 })
        val loud = mixOf(listOf(track(Const(1000, 48_000), audio = AudioDoc(AnimatedFloat(1.5f)))), 0, 100)
        assertTrue(loud.all { it.toInt() == 1500 })
    }

    @Test fun volumeAboveTheLimitIsClamped() {
        val out = mixOf(listOf(track(Const(1000, 48_000), audio = AudioDoc(AnimatedFloat(9f)))), 0, 10)
        assertTrue(out.all { it.toInt() == 2000 }) // maks 200%
    }

    @Test fun fadeInRampsUpFromSilence() {
        val t = track(Const(10_000, 48_000), durUs = sec, audio = AudioDoc(fadeInUs = 500_000L)) // 24000 frame
        val out = mixOf(listOf(t), 0, 30_000)
        assertEquals(0, out[0].toInt())
        assertTrue(out.indices.step(2).zipWithNext().all { (a, b) -> out[b] >= out[a] }) // tidak turun selama fade
        assertTrue(abs(out[2 * 12_000] - 5_000) <= 120)   // tengah fade = setengah
        assertEquals(10_000, out[2 * 25_000].toInt())     // setelah fade: penuh
    }

    @Test fun fadeOutRampsDownToSilenceAtTheEnd() {
        val t = track(Const(10_000, 480_000), durUs = 200_000L, audio = AudioDoc(fadeOutUs = 100_000L)) // 9600 frame, fade 4800
        val out = mixOf(listOf(t), 0, 9_600)
        assertEquals(10_000, out[2 * 4_000].toInt())
        assertTrue(abs(out[2 * 7_200] - 5_000) <= 120)
        assertTrue(abs(out[2 * 9_599].toInt()) <= 20)
    }

    @Test fun animatedVolumeFollowsItsKeyframes() {
        val vol = AnimatedFloat(1f, listOf(Keyframe(0, 0f, Interp.LINEAR), Keyframe(sec, 1f, Interp.LINEAR)))
        val out = mixOf(listOf(track(Const(10_000, 96_000), durUs = 2 * sec, audio = AudioDoc(vol))), 0, 96_000)
        assertTrue(abs(out[2 * 12_000] - 2_500) <= 60)  // 0,25 dtk: volume 25%
        assertTrue(abs(out[2 * 24_000] - 5_000) <= 60)  // 0,5 dtk: volume 50%
        assertTrue(abs(out[2 * 48_000 - 2] - 10_000) <= 60)
        assertEquals(10_000, out[2 * 80_000].toInt())
    }

    @Test fun resultDoesNotDependOnHowTheRangeIsSplit() {
        val vol = AnimatedFloat(1f, listOf(Keyframe(0, 0.2f, Interp.LINEAR), Keyframe(sec, 1.2f, Interp.LINEAR)))
        val tracks = listOf(
            track(Ramp(60_000), startUs = 10_000, inUs = 5_000, durUs = 900_000L, audio = AudioDoc(vol, fadeInUs = 100_000L, fadeOutUs = 150_000L)),
            track(Const(1234, 48_000), startUs = 300_000L, durUs = 500_000L),
        )
        val whole = mixOf(tracks, 0, 48_000)
        for (chunk in listOf(1, 63, 64, 65, 1024, 4801)) {
            val parts = ShortArray(48_000 * 2)
            var f = 0
            while (f < 48_000) { val n = minOf(chunk, 48_000 - f); val o = ShortArray(n * 2); AudioMixer().mix(tracks, f.toLong(), n, o); System.arraycopy(o, 0, parts, f * 2, n * 2); f += n }
            assertEquals("pecahan $chunk", whole.toList(), parts.toList())
        }
    }

    @Test fun mixerInstanceCanBeReusedWithDifferentSizes() {
        val m = AudioMixer()
        val a = ShortArray(2000); m.mix(listOf(track(Const(100, 48_000))), 0, 1000, a)
        val b = ShortArray(20); m.mix(listOf(track(Const(200, 48_000))), 0, 10, b)
        assertTrue(a.all { it.toInt() == 100 } && b.all { it.toInt() == 200 })
    }
}

class WaveformTest {
    @Test fun peaksFollowTheSignalEnvelope() {
        val n = 48_000
        val split = 47 * 512 // batas keras tepat di perbatasan bucket
        val data = ShortArray(n * 2)
        for (i in 0 until n) { val amp = if (i < split) 8000 else 24000; val v = (amp * sin(2 * PI * 440 * i / 48000)).toInt().toShort(); data[2 * i] = v; data[2 * i + 1] = v }
        val wf = WaveformPeaks.build(ShortArrayPcmReader(data), 512)
        assertEquals(94, wf.buckets) // ceil(48000/512)
        assertEquals(8000 / 32768f, wf.amplitudes(0, split.toLong(), 1)[0], 0.02f)
        assertEquals(24000 / 32768f, wf.amplitudes(split.toLong(), n.toLong(), 1)[0], 0.02f)
        // kolom yang melintasi batas mengambil yang terbesar (perkiraan, tidak pernah meremehkan puncak)
        assertTrue(wf.amplitudes(0, n.toLong(), 1)[0] > 0.7f)
    }

    @Test fun silenceGivesZeroAmplitude() {
        val wf = WaveformPeaks.build(ShortArrayPcmReader(ShortArray(20_000)), 256)
        assertTrue(wf.amplitudes(0, 10_000, 50).all { it == 0f })
    }

    @Test fun columnsOutsideTheDataAreZero() {
        val wf = WaveformPeaks.build(ShortArrayPcmReader(ShortArray(2_000) { 20000 }), 100) // 1000 frame
        val a = wf.amplitudes(-500, 1500, 4)
        assertEquals(0f, a[0], 0f)
        assertTrue(a[1] > 0.5f && a[2] > 0.5f)
        assertEquals(0f, wf.amplitudes(5000, 6000, 3)[0], 0f)
        assertEquals(0, wf.amplitudes(0, 100, 0).size)
        assertEquals(3, wf.amplitudes(100, 100, 3).size) // rentang kosong: nol semua
    }

    @Test fun negativePeaksCountToo() {
        val wf = WaveformPeaks.build(ShortArrayPcmReader(ShortArray(2_000) { -30000 }), 100)
        assertTrue(wf.amplitudes(0, 1000, 1)[0] > 0.85f)
    }

    @Test fun serializationRoundTrips() {
        val wf = WaveformPeaks.build(ShortArrayPcmReader(ShortArray(8_000) { (it * 7 % 20000 - 10000).toShort() }), 64)
        val back = WaveformPeaks.fromBytes(wf.toBytes())!!
        assertEquals(wf.bucketFrames, back.bucketFrames)
        assertEquals(wf.peaks.toList(), back.peaks.toList())
    }

    @Test fun corruptBytesAreRejected() {
        assertNull(WaveformPeaks.fromBytes(ByteArray(3)))
        assertNull(WaveformPeaks.fromBytes(ByteArray(40)))
        val ok = WaveformPeaks.build(ShortArrayPcmReader(ShortArray(400)), 50).toBytes()
        assertNull(WaveformPeaks.fromBytes(ok.copyOf(ok.size - 1)))
    }

    @Test fun waveformIsSmall() {
        val wf = WaveformPeaks.build(ShortArrayPcmReader(ShortArray(48_000 * 2)), 512)
        assertTrue(wf.toBytes().size < 250) // satu detik audio
    }
}

class AudioDocTest {
    private val sec = 1_000_000L

    @Test fun defaultsAreUnityAndValid() {
        val d = AudioDoc()
        assertTrue(d.isValid())
        assertEquals(1f, d.gainAt(5 * sec, 0, 10 * sec), 0f)
    }

    @Test fun mutedIsZeroAndVolumeIsClamped() {
        assertEquals(0f, AudioDoc(muted = true).gainAt(0, 0, sec), 0f)
        assertEquals(AudioDoc.MAX_VOLUME, AudioDoc(AnimatedFloat(50f)).gainAt(0, 0, sec), 0f)
        assertEquals(0f, AudioDoc(AnimatedFloat(-3f)).gainAt(0, 0, sec), 0f)
    }

    @Test fun fadesAreLinearAndMultiply() {
        val d = AudioDoc(fadeInUs = 2 * sec, fadeOutUs = 2 * sec)
        assertEquals(0f, d.gainAt(0, 0, 10 * sec), 1e-6f)
        assertEquals(0.5f, d.gainAt(sec, 0, 10 * sec), 1e-6f)
        assertEquals(1f, d.gainAt(5 * sec, 0, 10 * sec), 1e-6f)
        assertEquals(0.25f, d.gainAt(9 * sec + sec / 2, 0, 10 * sec), 1e-6f)
        // fade yang saling tumpang pada layer pendek tidak pernah melebihi 1
        val short = AudioDoc(fadeInUs = 2 * sec, fadeOutUs = 2 * sec)
        assertTrue((0..20).all { short.gainAt(it * sec / 10, 0, 2 * sec) <= 1f })
    }

    @Test fun validatorRejectsBadValues() {
        assertFalse(AudioDoc(fadeInUs = -1).isValid())
        assertFalse(AudioDoc(fadeOutUs = AudioDoc.MAX_FADE_US + 1).isValid())
        assertFalse(AudioDoc(AnimatedFloat(Float.NaN)).isValid())
    }

    @Test fun shiftedMovesVolumeKeyframesOnly() {
        val a = AnimatedFloat(1f, listOf(Keyframe(sec, 0.2f), Keyframe(2 * sec, 0.8f)))
        val d = AudioDoc(a, fadeInUs = 5).shifted(sec)
        assertEquals(listOf(2 * sec, 3 * sec), d.volume.keys.map { it.timeUs })
        assertEquals(5L, d.fadeInUs)
        val plain = AudioDoc()
        assertEquals(plain, plain.shifted(sec))
    }
}

class AudioCacheTest {
    private fun writePcm(f: File, frames: Int) = f.writeBytes(ByteArray(frames * Pcm.BYTES_PER_FRAME) { (it % 50).toByte() })

    @Test fun unknownMediaHasNoStatus() {
        val c = AudioCache(File(tmpDir(), "x"))
        assertNull(c.statusOnDisk("k"))
        assertNull(c.reader("k"))
        assertNull(c.waveform("k"))
    }

    @Test fun publishMakesTheMediaReadyWithReaderAndWaveform() {
        val c = AudioCache(tmpDir())
        writePcm(c.tmpFile("k"), 5_000)
        c.publish("k")
        assertEquals(AudioStatus.READY, c.statusOnDisk("k"))
        assertEquals(5_000L, c.reader("k")!!.frames)
        assertNotNull(c.waveform("k"))
        assertFalse(c.tmpFile("k").exists())
    }

    @Test fun halfWrittenTmpFileIsNeverReady() {
        val c = AudioCache(tmpDir())
        writePcm(c.tmpFile("k"), 100)
        assertNull(c.statusOnDisk("k"))
    }

    @Test fun markNoneRecordsMediaWithoutAudio() {
        val c = AudioCache(tmpDir())
        c.markNone("k")
        assertEquals(AudioStatus.NONE, c.statusOnDisk("k"))
        assertNull(c.reader("k"))
    }

    @Test fun deleteRemovesEverything() {
        val c = AudioCache(tmpDir())
        writePcm(c.tmpFile("k"), 100); c.publish("k"); c.reader("k")
        c.delete("k")
        assertNull(c.statusOnDisk("k"))
        assertFalse(c.pcmFile("k").exists())
    }

    @Test fun republishReplacesOldData() {
        val c = AudioCache(tmpDir())
        writePcm(c.tmpFile("k"), 100); c.publish("k"); assertEquals(100L, c.reader("k")!!.frames)
        writePcm(c.tmpFile("k"), 250); c.publish("k"); assertEquals(250L, c.reader("k")!!.frames)
    }

    @Test(expected = IllegalStateException::class)
    fun publishWithoutDecodedFileFails() { AudioCache(tmpDir()).publish("k") }
}

class AudioFuzzTest {
    @Test fun randomMixesAreIndependentOfHowTheRangeIsSplit() {
        for (seed in 1..60) {
            val r = kotlin.random.Random(seed)
            val tracks = List(r.nextInt(1, 6)) {
                val frames = r.nextInt(500, 60_000)
                val data = ShortArray(frames * 2) { (r.nextInt(-20000, 20000)).toShort() }
                val vol = if (r.nextBoolean()) AnimatedFloat(r.nextFloat() * 2f) else AnimatedFloat(1f, listOf(Keyframe(r.nextLong(0, 500_000), r.nextFloat() * 2f), Keyframe(r.nextLong(600_000, 1_500_000), r.nextFloat() * 2f)))
                MixTrack(ShortArrayPcmReader(data), r.nextLong(0, 600_000), r.nextLong(0, 100_000), r.nextLong(50_000, 1_200_000),
                    AudioDoc(vol, muted = r.nextInt(8) == 0, fadeInUs = r.nextLong(0, 300_000), fadeOutUs = r.nextLong(0, 300_000)))
            }
            val total = 72_000
            val whole = ShortArray(total * 2).also { AudioMixer().mix(tracks, 0, total, it) }
            val parts = ShortArray(total * 2)
            var f = 0
            while (f < total) {
                val n = minOf(r.nextInt(1, 5000), total - f)
                val o = ShortArray(n * 2); AudioMixer().mix(tracks, f.toLong(), n, o); System.arraycopy(o, 0, parts, f * 2, n * 2); f += n
            }
            assertEquals("seed=$seed", whole.toList(), parts.toList())
        }
    }

    @Test fun randomConvertersAreChunkInvariantAndWellSized() {
        for (seed in 1..60) {
            val r = kotlin.random.Random(seed)
            val rate = listOf(8000, 11025, 16000, 22050, 32000, 44100, 48000, 88200, 96000).random(r)
            val ch = r.nextInt(1, 7)
            val n = r.nextInt(1, 40_000)
            val src = ShortArray(n * ch) { r.nextInt(-30000, 30000).toShort() }
            val whole = PcmConverter(rate, ch).feed(src, n)
            assertTrue("seed=$seed: panjang ${whole.size / 2} untuk $n frame pada $rate Hz", kotlin.math.abs(whole.size / 2 - n.toDouble() * 48000 / rate) <= kotlin.math.ceil(48000.0 / rate) + 3)
            val conv = PcmConverter(rate, ch)
            val parts = ArrayList<Short>()
            var i = 0
            while (i < n) { val m = minOf(r.nextInt(1, 3000), n - i); parts += conv.feed(src.copyOfRange(i * ch, (i + m) * ch), m).toList(); i += m }
            assertTrue("seed=$seed: panjang gabungan", kotlin.math.abs(parts.size - whole.size) <= 2 * (kotlin.math.ceil(48000.0 / rate).toInt() + 3))
            for (k in 0 until minOf(parts.size, whole.size)) assertTrue("seed=$seed indeks $k: ${parts[k]} vs ${whole[k]}", kotlin.math.abs(parts[k] - whole[k]) <= 1)
        }
    }
}
