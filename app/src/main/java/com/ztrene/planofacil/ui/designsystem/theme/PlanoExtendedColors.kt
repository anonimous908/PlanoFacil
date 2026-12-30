package com.ztrene.planofacil.ui.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Tokens semánticos complementarios a Material 3.
 * Se proveen mediante [LocalPlanoExtendedColors] desde [PlanoFacilTheme].
 */
@Immutable
internal data class PlanoExtendedColors(
    val success: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val whatsAppBrand: Color,
    val collision: Color,
    val collisionContainer: Color,
    val onCollisionContainer: Color
)

internal val PlanoLightExtendedColors = PlanoExtendedColors(
    success = Color(0xFF15803D),
    successContainer = Color(0xFFE8F7EE),
    onSuccessContainer = Color(0xFF14532D),
    whatsAppBrand = Color(0xFF15803D),
    collision = Color(0xFFDC2626),
    collisionContainer = Color(0xFFFEE2E2),
    onCollisionContainer = Color(0xFF991B1B)
)

internal val LocalPlanoExtendedColors = staticCompositionLocalOf { PlanoLightExtendedColors }
