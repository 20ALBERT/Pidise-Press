package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = PidiseNavy,
    onPrimary = PureWhite,
    primaryContainer = PidiseNavySoft,
    onPrimaryContainer = PureWhite,
    secondary = PidiseGold,
    onSecondary = PureWhite,
    secondaryContainer = PidiseGoldContainer,
    onSecondaryContainer = PidiseGoldOnContainer,
    tertiary = PidiseNavySurface,
    onTertiary = PureWhite,
    background = PaperIvory,
    onBackground = InkPrimary,
    surface = PureWhite,
    onSurface = InkPrimary,
    surfaceVariant = SlateMist,
    onSurfaceVariant = InkSecondary,
    surfaceContainerLowest = PureWhite,
    surfaceContainerLow = PaperIvory,
    surfaceContainer = SlateMist,
    surfaceContainerHigh = Color(0xFFE9EEF5),
    surfaceContainerHighest = Color(0xFFDFE6F0),
    outline = SlateDivider,
    outlineVariant = SlateBorder,
)

private val DarkColorScheme = darkColorScheme(
    primary = PidiseGoldLight,
    onPrimary = PidiseNavyDeep,
    primaryContainer = PidiseNavySurface,
    onPrimaryContainer = DarkInkPrimary,
    secondary = PidiseGoldLight,
    onSecondary = PidiseNavyDeep,
    secondaryContainer = DarkGoldContainer,
    onSecondaryContainer = PidiseGoldLight,
    tertiary = PidiseNavySoft,
    onTertiary = DarkInkPrimary,
    background = DarkCanvas,
    onBackground = DarkInkPrimary,
    surface = DarkSurface,
    onSurface = DarkInkPrimary,
    surfaceVariant = DarkSurfaceElevated,
    onSurfaceVariant = DarkInkSecondary,
    surfaceContainerLowest = DarkCanvas,
    surfaceContainerLow = DarkSurface,
    surfaceContainer = DarkSurfaceElevated,
    surfaceContainerHigh = Color(0xFF1D3459),
    surfaceContainerHighest = Color(0xFF243F6A),
    outline = DarkBorder,
    outlineVariant = DarkBorder,
)

val PidiseShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun PidisePressTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = PidiseShapes,
        content = content,
    )
}
