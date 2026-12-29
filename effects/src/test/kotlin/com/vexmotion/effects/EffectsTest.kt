package com.vexmotion.effects

import com.vexmotion.animation.AnimatedFloat
import com.vexmotion.animation.Interp
import com.vexmotion.animation.Keyframe
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class EffectRegistryTest {
    private val idRe = Regex("^[a-z0-9_]{1,32}$")

    @Test fun catalogIsNotEmptyAndIdsAreUniqueAndSafe() {
        assertTrue(EffectRegistry.all.isNotEmpty())
        assertEquals(EffectRegistry.all.size, EffectRegistry.all.map { it.id }.toSet().size)
        assertTrue(EffectRegistry.all.all { Regex("^[a-z0-9_]{1,64}$").matches(it.id) })
    }

    @Test fun everyDefIsWellFormed() {
        for (d in EffectRegistry.all) {
            assertTrue("${d.id} tanpa lintasan", d.passes.isNotEmpty())
            val ids = d.params.map { it.id } + d.colors.map { it.id }
            assertEquals("${d.id}: id parameter ganda", ids.size, ids.toSet().size)
            assertTrue("${d.id}: id parameter tidak aman", ids.all { idRe.matches(it) })
            assertTrue(d.params.size + d.colors.size <= EffectDoc.MAX_PARAMS)
            for (p in d.params) {
                assertTrue("${d.id}.${p.id}: min < max", p.min < p.max)
                assertTrue("${d.id}.${p.id}: bawaan di luar rentang", p.default in p.min..p.max)
            }
        }
    }

    @Test fun createGivesValidDefaultInstance() {
        for (d in EffectRegistry.all) {
            val e = EffectRegistry.create(d.id, "fx-1")!!
            assertTrue(e.isValid())
            assertTrue(e.params.isEmpty() && e.enabled)
        }
        assertNull(EffectRegistry.create("tidak_ada", "fx-1"))
        assertNull(EffectRegistry.get("tidak_ada"))
    }

    @Test fun everyShaderHasHeaderUniformsAndExactlyOneMain() {
        for (d in EffectRegistry.all) for (i in d.passes.indices) {
            val src = EffectShaders.fragment(d, i)
            assertEquals("${d.id}[$i]: jumlah main", 1, Regex("void\\s+main\\s*\\(").findAll(src).count())
            assertTrue(src.contains("uniform sampler2D uTex;"))
            assertTrue(src.contains("vec4 unpremul("))
            for (p in d.params) assertEquals("${d.id}: deklarasi u_${p.id}", 1, Regex("uniform float u_${p.id};").findAll(src).count())
            for (c in d.colors) assertEquals(1, Regex("uniform vec4 u_${c.id};").findAll(src).count())
            // header harus lebih dulu dari isi lintasan
            assertTrue(src.indexOf("uniform sampler2D uTex;") < src.indexOf("void main"))
        }
    }

    @Test fun boxBlurHasTwoPassesAndPaddingFollowsRadius() {
        val blur = EffectRegistry.get("box_blur")!!
        assertEquals(2, blur.passes.size)
        assertEquals(25f, blur.padding(mapOf("radius" to 25f)), 0f)
        assertEquals(0f, EffectRegistry.get("invert")!!.padding(mapOf("amount" to 1f)), 0f)
    }
}

class EffectRuntimeTest {
    private fun doc(type: String, vararg p: Pair<String, AnimatedFloat>, enabled: Boolean = true) =
        EffectDoc("fx-1", type, enabled, p.toMap())

    @Test fun defaultsAreUsedWhenNothingWasChanged() {
        val r = EffectRuntime.evaluate(doc("brightness_contrast"), 0L, 0L)!!
        assertEquals(0f, r.values.getValue("brightness"), 0f)
        assertEquals(0f, r.values.getValue("contrast"), 0f)
        assertEquals(0f, r.padding, 0f)
    }

