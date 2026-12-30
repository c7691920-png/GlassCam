package com.vexmotion.core

import java.io.File
import java.nio.file.Files
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CrashReportTest {
    private fun report(stack: String) = CrashReport.format("0.17.0 (18)", "Acme X1", "14 (API 34)", 1234L, "main", stack)

    @Test fun headerCarriesTheContextNeededToReproduce() {
        val r = report("java.lang.IllegalStateException: x")
        for (part in listOf("0.17.0 (18)", "Acme X1", "14 (API 34)", "1234", "main", "IllegalStateException")) assertTrue(part, r.contains(part))
    }

    @Test fun shortStacksAreKeptWhole() {
        val stack = "a\n".repeat(100)
        assertTrue(report(stack).endsWith(stack))
    }

    @Test fun longStacksAreCutInTheMiddleKeepingBothEnds() {
        val stack = "AWAL-JEJAK\n" + "at x.y(z)\n".repeat(5_000) + "Caused by: PENYEBAB-DASAR"
        val r = report(stack)
        assertTrue(r.length <= CrashReport.MAX_CHARS)
        assertTrue(r.contains("AWAL-JEJAK"))
        assertTrue(r.contains("PENYEBAB-DASAR"))
        assertTrue(r.contains("(dipotong)"))
    }

    @Test fun exactLimitIsNotCut() {
        val room = CrashReport.MAX_CHARS - report("").length
        val r = report("z".repeat(room))
        assertEquals(CrashReport.MAX_CHARS, r.length)
        assertTrue(!r.contains("(dipotong)"))
        assertTrue(report("z".repeat(room + 1)).contains("(dipotong)"))
    }

    @Test fun storeKeepsOnlyTheLastReportAndCanClear() {
        val store = CrashStore(File(Files.createTempDirectory("crash").toFile(), "sub"))
        assertNull(store.read())
        store.write("satu")
        store.write("dua")
        assertEquals("dua", store.read())
        store.clear()
        assertNull(store.read())
        store.clear() // aman dipanggil lagi
    }

    @Test fun storeNeverThrowsWhenTheFolderCannotBeUsed() {
        val notADir = File.createTempFile("vex", "f") // berkas biasa, tidak bisa menjadi folder
        val store = CrashStore(notADir)
        store.write("x")
        assertNull(store.read())
    }

    @Test fun blankReportCountsAsNone() {
        val store = CrashStore(Files.createTempDirectory("crash").toFile())
        store.write("   \n")
        assertNull(store.read())
    }
}
