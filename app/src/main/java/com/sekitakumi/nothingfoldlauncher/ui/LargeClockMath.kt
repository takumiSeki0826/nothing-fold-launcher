package com.sekitakumi.nothingfoldlauncher.ui

/** Fine cells per glyph cell along each axis; 2 x 3.1dp is closest to the clock's former 6dp pitch. */
internal const val LARGE_CLOCK_SUBDIVISION = 2

/**
 * Layout size in px of [cells] glyph cells, each dot and gap rounded to px on its own,
 * so the surrounding layout stays where it was with the coarser dots.
 */
internal fun largeClockSpanPx(cells: Int, dotPx: Int, gapPx: Int): Int = cells * dotPx + (cells - 1) * gapPx
