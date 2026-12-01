package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LeonidaDarkColorScheme = darkColorScheme(
    primary = NeonMagenta,
    onPrimary = TextPrimary,
    primaryContainer = NeonMagentaContainer,
    onPrimaryContainer = TextPrimary,
    secondary = NeonCyan,
    onSecondary = ViceObsidian,
    secondaryContainer = NeonCyanContainer,
    onSecondaryContainer = NeonCyan,
    tertiary = SunsetCoral,
    onTertiary = ViceObsidian,
    tertiaryContainer = SunsetAmberContainer,
    onTertiaryContainer = SunsetGold,
    background = ViceObsidian,
    onBackground = TextPrimary,
    surface = ViceSurface,
    onSurface = TextPrimary,
    surfaceVariant = ViceSurfaceElevated,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLow = ViceSurface,
    surfaceContainer = ViceSurfaceElevated,
    surfaceContainerHigh = ViceSurfaceHighest,
    outline = ViceOutline,
    outlineVariant = ViceOutlineSubtle,
    error = CrimsonAlert,
    onError = TextPrimary,
    errorContainer = CrimsonAlertContainer,
    onErrorContainer = CrimsonAlert
)

val GuiaShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun GuiaGtaViTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LeonidaDarkColorScheme,
        typography = GuiaTypography,
        shapes = GuiaShapes,
        content = content
    )
}
