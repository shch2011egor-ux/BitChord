package com.music.bitchord.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.music.bitchord.sharedui.resources.Res
import com.music.bitchord.sharedui.resources.unbounded_bold
import org.jetbrains.compose.resources.Font

/** Display type only. Body text and controls keep the listener's selected font. */
@Composable
fun astroHeading(size: TextUnit, leading: TextUnit): TextStyle {
    val bold = Font(Res.font.unbounded_bold, weight = FontWeight.Bold)
    val family = remember(bold) { FontFamily(bold) }
    return MaterialTheme.typography.titleLarge.copy(
        fontFamily = family,
        fontWeight = FontWeight.Bold,
        fontSize = size,
        lineHeight = leading,
        letterSpacing = (-0.4).sp,
    )
}

@Composable
fun AstroWordmark(
    modifier: Modifier = Modifier,
    size: TextUnit = 30.sp,
    color: Color = MaterialTheme.colorScheme.onBackground,
) {
    Text(
        text = "astro",
        modifier = modifier,
        style = astroHeading(size, size * 1.28f),
        color = color,
        maxLines = 1,
        softWrap = false,
    )
}
