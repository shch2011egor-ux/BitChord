package com.music.bitchord.ui.components

/** Smooth, reversible interpolation driven by layout rather than a second animation clock. */
internal fun headerProgress(distance: Float, span: Float): Float {
    if (span <= 0f) return 0f
    val t = (distance / span).coerceIn(0f, 1f)
    return t * t * (3f - 2f * t)
}

/** Start as the bottom of the artwork enters the bar. Finish as it leaves the window. */
internal fun albumEdgeAlpha(artBottom: Int, scroll: Int, barHeight: Float): Float {
    if (artBottom <= 0 || scroll <= 0) return 0f
    val band = barHeight.coerceAtMost(artBottom.toFloat())
    return headerProgress(band - (artBottom - scroll), band)
}
