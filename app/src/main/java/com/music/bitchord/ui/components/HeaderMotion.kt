package com.music.bitchord.ui.components

/** Smooth, reversible interpolation driven by layout rather than a second animation clock. */
internal fun headerProgress(distance: Float, span: Float): Float {
    if (span <= 0f) return 0f
    val t = (distance / span).coerceIn(0f, 1f)
    return t * t * (3f - 2f * t)
}
