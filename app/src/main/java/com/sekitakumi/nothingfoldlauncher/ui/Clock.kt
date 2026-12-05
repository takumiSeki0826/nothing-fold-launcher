package com.sekitakumi.nothingfoldlauncher.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Footprint of one glyph cell of the large clock; the finer dots are drawn over this area.
private val LARGE_CLOCK_CELL_SIZE = 4.dp
private val LARGE_CLOCK_CELL_GAP = 2.dp
private val LARGE_CLOCK_CHAR_GAP = 6.dp

@Composable
fun Clock(modifier: Modifier = Modifier) {
    val now by produceState(initialValue = Date()) {
        while (true) {
            value = Date()
            delay(1_000L)
        }
    }

    Column(modifier = modifier.padding(start = 16.dp, top = 32.dp)) {
        Row(verticalAlignment = Alignment.Bottom) {
            LargeDotTime(text = timeText(now), color = Color.White)
            DotMatrixTime(
                text = secondsText(now),
                color = Color.Gray,
                dotSize = 1.5.dp,
                dotGap = 1.dp,
                charGap = 2.5.dp,
                modifier = Modifier.padding(start = 8.dp),
            )
        }
    }
}

/** The large HH:mm, drawn on the same fine dot grid as the home-knob icons. */
@Composable
private fun LargeDotTime(text: String, color: Color) {
    val density = LocalDensity.current
    val cellPx = with(density) { LARGE_CLOCK_CELL_SIZE.roundToPx() }
    val gapPx = with(density) { LARGE_CLOCK_CELL_GAP.roundToPx() }
    Row(horizontalArrangement = Arrangement.spacedBy(LARGE_CLOCK_CHAR_GAP)) {
        for (char in text) {
            val glyph = dotMatrixGlyph(char)
            val rows = upscalePattern(glyph, LARGE_CLOCK_SUBDIVISION)
            val footprint = with(density) {
                DpSize(
                    largeClockSpanPx(glyph.first().length, cellPx, gapPx).toDp(),
                    largeClockSpanPx(glyph.size, cellPx, gapPx).toDp(),
                )
            }
            Canvas(modifier = Modifier.size(footprint)) {
                val pitch = FINE_DOT_PITCH_DP.dp.toPx()
                val radius = pitch * FINE_DOT_RADIUS_FRACTION
                // The ink is slightly larger than the footprint and overhangs it evenly.
                val originX = centredInset(size.width, fineInkSpanDp(rows.first().length).dp.toPx()) + radius
                val originY = centredInset(size.height, fineInkSpanDp(rows.size).dp.toPx()) + radius
                for (r in rows.indices) {
                    for (c in rows[r].indices) {
                        if (rows[r][c] == '#') {
                            drawCircle(color, radius, Offset(originX + c * pitch, originY + r * pitch))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DotMatrixTime(
    text: String,
    color: Color,
    modifier: Modifier = Modifier,
    dotSize: Dp,
    dotGap: Dp,
    charGap: Dp,
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(charGap)) {
        for (char in text) {
            val glyph = dotMatrixGlyph(char)
            Column(verticalArrangement = Arrangement.spacedBy(dotGap)) {
                for (row in glyph) {
                    Row(horizontalArrangement = Arrangement.spacedBy(dotGap)) {
                        for (cell in row) {
                            val dotColor = if (cell == '#') color else Color.Transparent
                            Box(
                                modifier = Modifier
                                    .size(dotSize)
                                    .background(dotColor, shape = CircleShape),
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun timeText(date: Date): String =
    SimpleDateFormat("HH:mm", Locale.getDefault()).format(date)

private fun secondsText(date: Date): String =
    SimpleDateFormat("ss", Locale.getDefault()).format(date)