    @Test fun staticValuesAreClampedToTheRange() {
        val r = EffectRuntime.evaluate(doc("brightness_contrast", "brightness" to AnimatedFloat(9f), "contrast" to AnimatedFloat(-9f)), 0L, 0L)!!
        assertEquals(1f, r.values.getValue("brightness"), 0f)
        assertEquals(-1f, r.values.getValue("contrast"), 0f)
    }

    @Test fun nonFiniteValuesFallBackToTheDefault() {
        val r = EffectRuntime.evaluate(doc("box_blur", "radius" to AnimatedFloat(Float.NaN)), 0L, 0L)!!
        assertEquals(10f, r.values.getValue("radius"), 0f)
    }

    @Test fun keyframesAreInterpolatedAtTheGivenTime() {
        val a = AnimatedFloat(0f, listOf(Keyframe(1_000_000, 0f, Interp.LINEAR), Keyframe(3_000_000, 40f, Interp.LINEAR)))
        val d = doc("box_blur", "radius" to a)
        assertEquals(0f, EffectRuntime.evaluate(d, 0L, 0L)!!.values.getValue("radius"), 1e-4f)
        assertEquals(20f, EffectRuntime.evaluate(d, 2_000_000L, 0L)!!.values.getValue("radius"), 1e-3f)
        assertEquals(40f, EffectRuntime.evaluate(d, 9_000_000L, 0L)!!.values.getValue("radius"), 1e-4f)
    }

    @Test fun animatedPaddingFollowsTheAnimatedRadius() {
        val a = AnimatedFloat(0f, listOf(Keyframe(0, 0f, Interp.LINEAR), Keyframe(1_000_000, 30f, Interp.LINEAR)))
        assertEquals(15f, EffectRuntime.evaluate(doc("box_blur", "radius" to a), 500_000L, 0L)!!.padding, 1e-3f)
    }

    @Test fun disabledAndUnknownEffectsAreSkipped() {
        assertNull(EffectRuntime.evaluate(doc("box_blur", enabled = false), 0L, 0L))
        assertNull(EffectRuntime.evaluate(doc("efek_masa_depan"), 0L, 0L))
        val all = EffectRuntime.evaluateAll(listOf(doc("invert"), doc("efek_masa_depan"), doc("box_blur", enabled = false), doc("box_blur")), 0L, 0L)
        assertEquals(listOf("invert", "box_blur"), all.map { it.type })
    }

    @Test fun timeIsOnlyReportedForTimeDependentEffects() {
        assertEquals(0f, EffectRuntime.evaluate(doc("invert"), 5_000_000L, 1_000_000L)!!.timeSec, 0f)
    }

    @Test fun existingStageElevenEffectsKeepTheirIds() {
        for (id in listOf("brightness_contrast", "hue_saturation", "invert", "box_blur")) assertNotNull(EffectRegistry.get(id)) // berkas lama tetap terbaca
    }

    @Test fun totalPaddingAddsUpAndIsCapped() {
        fun run(p: Float) = EffectRun("box_blur", emptyMap(), emptyMap(), p, 0f)
        assertEquals(30f, EffectRuntime.totalPadding(listOf(run(10f), run(20f))), 1e-4f)
        assertEquals(EffectRuntime.MAX_PADDING, EffectRuntime.totalPadding(listOf(run(300f), run(300f))), 0f)
        assertEquals(0f, EffectRuntime.totalPadding(emptyList()), 0f)
    }

    @Test fun equalRunsCompareEqualSoUnchangedFramesAreNotRedrawn() {
        val a = EffectRuntime.evaluate(doc("box_blur", "radius" to AnimatedFloat(12f)), 0L, 0L)
        val b = EffectRuntime.evaluate(doc("box_blur", "radius" to AnimatedFloat(12f)), 777L, 0L)
        assertEquals(a, b)
    }
}

