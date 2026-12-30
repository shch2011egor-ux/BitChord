package com.music.bitchord.ui.components

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HeaderMotionTest {
    @Test
    fun blurStartsAtTheBottomOfTheBarAndEndsAtTheTop() {
        // A 400 px sleeve with an 80 px bar. Framed artwork includes the top inset.
        for (bottom in listOf(400, 492)) {
            assertEquals(0f, albumEdgeAlpha(bottom, 0, 80f), 0f)
            assertEquals(0f, albumEdgeAlpha(bottom, bottom - 80, 80f), 0f)
            assertEquals(0.5f, albumEdgeAlpha(bottom, bottom - 40, 80f), 0.0001f)
            assertEquals(1f, albumEdgeAlpha(bottom, bottom, 80f), 0f)
        }
    }

    @Test
    fun reversingScrollRetracesASmoothBoundedRamp() {
        val samples = (450 downTo 0).map { albumEdgeAlpha(400, it, 100f) }
        assertTrue(samples.all { it in 0f..1f })
        assertTrue(samples.zipWithNext().all { (a, b) -> a >= b && a - b < 0.016f })
        assertEquals(0f, samples.last(), 0f)
    }

    @Test
    fun noFlashBeforeMeasurementOrDuringOverscroll() {
        assertEquals(0f, albumEdgeAlpha(0, 38, 90f), 0f)
        assertEquals(0f, albumEdgeAlpha(50, -10, 90f), 0f)
        assertEquals(0f, headerProgress(20f, 0f), 0f)
        assertEquals(1f, headerProgress(110f, 98f), 0f)
    }
}
