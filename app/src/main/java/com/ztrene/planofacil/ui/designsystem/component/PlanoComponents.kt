package com.ztrene.planofacil.ui.designsystem.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.ui.designsystem.theme.PlanoStatusColors

enum class RoomThumbType {
    KITCHEN_L,
    BEDROOM_3X3,
    CLOSET_WALKIN,
    BATH_FULL,
    KITCHEN_LINEAR,
    HOUSE_2F,
    STUDY_HOME
}

/**
 * Miniatura arquitectónica 2D vectorial unificada en Canvas.
 * Dibuja cuadrícula técnica suave, muros en gris pizarra oscuro, cotas en azul primario
 * y mobiliario CAD fiel al tipo de habitación.
 */
@Composable
fun RoomPlanThumbnail2D(
    roomType: RoomThumbType,
    modifier: Modifier = Modifier
) {
    val primaryBlue = MaterialTheme.colorScheme.primary
    val primaryTint = MaterialTheme.colorScheme.primaryFixed
    val softFill = MaterialTheme.colorScheme.surfaceContainerLow
    val wallColor = PlanoStatusColors.BlueprintWall
    val furnitureStroke = Color(0xFF334155)
    val minorGrid = PlanoStatusColors.BlueprintGridMinor
    val majorGrid = PlanoStatusColors.BlueprintGridMajor
    val clearanceTint = Color(0x3315803D)

    Canvas(
        modifier = modifier.background(Color.White)
    ) {
        val w = size.width
        val h = size.height
        val u = minOf(w, h) / 100f

        // 1. Cuadrícula arquitectónica suave
        val minorStep = 8f * u
        var gx = minorStep
        var col = 1
        while (gx < w) {
            drawLine(
                color = if (col % 3 == 0) majorGrid else minorGrid,
                start = Offset(gx, 0f),
                end = Offset(gx, h),
                strokeWidth = 0.7f * u
            )
            gx += minorStep
            col++
        }
        var gy = minorStep
        var row = 1
        while (gy < h) {
            drawLine(
                color = if (row % 3 == 0) majorGrid else minorGrid,
                start = Offset(0f, gy),
                end = Offset(w, gy),
                strokeWidth = 0.7f * u
            )
            gy += minorStep
            row++
        }

        // Coordenadas normalizadas centradas sobre un cuadrado de 100x100 unidades
        val ox = (w - 100f * u) / 2f
        val oy = (h - 100f * u) / 2f
        fun pt(nx: Float, ny: Float) = Offset(ox + nx * u, oy + ny * u)
        fun sz(nw: Float, nh: Float) = Size(nw * u, nh * u)

        val wallStroke = Stroke(width = 3.2f * u, cap = StrokeCap.Square, join = StrokeJoin.Miter)
        val thinStroke = Stroke(width = 1.25f * u, cap = StrokeCap.Round, join = StrokeJoin.Round)
        val dashedEffect = PathEffect.dashPathEffect(floatArrayOf(2.6f * u, 2.2f * u))
        val dashedStroke = Stroke(width = 1.1f * u, pathEffect = dashedEffect)

        fun drawDimHorizontal(x1: Float, x2: Float, y: Float) {
            drawLine(primaryBlue, pt(x1, y), pt(x2, y), strokeWidth = 1.1f * u)
            drawLine(primaryBlue, pt(x1, y - 2.4f), pt(x1, y + 2.4f), strokeWidth = 1.1f * u)
            drawLine(primaryBlue, pt(x2, y - 2.4f), pt(x2, y + 2.4f), strokeWidth = 1.1f * u)
        }

        fun drawDimVertical(x: Float, y1: Float, y2: Float) {
            drawLine(primaryBlue, pt(x, y1), pt(x, y2), strokeWidth = 1.1f * u)
            drawLine(primaryBlue, pt(x - 2.4f, y1), pt(x + 2.4f, y1), strokeWidth = 1.1f * u)
            drawLine(primaryBlue, pt(x - 2.4f, y2), pt(x + 2.4f, y2), strokeWidth = 1.1f * u)
        }

        fun drawDoorArc(
            hingeX: Float,
            hingeY: Float,
            leafEndX: Float,
            leafEndY: Float,
            arcRectLeft: Float,
            arcRectTop: Float,
            arcDiameter: Float,
            startAngle: Float,
            sweepAngle: Float
        ) {
            drawLine(primaryBlue, pt(hingeX, hingeY), pt(leafEndX, leafEndY), strokeWidth = 1.8f * u)
            drawArc(
                color = primaryBlue.copy(alpha = 0.72f),
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = false,
                topLeft = pt(arcRectLeft, arcRectTop),
                size = sz(arcDiameter, arcDiameter),
                style = dashedStroke
            )
        }

        when (roomType) {
            RoomThumbType.KITCHEN_L -> {
                drawDimHorizontal(16f, 86f, 9f)
                drawDimVertical(9f, 16f, 86f)

                val roomPath = Path().apply {
                    moveTo(ox + 16f * u, oy + 16f * u)
                    lineTo(ox + 86f * u, oy + 16f * u)
                    lineTo(ox + 86f * u, oy + 54f * u)
                    lineTo(ox + 58f * u, oy + 54f * u)
                    lineTo(ox + 58f * u, oy + 86f * u)
                    lineTo(ox + 16f * u, oy + 86f * u)
                    close()
                }
                drawPath(roomPath, color = Color.White)

                // Cubierta en L (muro superior + izquierdo)
                drawRect(softFill, topLeft = pt(18f, 18f), size = sz(44f, 15f))
                drawRect(furnitureStroke, topLeft = pt(18f, 18f), size = sz(44f, 15f), style = thinStroke)
                drawRect(softFill, topLeft = pt(18f, 33f), size = sz(15f, 36f))
                drawRect(furnitureStroke, topLeft = pt(18f, 33f), size = sz(15f, 36f), style = thinStroke)

                // Estufa 4 quemadores en cubierta superior
                drawRect(Color.White, topLeft = pt(39f, 20f), size = sz(16f, 11f))
                drawRect(furnitureStroke, topLeft = pt(39f, 20f), size = sz(16f, 11f), style = thinStroke)
                listOf(Offset(43.5f, 23.2f), Offset(50.5f, 23.2f), Offset(43.5f, 28f), Offset(50.5f, 28f)).forEach { c ->
                    drawCircle(furnitureStroke, radius = 1.9f * u, center = pt(c.x, c.y), style = thinStroke)
                }

                // Tarja doble en cubierta izquierda
                drawRect(primaryTint, topLeft = pt(20.5f, 40f), size = sz(10f, 16f))
                drawRect(furnitureStroke, topLeft = pt(20.5f, 40f), size = sz(10f, 16f), style = thinStroke)
                drawLine(furnitureStroke, pt(20.5f, 48f), pt(30.5f, 48f), strokeWidth = 1.1f * u)

                // Refrigerador abajo a la izquierda
                drawRect(primaryTint, topLeft = pt(18f, 70f), size = sz(16f, 14f))
                drawRect(furnitureStroke, topLeft = pt(18f, 70f), size = sz(16f, 14f), style = thinStroke)

                // Zona libre central
                drawRect(clearanceTint, topLeft = pt(37f, 38f), size = sz(16f, 26f))

                // Muros principales con vano de puerta superior derecho
                val walls = Path().apply {
                    moveTo(ox + 64f * u, oy + 16f * u)
                    lineTo(ox + 16f * u, oy + 16f * u)
                    lineTo(ox + 16f * u, oy + 86f * u)
                    lineTo(ox + 58f * u, oy + 86f * u)
                    lineTo(ox + 58f * u, oy + 54f * u)
                    lineTo(ox + 86f * u, oy + 54f * u)
                    lineTo(ox + 86f * u, oy + 16f * u)
                    lineTo(ox + 80f * u, oy + 16f * u)
                }
                drawPath(walls, color = wallColor, style = wallStroke)

                // Puerta abatible
                drawDoorArc(
                    hingeX = 64f, hingeY = 16f,
                    leafEndX = 64f, leafEndY = 32f,
                    arcRectLeft = 48f, arcRectTop = 0f, arcDiameter = 32f,
                    startAngle = 0f, sweepAngle = 90f
                )
            }

            RoomThumbType.BEDROOM_3X3 -> {
                drawDimHorizontal(16f, 86f, 9f)
                drawDimVertical(9f, 16f, 84f)

                drawRect(Color.White, topLeft = pt(16f, 16f), size = sz(70f, 68f))

                // Cama matrimonial centrada al muro superior
                drawRoundRect(
                    color = softFill,
                    topLeft = pt(31f, 19f),
                    size = sz(34f, 40f),
                    cornerRadius = CornerRadius(2.5f * u, 2.5f * u)
                )
                drawRoundRect(
                    color = furnitureStroke,
                    topLeft = pt(31f, 19f),
                    size = sz(34f, 40f),
                    cornerRadius = CornerRadius(2.5f * u, 2.5f * u),
                    style = thinStroke
                )
                // Cabecera
                drawRect(wallColor, topLeft = pt(31f, 19f), size = sz(34f, 3.8f))
                // Dos almohadas
                drawRoundRect(
                    color = primaryTint,
                    topLeft = pt(34f, 25f),
                    size = sz(12.5f, 7.5f),
                    cornerRadius = CornerRadius(1.8f * u, 1.8f * u)
                )
                drawRoundRect(
                    color = primaryBlue,
                    topLeft = pt(34f, 25f),
                    size = sz(12.5f, 7.5f),
                    cornerRadius = CornerRadius(1.8f * u, 1.8f * u),
                    style = thinStroke
                )
                drawRoundRect(
                    color = primaryTint,
                    topLeft = pt(49.5f, 25f),
                    size = sz(12.5f, 7.5f),
                    cornerRadius = CornerRadius(1.8f * u, 1.8f * u)
                )
                drawRoundRect(
                    color = primaryBlue,
                    topLeft = pt(49.5f, 25f),
                    size = sz(12.5f, 7.5f),
                    cornerRadius = CornerRadius(1.8f * u, 1.8f * u),
                    style = thinStroke
                )
                // Pliegue de edredón
                drawLine(furnitureStroke, pt(31f, 39f), pt(65f, 39f), strokeWidth = 1.2f * u)
                drawLine(furnitureStroke.copy(alpha = 0.45f), pt(31f, 43.5f), pt(65f, 43.5f), strokeWidth = 1f * u)

                // Dos burós laterales
                drawRect(softFill, topLeft = pt(19f, 20f), size = sz(9.5f, 10f))
                drawRect(furnitureStroke, topLeft = pt(19f, 20f), size = sz(9.5f, 10f), style = thinStroke)
                drawRect(softFill, topLeft = pt(67.5f, 20f), size = sz(9.5f, 10f))
                drawRect(furnitureStroke, topLeft = pt(67.5f, 20f), size = sz(9.5f, 10f), style = thinStroke)

                // Clóset empotrado en muro derecho
                drawRect(primaryTint.copy(alpha = 0.55f), topLeft = pt(73f, 35f), size = sz(11f, 44f))
                drawRect(furnitureStroke, topLeft = pt(73f, 35f), size = sz(11f, 44f), style = thinStroke)
                drawLine(furnitureStroke, pt(78.5f, 37f), pt(78.5f, 77f), strokeWidth = 1f * u, pathEffect = dashedEffect)
                drawLine(furnitureStroke, pt(73f, 57f), pt(84f, 57f), strokeWidth = 1.1f * u)

                // Muros con vano de puerta abajo a la izquierda
                val walls = Path().apply {
                    moveTo(ox + 21f * u, oy + 84f * u)
                    lineTo(ox + 16f * u, oy + 84f * u)
                    lineTo(ox + 16f * u, oy + 16f * u)
                    lineTo(ox + 86f * u, oy + 16f * u)
                    lineTo(ox + 86f * u, oy + 84f * u)
                    lineTo(ox + 38f * u, oy + 84f * u)
                }
                drawPath(walls, color = wallColor, style = wallStroke)

                // Puerta abatible inferior izquierda
                drawDoorArc(
                    hingeX = 21f, hingeY = 84f,
                    leafEndX = 21f, leafEndY = 67f,
                    arcRectLeft = 4f, arcRectTop = 67f, arcDiameter = 34f,
                    startAngle = 270f, sweepAngle = 90f
                )
            }

            RoomThumbType.CLOSET_WALKIN -> {
                drawDimHorizontal(16f, 86f, 9f)
                drawDimVertical(9f, 18f, 84f)

                drawRect(Color.White, topLeft = pt(16f, 18f), size = sz(70f, 66f))

                // Anaqueles y barra en U (izquierda, superior y derecha)
                drawRect(softFill, topLeft = pt(18f, 20f), size = sz(15f, 58f))
                drawRect(furnitureStroke, topLeft = pt(18f, 20f), size = sz(15f, 58f), style = thinStroke)
                drawRect(softFill, topLeft = pt(69f, 20f), size = sz(15f, 58f))
                drawRect(furnitureStroke, topLeft = pt(69f, 20f), size = sz(15f, 58f), style = thinStroke)
                drawRect(primaryTint.copy(alpha = 0.7f), topLeft = pt(33f, 20f), size = sz(36f, 14f))
                drawRect(furnitureStroke, topLeft = pt(33f, 20f), size = sz(36f, 14f), style = thinStroke)

                // Barras colgadoras y divisiones de repisas
                drawLine(primaryBlue, pt(25.5f, 23f), pt(25.5f, 75f), strokeWidth = 1.1f * u, pathEffect = dashedEffect)
                drawLine(primaryBlue, pt(76.5f, 23f), pt(76.5f, 75f), strokeWidth = 1.1f * u, pathEffect = dashedEffect)
                listOf(36f, 50f, 64f).forEach { y ->
                    drawLine(furnitureStroke, pt(18f, y), pt(33f, y), strokeWidth = 1f * u)
                    drawLine(furnitureStroke, pt(69f, y), pt(84f, y), strokeWidth = 1f * u)
                }
                listOf(45f, 57f).forEach { x ->
                    drawLine(furnitureStroke, pt(x, 20f), pt(x, 34f), strokeWidth = 1f * u)
                }

                // Banca central tipo isla
                drawRoundRect(
                    color = primaryTint,
                    topLeft = pt(41f, 45f),
                    size = sz(20f, 16f),
                    cornerRadius = CornerRadius(2.2f * u, 2.2f * u)
                )
                drawRoundRect(
                    color = primaryBlue,
                    topLeft = pt(41f, 45f),
                    size = sz(20f, 16f),
                    cornerRadius = CornerRadius(2.2f * u, 2.2f * u),
                    style = thinStroke
                )

                // Muros con vano inferior centrado
                val walls = Path().apply {
                    moveTo(ox + 42f * u, oy + 84f * u)
                    lineTo(ox + 16f * u, oy + 84f * u)
                    lineTo(ox + 16f * u, oy + 18f * u)
                    lineTo(ox + 86f * u, oy + 18f * u)
                    lineTo(ox + 86f * u, oy + 84f * u)
                    lineTo(ox + 60f * u, oy + 84f * u)
                }
                drawPath(walls, color = wallColor, style = wallStroke)

                drawDoorArc(
                    hingeX = 42f, hingeY = 84f,
                    leafEndX = 42f, leafEndY = 66f,
                    arcRectLeft = 24f, arcRectTop = 66f, arcDiameter = 36f,
                    startAngle = 270f, sweepAngle = 90f
                )
            }

            RoomThumbType.BATH_FULL -> {
                drawDimHorizontal(18f, 84f, 9f)
                drawDimVertical(10f, 18f, 84f)

                drawRect(Color.White, topLeft = pt(18f, 18f), size = sz(66f, 66f))

                // Regadera superior izquierda con drenaje y cancel
                drawRect(primaryTint.copy(alpha = 0.65f), topLeft = pt(20f, 20f), size = sz(32f, 28f))
                drawRect(furnitureStroke, topLeft = pt(20f, 20f), size = sz(32f, 28f), style = thinStroke)
                drawLine(furnitureStroke.copy(alpha = 0.4f), pt(20f, 20f), pt(52f, 48f), strokeWidth = 0.9f * u)
                drawLine(furnitureStroke.copy(alpha = 0.4f), pt(52f, 20f), pt(20f, 48f), strokeWidth = 0.9f * u)
                drawCircle(primaryBlue, radius = 2.4f * u, center = pt(36f, 34f), style = thinStroke)

                // Inodoro WC superior derecho
                drawRect(softFill, topLeft = pt(63f, 20f), size = sz(17f, 7f))
                drawRect(furnitureStroke, topLeft = pt(63f, 20f), size = sz(17f, 7f), style = thinStroke)
                drawOval(
                    color = primaryTint,
                    topLeft = pt(65f, 27f),
                    size = sz(13f, 17f)
                )
                drawOval(
                    color = furnitureStroke,
                    topLeft = pt(65f, 27f),
                    size = sz(13f, 17f),
                    style = thinStroke
                )

                // Mueble lavabo inferior derecho
                drawRect(softFill, topLeft = pt(56f, 58f), size = sz(26f, 24f))
                drawRect(furnitureStroke, topLeft = pt(56f, 58f), size = sz(26f, 24f), style = thinStroke)
                drawOval(
                    color = Color.White,
                    topLeft = pt(61f, 63f),
                    size = sz(15f, 14f)
                )
                drawOval(
                    color = primaryBlue,
                    topLeft = pt(61f, 63f),
                    size = sz(15f, 14f),
                    style = thinStroke
                )
                drawCircle(primaryBlue, radius = 1.4f * u, center = pt(78f, 70f))

                // Muros con vano inferior izquierdo
                val walls = Path().apply {
                    moveTo(ox + 22f * u, oy + 84f * u)
                    lineTo(ox + 18f * u, oy + 84f * u)
                    lineTo(ox + 18f * u, oy + 18f * u)
                    lineTo(ox + 84f * u, oy + 18f * u)
                    lineTo(ox + 84f * u, oy + 84f * u)
                    lineTo(ox + 39f * u, oy + 84f * u)
                }
                drawPath(walls, color = wallColor, style = wallStroke)

                drawDoorArc(
                    hingeX = 22f, hingeY = 84f,
                    leafEndX = 22f, leafEndY = 67f,
                    arcRectLeft = 5f, arcRectTop = 67f, arcDiameter = 34f,
                    startAngle = 270f, sweepAngle = 90f
                )
            }

            RoomThumbType.KITCHEN_LINEAR -> {
                drawDimHorizontal(14f, 88f, 14f)
                drawDimVertical(8f, 22f, 78f)

                drawRect(Color.White, topLeft = pt(14f, 22f), size = sz(74f, 56f))

                // Corrida lineal de gabinetes en muro superior
                drawRect(softFill, topLeft = pt(16f, 24f), size = sz(70f, 17f))
                drawRect(furnitureStroke, topLeft = pt(16f, 24f), size = sz(70f, 17f), style = thinStroke)
                // Refrigerador izq
                drawRect(primaryTint, topLeft = pt(16f, 24f), size = sz(16f, 17f))
                drawRect(furnitureStroke, topLeft = pt(16f, 24f), size = sz(16f, 17f), style = thinStroke)
                // Tarja centro
                drawRect(primaryTint, topLeft = pt(39f, 26.5f), size = sz(16f, 12f))
                drawRect(furnitureStroke, topLeft = pt(39f, 26.5f), size = sz(16f, 12f), style = thinStroke)
                // Estufa 4 quemadores der
                drawRect(Color.White, topLeft = pt(63f, 26.5f), size = sz(16f, 12f))
                drawRect(furnitureStroke, topLeft = pt(63f, 26.5f), size = sz(16f, 12f), style = thinStroke)
                listOf(Offset(67.5f, 30f), Offset(74.5f, 30f), Offset(67.5f, 35f), Offset(74.5f, 35f)).forEach { c ->
                    drawCircle(furnitureStroke, radius = 1.8f * u, center = pt(c.x, c.y), style = thinStroke)
                }

                // Pasillo / barra libre inferior
                drawRect(clearanceTint, topLeft = pt(26f, 48f), size = sz(48f, 18f))
                drawRect(primaryBlue.copy(alpha = 0.5f), topLeft = pt(26f, 48f), size = sz(48f, 18f), style = dashedStroke)

                // Muros con vano inferior izquierdo
                val walls = Path().apply {
                    moveTo(ox + 18f * u, oy + 78f * u)
                    lineTo(ox + 14f * u, oy + 78f * u)
                    lineTo(ox + 14f * u, oy + 22f * u)
                    lineTo(ox + 88f * u, oy + 22f * u)
                    lineTo(ox + 88f * u, oy + 78f * u)
                    lineTo(ox + 35f * u, oy + 78f * u)
                }
                drawPath(walls, color = wallColor, style = wallStroke)

                drawDoorArc(
                    hingeX = 18f, hingeY = 78f,
                    leafEndX = 18f, leafEndY = 61f,
                    arcRectLeft = 1f, arcRectTop = 61f, arcDiameter = 34f,
                    startAngle = 270f, sweepAngle = 90f
                )
            }

            RoomThumbType.HOUSE_2F -> {
                drawDimHorizontal(14f, 88f, 9f)
                drawDimVertical(8f, 16f, 86f)

                drawRect(Color.White, topLeft = pt(14f, 16f), size = sz(74f, 70f))

                // Sala superior izquierda (sofá en L + mesa)
                drawRect(primaryTint, topLeft = pt(18f, 20f), size = sz(24f, 7f))
                drawRect(furnitureStroke, topLeft = pt(18f, 20f), size = sz(24f, 7f), style = thinStroke)
                drawRect(primaryTint, topLeft = pt(18f, 27f), size = sz(7f, 14f))
                drawRect(furnitureStroke, topLeft = pt(18f, 27f), size = sz(7f, 14f), style = thinStroke)
                drawRect(softFill, topLeft = pt(29f, 31f), size = sz(11f, 8f))
                drawRect(furnitureStroke, topLeft = pt(29f, 31f), size = sz(11f, 8f), style = thinStroke)

                // Núcleo de escaleras superior derecho
                drawRect(softFill, topLeft = pt(56f, 18f), size = sz(30f, 24f))
                drawRect(furnitureStroke, topLeft = pt(56f, 18f), size = sz(30f, 24f), style = thinStroke)
                for (i in 1..6) {
                    val sx = 56f + i * 4.2f
                    drawLine(furnitureStroke, pt(sx, 18f), pt(sx, 42f), strokeWidth = 1f * u)
                }
                drawLine(primaryBlue, pt(60f, 30f), pt(82f, 30f), strokeWidth = 1.6f * u)
                drawLine(primaryBlue, pt(78f, 26.5f), pt(82f, 30f), strokeWidth = 1.6f * u)
                drawLine(primaryBlue, pt(78f, 33.5f), pt(82f, 30f), strokeWidth = 1.6f * u)

                // Comedor inferior izquierdo
                drawRect(softFill, topLeft = pt(22f, 58f), size = sz(20f, 14f))
                drawRect(furnitureStroke, topLeft = pt(22f, 58f), size = sz(20f, 14f), style = thinStroke)
                listOf(Offset(26f, 54f), Offset(36f, 54f), Offset(26f, 74f), Offset(36f, 74f)).forEach { p ->
                    drawRect(primaryTint, topLeft = pt(p.x, p.y), size = sz(5f, 3f))
                }

                // Recámara inferior derecha
                drawRect(primaryTint.copy(alpha = 0.7f), topLeft = pt(60f, 56f), size = sz(22f, 24f))
                drawRect(furnitureStroke, topLeft = pt(60f, 56f), size = sz(22f, 24f), style = thinStroke)
                drawRect(Color.White, topLeft = pt(62f, 58f), size = sz(8f, 5f))
                drawRect(Color.White, topLeft = pt(72f, 58f), size = sz(8f, 5f))

                // Muros interiores divisorios
                drawLine(wallColor, pt(54f, 16f), pt(54f, 44f), strokeWidth = 2.2f * u)
                drawLine(wallColor, pt(54f, 56f), pt(54f, 86f), strokeWidth = 2.2f * u)
                drawLine(wallColor, pt(14f, 48f), pt(42f, 48f), strokeWidth = 2.2f * u)
                drawLine(wallColor, pt(54f, 48f), pt(88f, 48f), strokeWidth = 2.2f * u)

                // Perímetro exterior con puerta principal inferior
                val outerWalls = Path().apply {
                    moveTo(ox + 42f * u, oy + 86f * u)
                    lineTo(ox + 14f * u, oy + 86f * u)
                    lineTo(ox + 14f * u, oy + 16f * u)
                    lineTo(ox + 88f * u, oy + 16f * u)
                    lineTo(ox + 88f * u, oy + 86f * u)
                    lineTo(ox + 56f * u, oy + 86f * u)
                }
                drawPath(outerWalls, color = wallColor, style = wallStroke)

                drawDoorArc(
                    hingeX = 42f, hingeY = 86f,
                    leafEndX = 42f, leafEndY = 72f,
                    arcRectLeft = 28f, arcRectTop = 72f, arcDiameter = 28f,
                    startAngle = 270f, sweepAngle = 90f
                )
            }

            RoomThumbType.STUDY_HOME -> {
                drawDimHorizontal(16f, 86f, 9f)
                drawDimVertical(9f, 16f, 84f)

                drawRect(Color.White, topLeft = pt(16f, 16f), size = sz(70f, 68f))

                // Escritorio amplio bajo ventana superior
                drawRect(primaryTint, topLeft = pt(22f, 20f), size = sz(42f, 16f))
                drawRect(furnitureStroke, topLeft = pt(22f, 20f), size = sz(42f, 16f), style = thinStroke)
                // Monitor + teclado
                drawRect(wallColor, topLeft = pt(35f, 22.5f), size = sz(16f, 2.8f))
                drawRect(Color.White, topLeft = pt(37f, 28f), size = sz(12f, 4.5f))
                drawRect(furnitureStroke, topLeft = pt(37f, 28f), size = sz(12f, 4.5f), style = thinStroke)

                // Silla de oficina giratoria
                drawCircle(softFill, radius = 7.5f * u, center = pt(43f, 46f))
                drawCircle(primaryBlue, radius = 7.5f * u, center = pt(43f, 46f), style = thinStroke)
                drawArc(
                    color = wallColor,
                    startAngle = 25f,
                    sweepAngle = 130f,
                    useCenter = false,
                    topLeft = pt(34.5f, 38.5f),
                    size = sz(17f, 17f),
                    style = Stroke(width = 2.2f * u, cap = StrokeCap.Round)
                )

                // Librero en muro derecho
                drawRect(softFill, topLeft = pt(72f, 24f), size = sz(12f, 52f))
                drawRect(furnitureStroke, topLeft = pt(72f, 24f), size = sz(12f, 52f), style = thinStroke)
                listOf(37f, 50f, 63f).forEach { y ->
                    drawLine(furnitureStroke, pt(72f, y), pt(84f, y), strokeWidth = 1.1f * u)
                }

                // Muros con vano inferior izquierdo
                val walls = Path().apply {
                    moveTo(ox + 21f * u, oy + 84f * u)
                    lineTo(ox + 16f * u, oy + 84f * u)
                    lineTo(ox + 16f * u, oy + 16f * u)
                    lineTo(ox + 86f * u, oy + 16f * u)
                    lineTo(ox + 86f * u, oy + 84f * u)
                    lineTo(ox + 38f * u, oy + 84f * u)
                }
                drawPath(walls, color = wallColor, style = wallStroke)

                // Ventana técnica en muro superior
                drawLine(primaryBlue, pt(28f, 16f), pt(58f, 16f), strokeWidth = 3.2f * u)

                drawDoorArc(
                    hingeX = 21f, hingeY = 84f,
                    leafEndX = 21f, leafEndY = 67f,
                    arcRectLeft = 4f, arcRectTop = 67f, arcDiameter = 34f,
                    startAngle = 270f, sweepAngle = 90f
                )
            }
        }
    }
}

