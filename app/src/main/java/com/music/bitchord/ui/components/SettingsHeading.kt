package com.music.bitchord.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.music.bitchord.ui.theme.astroHeading

@Stable
internal class SettingsHeadingState {
    var progress by mutableFloatStateOf(0f)
}

internal val LocalSettingsHeading = staticCompositionLocalOf<SettingsHeadingState?> { null }

@Composable
internal fun LargeSettingsHeading(text: String) {
    val state = LocalSettingsHeading.current
    val rest = with(LocalDensity.current) { topBarContentPadding().toPx() }
    val start = if (LocalLayoutDirection.current == LayoutDirection.Rtl) 1f else 0f
    // Measure the unscaled box so changing the layer cannot feed back into the scroll position.
    Box(Modifier.onGloballyPositioned { bounds ->
        state?.progress = headerProgress(rest - bounds.positionInRoot().y, bounds.size.height.toFloat())
    }) {
        Text(
            text = text,
            style = astroHeading(32.sp, 41.sp),
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 16.dp)
                .semantics { heading() }
                .graphicsLayer {
                    val progress = state?.progress ?: 0f
                    transformOrigin = TransformOrigin(start, 0.5f)
                    scaleX = 1f - 0.14f * progress
                    scaleY = scaleX
                    alpha = 1f - progress
                },
        )
    }
}
