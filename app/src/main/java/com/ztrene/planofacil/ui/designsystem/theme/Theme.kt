package com.ztrene.planofacil.ui.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PlanoLightColorScheme = lightColorScheme(
    primary = PlanoBlue,
    onPrimary = Color.White,
    primaryContainer = PlanoBlueSoft,
    onPrimaryContainer = PlanoBlueDark,
    inversePrimary = PlanoInversePrimary,
    secondary = PlanoSteel,
    onSecondary = Color.White,
    secondaryContainer = PlanoSecondaryContainer,
    onSecondaryContainer = PlanoInk,
    tertiary = PlanoTeal,
    onTertiary = Color.White,
    tertiaryContainer = PlanoTealSoft,
    onTertiaryContainer = PlanoTealDark,
    background = PlanoBackground,
    onBackground = PlanoInk,
    surface = PlanoSurface,
    onSurface = PlanoInk,
    surfaceVariant = PlanoSurfaceVariant,
    onSurfaceVariant = PlanoInkMuted,
    surfaceTint = PlanoBlue,
    surfaceBright = PlanoSurface,
    surfaceDim = PlanoSurfaceDim,
    surfaceContainerLowest = PlanoSurface,
    surfaceContainerLow = PlanoSurfaceContainerLow,
    surfaceContainer = PlanoSurfaceContainer,
    surfaceContainerHigh = PlanoSurfaceContainerHigh,
    surfaceContainerHighest = PlanoSurfaceContainerHighest,
    outline = PlanoOutline,
    outlineVariant = PlanoBorder,
    inverseSurface = PlanoWall,
    inverseOnSurface = PlanoInverseOnSurface,
    error = PlanoClashRed,
    onError = Color.White,
    errorContainer = PlanoClashRedSoft,
    onErrorContainer = PlanoOnErrorContainer,
    scrim = Color.Black
)

@Composable
fun PlanoFacilTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PlanoLightColorScheme,
        shapes = PlanoShapes,
        typography = Typography,
        content = content
    )
}