@Composable
fun ScreenHeader(
    title: String,
    modifier: Modifier = Modifier,
    eyebrow: String? = null,
    trailing: (@Composable RowScope.() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            if (!eyebrow.isNullOrBlank()) {
                Text(
                    text = eyebrow.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
            }
            Text(
                text = title,
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.5).sp
                ),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.semantics { heading() }
            )
        }
        if (trailing != null) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                content = trailing
            )
        }
    }
}

@Composable
fun Eyebrow(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    style: TextStyle = MaterialTheme.typography.labelMedium
) {
    Text(
        text = text.uppercase(),
        style = style,
        color = color,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier
    )
}

@Composable
fun Hairline(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.surfaceContainerHigh
) {
    HorizontalDivider(
        modifier = modifier,
        thickness = 1.dp,
        color = color
    )
}

@Composable
fun PlanoCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    val border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceContainerHigh)
    val shape = MaterialTheme.shapes.large

    if (onClick != null) {
        Surface(
            onClick = onClick,
            modifier = modifier,
            shape = shape,
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            border = border
        ) {
            Column(modifier = Modifier.padding(contentPadding), content = content)
        }
    } else {
        Surface(
            modifier = modifier,
            shape = shape,
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            border = border
        ) {
            Column(modifier = Modifier.padding(contentPadding), content = content)
        }
    }
}

@Composable
fun StatusPill(
    text: String,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    border: BorderStroke? = BorderStroke(1.dp, contentColor.copy(alpha = 0.22f)),
    onClick: (() -> Unit)? = null
) {
    val pillContent: @Composable () -> Unit = {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(14.dp)
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }

    if (onClick != null) {
        Surface(
            onClick = onClick,
            modifier = modifier,
            shape = MaterialTheme.shapes.extraSmall,
            color = containerColor,
            contentColor = contentColor,
            border = border,
            content = pillContent
        )
    } else {
        Surface(
            modifier = modifier,
            shape = MaterialTheme.shapes.extraSmall,
            color = containerColor,
            contentColor = contentColor,
            border = border,
            content = pillContent
        )
    }
}

@Composable
fun NavigationLabel(
    text: String,
    fontWeight: FontWeight = FontWeight.SemiBold
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium.copy(
            fontFamily = FontFamily.SansSerif,
            fontWeight = fontWeight,
            letterSpacing = 0.sp
        ),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}