class EffectDocTest {
    @Test fun validatorChecksIdsTypesAndKeys() {
        assertTrue(EffectDoc("fx-1", "box_blur").isValid())
        assertFalse(EffectDoc("../x", "box_blur").isValid())
        assertFalse(EffectDoc("fx-1", "Box Blur").isValid())
        assertFalse(EffectDoc("fx-1", "box_blur", params = mapOf("Radius!" to AnimatedFloat(1f))).isValid())
        assertFalse(EffectDoc("fx-1", "box_blur", params = mapOf("radius" to AnimatedFloat(Float.NaN))).isValid())
        assertFalse(EffectDoc("fx-1", "box_blur", colors = mapOf("BAD KEY" to 0)).isValid())
    }

    @Test fun unknownTypeIsStillValidSoNewerFilesKeepTheirEffects() {
        assertTrue(EffectDoc("fx-1", "efek_masa_depan", params = mapOf("kekuatan" to AnimatedFloat(3f))).isValid())
    }

    @Test fun listValidationCapsCountAndRejectsDuplicateIds() {
        assertTrue(EffectDoc.listIsValid(emptyList()))
        assertTrue(EffectDoc.listIsValid(List(EffectDoc.MAX_EFFECTS) { EffectDoc("fx-$it", "invert") }))
        assertFalse(EffectDoc.listIsValid(List(EffectDoc.MAX_EFFECTS + 1) { EffectDoc("fx-$it", "invert") }))
        assertFalse(EffectDoc.listIsValid(listOf(EffectDoc("a", "invert"), EffectDoc("a", "box_blur"))))
    }

    @Test fun shiftedMovesEveryParameterKeyframe() {
        val a = AnimatedFloat(0f, listOf(Keyframe(1_000_000, 0f), Keyframe(2_000_000, 5f)))
        val e = EffectDoc("fx-1", "box_blur", params = mapOf("radius" to a)).shifted(500_000L)
        assertEquals(listOf(1_500_000L, 2_500_000L), e.params.getValue("radius").keys.map { it.timeUs })
        val same = EffectDoc("fx-1", "invert")
        assertEquals(same, same.shifted(1_000L)) // tanpa keyframe: tidak berubah
        assertNotNull(e.shifted(0L))
    }
}

class PassPlannerTest {
    private fun spec(shift: Int = 0, orig: Boolean = false) = PassSpec(shift, orig)

    @Test fun noPassesMeansNothingToDo() {
        assertTrue(PassPlanner.plan(emptyList()).isEmpty())
        assertTrue(PassPlanner.plan(listOf(emptyList(), emptyList())).isEmpty())
        assertEquals(0, PassPlanner.finalSlot(emptyList()))
    }

    @Test fun singlePassReadsSlotZeroAndWritesSlotOne() {
        val s = PassPlanner.plan(listOf(listOf(spec())))
        assertEquals(listOf(PassStep(0, 0, 0, 0, 0, 1, -1)), s)
        assertEquals(1, PassPlanner.finalSlot(s))
    }

    @Test fun plainPassesAlternateTwoSlotsAcrossEffects() {
        val s = PassPlanner.plan(listOf(listOf(spec(), spec()), listOf(spec())))
        assertEquals(listOf(1, 0, 1), s.map { it.dstSlot })
        assertTrue(s.zipWithNext().all { (a, b) -> a.dstShift == b.srcShift && a.dstSlot == b.srcSlot })
    }

    @Test fun effectsWithoutPassesAreSkippedButKeepIndices() {
        val s = PassPlanner.plan(listOf(emptyList(), listOf(spec())))
        assertEquals(listOf(PassStep(1, 0, 0, 0, 0, 1, -1)), s)
    }

    @Test fun originalIsKeptAndThirdSlotIsUsedWhenAPassNeedsIt() {
        // extract, blur H, blur V, composite(orig)
        val s = PassPlanner.plan(listOf(listOf(spec(), spec(), spec(), spec(orig = true))))
        val orig = 0
        assertTrue(s.all { it.dstSlot != orig }) // masukan asli di slot 0 tidak pernah ditimpa
        assertEquals(orig, s.last().origSlot)
        assertEquals(-1, s.first().origSlot)
        assertTrue(s.all { !(it.srcShift == it.dstShift && it.srcSlot == it.dstSlot) })
    }

