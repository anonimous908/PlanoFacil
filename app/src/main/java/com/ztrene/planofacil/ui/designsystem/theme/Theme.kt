package com.ztrene.planofacil.ui.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val PlanoLightColorScheme = lightColorScheme(
    primary = PlanoLightPrimary,
    onPrimary = PlanoLightOnPrimary,
    primaryContainer = PlanoLightPrimaryContainer,
    onPrimaryContainer = PlanoLightOnPrimaryContainer,
    inversePrimary = PlanoLightInversePrimary,
    secondary = PlanoLightSecondary,
    onSecondary = PlanoLightOnSecondary,
    secondaryContainer = PlanoLightSecondaryContainer,
    onSecondaryContainer = PlanoLightOnSecondaryContainer,
    tertiary = PlanoLightTertiary,
    onTertiary = PlanoLightOnTertiary,
    tertiaryContainer = PlanoLightTertiaryContainer,
    onTertiaryContainer = PlanoLightOnTertiaryContainer,
    background = PlanoLightBackground,
    onBackground = PlanoLightOnBackground,
    surface = PlanoLightSurface,
    onSurface = PlanoLightOnSurface,
    surfaceVariant = PlanoLightSurfaceVariant,
    onSurfaceVariant = PlanoLightOnSurfaceVariant,
    surfaceTint = PlanoLightSurfaceTint,
    inverseSurface = PlanoLightInverseSurface,
    inverseOnSurface = PlanoLightInverseOnSurface,
    error = PlanoLightError,
    onError = PlanoLightOnError,
    errorContainer = PlanoLightErrorContainer,
    onErrorContainer = PlanoLightOnErrorContainer,
    outline = PlanoLightOutline,
    outlineVariant = PlanoLightOutlineVariant,
    scrim = PlanoLightScrim,
    surfaceBright = PlanoLightSurfaceBright,
    surfaceDim = PlanoLightSurfaceDim,
    surfaceContainerLowest = PlanoLightSurfaceContainerLowest,
    surfaceContainerLow = PlanoLightSurfaceContainerLow,
    surfaceContainer = PlanoLightSurfaceContainer,
    surfaceContainerHigh = PlanoLightSurfaceContainerHigh,
    surfaceContainerHighest = PlanoLightSurfaceContainerHighest,
    primaryFixed = PlanoLightPrimaryFixed,
    primaryFixedDim = PlanoLightPrimaryFixedDim,
    onPrimaryFixed = PlanoLightOnPrimaryFixed,
    onPrimaryFixedVariant = PlanoLightOnPrimaryFixedVariant,
    secondaryFixed = PlanoLightSecondaryFixed,
    secondaryFixedDim = PlanoLightSecondaryFixedDim,
    onSecondaryFixed = PlanoLightOnSecondaryFixed,
    onSecondaryFixedVariant = PlanoLightOnSecondaryFixedVariant,
    tertiaryFixed = PlanoLightTertiaryFixed,
    tertiaryFixedDim = PlanoLightTertiaryFixedDim,
    onTertiaryFixed = PlanoLightOnTertiaryFixed,
    onTertiaryFixedVariant = PlanoLightOnTertiaryFixedVariant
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
