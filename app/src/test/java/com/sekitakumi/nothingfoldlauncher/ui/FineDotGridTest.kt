package com.sekitakumi.nothingfoldlauncher.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class FineDotGridTest {

    @Test
    fun `upscaling turns each cell into a block and keeps the shape`() {
        assertEquals(
            listOf("##..", "##..", "..##", "..##"),
            upscalePattern(listOf("#.", ".#"), 2),
        )
    }

    @Test
    fun `large clock digits double the 5x7 glyph`() {
        val fine = upscalePattern(dotMatrixGlyph('8'), LARGE_CLOCK_SUBDIVISION)
        assertEquals(14, fine.size)
        assertEquals(10, fine.first().length)
    }

    @Test
    fun `fine grid shares the knob icon pitch`() {
        assertEquals(FINE_DOT_PITCH_DP, KnobLogo.KINDLE.cellDp, 0f)
        assertEquals(FINE_DOT_PITCH_DP, KnobLogo.YOUTUBE.cellDp, 0f)
    }

    @Test
    fun `large clock glyph keeps its former footprint`() {
        // 4dp dots and 2dp gaps round to 11px and 5px on the unfolded screen, as the former layout did.
        assertEquals(75, largeClockSpanPx(5, dotPx = 11, gapPx = 5))
        assertEquals(107, largeClockSpanPx(7, dotPx = 11, gapPx = 5))
    }

    @Test
    fun `fine ink is centred on the footprint and barely larger`() {
        val inkWidth = fineInkSpanDp(10)
        val inkHeight = fineInkSpanDp(14)
        assertEquals(29.884f, inkWidth, 0.001f)
        assertEquals(42.284f, inkHeight, 0.001f)
        assertEquals(-0.942f, centredInset(28f, inkWidth), 0.001f)
    }
}
