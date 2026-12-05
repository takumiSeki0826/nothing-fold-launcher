package com.sekitakumi.nothingfoldlauncher.ui

/**
 * The fine dot grid shared by the home-knob icons and the large home clock,
 * so their dots match in size and spacing.
 */
internal const val FINE_DOT_PITCH_DP = 3.1f
internal const val FINE_DOT_RADIUS_FRACTION = 0.32f

/** Replaces every cell of [rows] with a [factor] x [factor] block, so the shape is unchanged. */
internal fun upscalePattern(rows: List<String>, factor: Int): List<String> = rows.flatMap { row ->
    val wide = row.map { cell -> cell.toString().repeat(factor) }.joinToString("")
    List(factor) { wide }
}

/** Distance in dp from the outer edge of the first dot to that of the last, over [cells] fine cells. */
internal fun fineInkSpanDp(cells: Int): Float = (cells - 1 + 2 * FINE_DOT_RADIUS_FRACTION) * FINE_DOT_PITCH_DP

/** Offset that centres [ink] on [footprint] (same unit); negative when the ink overhangs. */
internal fun centredInset(footprint: Float, ink: Float): Float = (footprint - ink) / 2f
