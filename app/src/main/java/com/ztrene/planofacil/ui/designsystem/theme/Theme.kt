package com.ztrene.planofacil.ui.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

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

/** Acceso centralizado a los tokens extendidos de PlanoFácil. */
internal object PlanoFacilThemeDefaults {
    val extendedColors: PlanoExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalPlanoExtendedColors.current
}

@Composable
internal fun PlanoFacilTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalPlanoExtendedColors provides PlanoLightExtendedColors
    ) {
        MaterialTheme(
            colorScheme = PlanoLightColorScheme,
            content = content
        )
    }
}