    @Test fun downscaledPassesUseTheirOwnBuffers() {
        // glow tingkat 2: ekstrak, turun 1, turun 2, blur H, blur V, naik 1, naik 0, komposit
        val specs = listOf(spec(), spec(1), spec(2), spec(2), spec(2), spec(1), spec(0), spec(0, orig = true))
        val s = PassPlanner.plan(listOf(specs))
        assertEquals(specs.map { it.shift }, s.map { it.dstShift })
        assertTrue(s.zipWithNext().all { (a, b) -> a.dstShift == b.srcShift && a.dstSlot == b.srcSlot })
        assertTrue(s.none { it.srcShift == it.dstShift && it.srcSlot == it.dstSlot })
        assertTrue(s.filter { it.dstShift == 0 }.all { it.dstSlot != 0 }) // slot masukan asli aman
        assertEquals(0, s.last().dstShift)
        assertEquals(0, s.last().origSlot)
    }

    @Test fun nextEffectReadsThePreviousResultAsItsOriginal() {
        val glow = listOf(spec(), spec(), spec(orig = true))
        val s = PassPlanner.plan(listOf(glow, glow))
        val firstOut = s[2].dstSlot
        assertEquals(firstOut, s[3].srcSlot)          // efek kedua mulai dari hasil efek pertama
        assertEquals(firstOut, s.last().origSlot)     // dan itulah "asli" bagi efek kedua
        assertTrue(s.drop(3).all { it.dstSlot != firstOut })
    }

    @Test(expected = IllegalArgumentException::class)
    fun lastPassOfAnEffectMustBeFullResolution() {
        PassPlanner.plan(listOf(listOf(spec(), spec(1))))
    }
}

/** Memeriksa semua efek bawaan pada nilai bawaan dan nilai ekstrem: rencana lintasannya harus sah. */
class EffectPlansTest {
    private fun runOf(def: EffectDef, values: Map<String, Float>): EffectRun? {
        val params = values.mapValues { (_, v) -> AnimatedFloat(v) }
        return EffectRuntime.evaluate(EffectDoc("fx", def.id, params = params), 0L, 0L)
    }

    private fun valueSets(def: EffectDef): List<Map<String, Float>> {
        val sets = ArrayList<Map<String, Float>>()
        sets += emptyMap()
        sets += def.params.associate { it.id to it.min }
        sets += def.params.associate { it.id to it.max }
        for (p in def.params) { sets += mapOf(p.id to p.min); sets += mapOf(p.id to p.max); sets += mapOf(p.id to (p.min + p.max) / 2f) }
        // tiap tingkat blur: nilai di tiap sisi ambang
        for (v in listOf(0f, 0.04f, 0.06f, 6f, 6.1f, 14f, 14.1f, 32f, 32.1f, 100f)) for (p in def.params) sets += mapOf(p.id to v.coerceIn(p.min, p.max))
        return sets
    }

    private fun check(steps: List<PassStep>) {
        assertTrue(steps.none { it.srcShift == it.dstShift && it.srcSlot == it.dstSlot })
        assertTrue(steps.zipWithNext().all { (a, b) -> a.dstShift == b.srcShift && a.dstSlot == b.srcSlot || a.effectIndex != b.effectIndex })
        if (steps.isNotEmpty()) assertEquals(0, steps.last().dstShift)
        for (st in steps) {
            assertTrue(st.dstShift in 0..EffectPass.MAX_SHIFT)
            assertTrue(st.dstSlot < (if (st.dstShift == 0) PassPlanner.FULL_SLOTS else PassPlanner.SHIFT_SLOTS))
            if (st.origSlot >= 0) assertTrue(st.dstSlot != st.origSlot || st.dstShift != 0) // gambar asli tidak ditimpa oleh lintasan yang memakainya
        }
    }

    @Test fun everyEffectProducesAValidPlanAtDefaultsAndExtremes() {
        for (def in EffectRegistry.all) for (v in valueSets(def)) {
            val run = runOf(def, v) ?: continue
            assertTrue("${def.id}: tanpa lintasan aktif", run.passes.isNotEmpty())
            assertEquals("${def.id}: lintasan terakhir bukan resolusi penuh", 0, def.passes[run.passes.last()].shift)
            val specs = run.passes.map { PassSpec(def.passes[it].shift, def.passes[it].usesOrig) }
            check(PassPlanner.plan(listOf(specs)))
        }
    }

