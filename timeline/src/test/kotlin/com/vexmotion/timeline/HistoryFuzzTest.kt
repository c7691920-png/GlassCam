package com.vexmotion.timeline

import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Uji acak riwayat: urutan record/undo/redo acak harus cocok dengan model acuan sederhana dan tidak pernah melebihi batas. */
class HistoryFuzzTest {
    @Test fun randomSequencesMatchAReferenceModel() {
        for (seed in 1..200) {
            val r = Random(seed)
            val limit = r.nextInt(1, 12)
            val h = History<Int>(limit)
            val undo = ArrayList<Int>(); val redo = ArrayList<Int>()
            var cur = 0
            repeat(300) { step ->
                when (r.nextInt(3)) {
                    0 -> { // perubahan baru
                        h.record(cur); undo += cur; if (undo.size > limit) undo.removeAt(0); redo.clear()
                        cur = r.nextInt(1000)
                    }
                    1 -> { // urungkan
                        val got = h.undo(cur)
                        if (undo.isEmpty()) assertNull("seed=$seed langkah=$step", got) else {
                            redo += cur; cur = undo.removeAt(undo.size - 1)
                            assertEquals("seed=$seed langkah=$step", cur, got)
                        }
                    }
                    else -> { // ulangi
                        val got = h.redo(cur)
                        if (redo.isEmpty()) assertNull("seed=$seed langkah=$step", got) else {
                            undo += cur; cur = redo.removeAt(redo.size - 1)
                            assertEquals("seed=$seed langkah=$step", cur, got)
                        }
                    }
                }
                assertTrue(undo.size <= limit)
            }
        }
    }
}
