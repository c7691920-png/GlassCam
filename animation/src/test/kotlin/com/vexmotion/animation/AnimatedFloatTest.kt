package com.vexmotion.animation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AnimatedFloatNonFiniteTest {
    private val animated = AnimatedFloat(1f, listOf(Keyframe(1_000, 2f), Keyframe(2_000, 3f)))

    @Test fun nonFiniteValuesAreIgnoredByEveryMutator() {
        for (bad in listOf(Float.NaN, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY)) {
            assertEquals(AnimatedFloat(1f), AnimatedFloat(1f).withValueAt(0, bad, 10))
            assertEquals(animated, animated.withValueAt(1_000, bad, 10))
            assertEquals(animated, animated.withValueAt(5_000, bad, 10)) // tidak membuat keyframe baru
            assertEquals(animated, animated.withKeyMoved(0, 500, bad, 10))
            assertEquals(animated, animated.withBezierAt(1_000, 10, bad, 0f, 0.5f, 1f))
            assertEquals(animated, animated.withBezierAt(1_000, 10, 0.3f, 0f, 0.5f, bad))
        }
    }

    @Test fun finiteValuesStillWorkAndResultsAreValid() {
        assertTrue(animated.withValueAt(1_000, 9f, 10).isValid())
        assertTrue(animated.withBezierAt(1_000, 10, 0.2f, -1f, 0.8f, 2f).isValid())
        assertTrue(animated.withKeyMoved(1, 3_000, 7f, 100).isValid())
    }
}
