package com.sekitakumi.nothingfoldlauncher.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class KnobLogoTest {

    @Test
    fun `youtube package maps to the play logo`() {
        assertEquals(KnobLogo.YOUTUBE, knobLogoFor("com.google.android.youtube"))
    }

    @Test
    fun `kindle package maps to the book logo`() {
        assertEquals(KnobLogo.KINDLE, knobLogoFor("com.amazon.kindle"))
    }

    @Test
    fun `youtube music and unassigned knobs have no logo`() {
        assertNull(knobLogoFor("com.google.android.apps.youtube.music"))
        assertNull(knobLogoFor("com.sec.android.app.myfiles"))
        assertNull(knobLogoFor("com.twitter.android"))
        assertNull(knobLogoFor("com.anthropic.claude"))
        assertNull(knobLogoFor(null))
    }

    @Test
    fun `patterns are rectangular`() {
        for (logo in KnobLogo.values()) {
            val rows = logo.pattern
            assertTrue(rows.all { it.length == rows.first().length })
        }
    }

    @Test
    fun `kindle is a book icon on a fine fixed grid`() {
        val rows = KnobLogo.KINDLE.pattern
        assertEquals(23, rows.first().length)
        assertTrue(rows.size in 14..18)
        assertTrue(KnobLogo.KINDLE.cellDp in 0.1f..KnobLogo.KINDLE_WORDMARK.cellDp)
    }

    @Test
    fun `youtube play logo shares the kindle dot pitch`() {
        assertEquals(KnobLogo.KINDLE.cellDp, KnobLogo.YOUTUBE.cellDp, 0f)
    }

    @Test
    fun `youtube play logo stays a vertically symmetric triangle of its former size`() {
        val rows = KnobLogo.YOUTUBE.pattern
        assertEquals(14, rows.size)
        assertEquals(12, rows.first().length)
        assertEquals(rows, rows.reversed())
        // Each row is one solid run from the left edge, widening toward the tip.
        assertTrue(rows.all { it.matches(Regex("#+\\.*")) })
        val widths = rows.take(7).map { row -> row.count { it == '#' } }
        assertEquals(widths.sorted().distinct(), widths)
        assertEquals(12, widths.last())
    }

    @Test
    fun `retired kindle wordmark is kept but never matched`() {
        val rows = KnobLogo.KINDLE_WORDMARK.pattern
        assertEquals(7, rows.size)
        assertEquals(23, rows.first().length) // k4 i1 n4 d4 l1 e4 + 5 gaps
        assertTrue(KnobLogo.KINDLE_WORDMARK.retired)
        assertEquals(KnobLogo.KINDLE_WORDMARK.packageName, KnobLogo.KINDLE.packageName)
        assertEquals(KnobLogo.KINDLE, knobLogoFor("com.amazon.kindle"))
    }

    @Test
    fun `lowercase word pattern joins letters with one blank column`() {
        assertEquals(listOf("#.#", "#.#", "#.#", "#.#", "#.#", "#.#", "#.#"), lowercaseWordPattern("ll"))
    }
}