    @Test fun everyEffectIsActiveAtItsDefaults() {
        for (def in EffectRegistry.all) assertNotNull("${def.id} tidak aktif pada nilai bawaan", runOf(def, emptyMap()))
    }

    @Test fun chainsOfAllEffectsStayValid() {
        val runs = EffectRegistry.all.mapNotNull { runOf(it, emptyMap()) }
        val specs = runs.map { r -> val d = EffectRegistry.get(r.type)!!; r.passes.map { PassSpec(d.passes[it].shift, d.passes[it].usesOrig) } }
        check(PassPlanner.plan(specs))
    }

    @Test fun gaussianBlurPicksResolutionLevelByAmount() {
        val def = EffectRegistry.get("gaussian_blur")!!
        fun shifts(amount: Float) = runOf(def, mapOf("amount" to amount))!!.passes.map { def.passes[it].shift }
        assertEquals(listOf(0, 0), shifts(4f))                 // blur mendatar + tegak pada resolusi penuh
        assertEquals(listOf(1, 1, 1, 0), shifts(10f))          // turun 1, blur H dan V, naik
        assertEquals(listOf(1, 2, 2, 2, 1, 0), shifts(20f))
        assertEquals(listOf(1, 2, 3, 3, 3, 2, 1, 0), shifts(80f))
    }

    @Test fun zeroBlurAndZeroIntensityDisableTheirEffects() {
        assertNull(runOf(EffectRegistry.get("gaussian_blur")!!, mapOf("amount" to 0f)))
        assertNull(runOf(EffectRegistry.get("glow")!!, mapOf("intensity" to 0f)))
        assertNull(runOf(EffectRegistry.get("glow")!!, mapOf("radius" to 0f)))
        assertNull(runOf(EffectRegistry.get("drop_shadow")!!, mapOf("opacity" to 0f)))
    }

    @Test fun shadowWithoutBlurSkipsTheBlurPasses() {
        val def = EffectRegistry.get("drop_shadow")!!
        assertEquals(2, runOf(def, mapOf("blur" to 0f))!!.passes.size) // siluet + komposit
        assertTrue(runOf(def, mapOf("blur" to 20f))!!.passes.size > 2)
    }

    @Test fun glowAndShadowReadTheOriginalOnlyInTheirLastPass() {
        for (id in listOf("glow", "drop_shadow")) {
            val def = EffectRegistry.get(id)!!
            val run = runOf(def, emptyMap())!!
            val used = run.passes.map { def.passes[it].usesOrig }
            assertEquals(true, used.last())
            assertTrue(used.dropLast(1).none { it })
        }
    }

    @Test fun paddingCoversBlurSpreadAndOffsets() {
        val shadow = EffectRegistry.get("drop_shadow")!!
        assertEquals(3f * 8f + 10f, runOf(shadow, emptyMap())!!.padding, 1e-4f)
        assertEquals(30f, runOf(EffectRegistry.get("gaussian_blur")!!, mapOf("amount" to 10f))!!.padding, 1e-4f)
        assertEquals(8f, runOf(EffectRegistry.get("rgb_split")!!, emptyMap())!!.padding, 1e-4f)
        assertEquals(0f, runOf(EffectRegistry.get("chroma_key")!!, emptyMap())!!.padding, 0f)
    }

    @Test fun grainIsTheTimeDependentEffect() {
        val grain = EffectRegistry.get("grain")!!
        val d = EffectDoc("fx", "grain")
        assertEquals(2.5f, EffectRuntime.evaluate(d, 3_500_000L, 1_000_000L)!!.timeSec, 1e-4f)
        assertTrue(EffectRegistry.all.filter { it.usesTime }.map { it.id } == listOf("grain"))
        assertNotNull(grain)
    }
}
