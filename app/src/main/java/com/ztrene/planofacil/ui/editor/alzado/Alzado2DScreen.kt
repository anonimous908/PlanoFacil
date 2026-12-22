package com.ztrene.planofacil.ui.editor.alzado

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoStatusColors
import com.ztrene.planofacil.ui.editor.chrome.ArchitecturalGridBackground
import com.ztrene.planofacil.ui.editor.chrome.EditorBottomAction
import com.ztrene.planofacil.ui.editor.chrome.EditorMode
import com.ztrene.planofacil.ui.editor.chrome.EditorNavyBar
import com.ztrene.planofacil.ui.editor.chrome.EditorScaffold

private enum class ElevationWall {
    NORTH,
    WEST
}

private enum class InspectorProperty {
    WIDTH,
    HEIGHT,
    CLEARANCE
}

private val ElevationWallStroke = PlanoStatusColors.BlueprintWall
private val ElevationDetailStroke = Color(0xFF334155)
private val ElevationCabinetFill = Color(0xFFFFFFFF)
private val ElevationCounterFill = Color(0xFFE2E8F0)
private val ElevationHighlightFill = Color(0xFFDCE1FF)
private val ElevationHighlightStroke = Color(0xFF0037B0)

@Composable
fun Alzado2DScreen(
    modifier: Modifier = Modifier,
    projectTitle: String = stringResource(R.string.editor_default_project),
    projectSubtitle: String = stringResource(R.string.editor_default_subtitle),
    initialWidthCm: Int = 80,
    initialHeightCm: Int = 70,
    onBack: () -> Unit = {},
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {},
    onSelectMode: (EditorMode) -> Unit = {},
    onOpenCatalog: () -> Unit = {},
    onOpenClearances: () -> Unit = {},
    onOpenEditModule: (widthCm: Int, heightCm: Int) -> Unit = { _, _ -> },
    onExportPdf: () -> Unit = {}
) {
    var selectedWall by remember { mutableStateOf(ElevationWall.NORTH) }
    var selectedProperty by remember { mutableStateOf(InspectorProperty.WIDTH) }
    var moduleWidthCm by remember(initialWidthCm) { mutableIntStateOf(initialWidthCm) }
    var moduleHeightCm by remember(initialHeightCm) { mutableIntStateOf(initialHeightCm) }
    var moduleClearanceCm by remember { mutableIntStateOf(55) }

    val activeDimensionText = when (selectedProperty) {
        InspectorProperty.WIDTH, InspectorProperty.HEIGHT -> "$moduleWidthCm × $moduleHeightCm cm"
        InspectorProperty.CLEARANCE -> "$moduleClearanceCm cm"
    }

    EditorScaffold(
        selectedMode = EditorMode.ALZADO_2D,
        modifier = modifier,
        projectTitle = projectTitle,
        projectSubtitle = projectSubtitle,
        selectedBottomAction = EditorBottomAction.MUROS,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        onBack = onBack,
        onUndo = onUndo,
        onRedo = onRedo,
        onSelectMode = onSelectMode,
        onBottomAction = { action ->
            when (action) {
                EditorBottomAction.MUROS -> onSelectMode(EditorMode.PLANTA_2D)
                EditorBottomAction.MODULOS -> onOpenCatalog()
                EditorBottomAction.HOLGURAS -> onOpenClearances()
                EditorBottomAction.EXPORTAR -> onExportPdf()
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                ArchitecturalGridBackground(modifier = Modifier.fillMaxSize())

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            WallChipButton(
                                label = stringResource(R.string.alzado_wall_north),
                                isSelected = selectedWall == ElevationWall.NORTH,
                                onClick = { selectedWall = ElevationWall.NORTH }
                            )
                            WallChipButton(
                                label = stringResource(R.string.alzado_wall_west),
                                isSelected = selectedWall == ElevationWall.WEST,
                                onClick = { selectedWall = ElevationWall.WEST }
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primaryFixedDim)
                        ) {
                            Text(
                                text = stringResource(R.string.alzado_material_pill),
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = EditorNavyBar,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = { onOpenEditModule(moduleWidthCm, moduleHeightCm) }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        HighContrastAlzadoCanvas(
                            wall = selectedWall,
                            widthCm = moduleWidthCm,
                            heightCm = moduleHeightCm,
                            clearanceCm = moduleClearanceCm,
                            contentDescriptionText = stringResource(R.string.alzado_preview_cd),
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 4.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            AlzadoInspectorDock(
                moduleName = stringResource(R.string.alzado_inspector_module),
                quickLabel = stringResource(R.string.alzado_quick_adjust_label),
                editLabel = stringResource(R.string.alzado_open_detail),
                dimensionText = activeDimensionText,
                selectedProperty = selectedProperty,
                onSelectProperty = { selectedProperty = it },
                onOpenDetail = { onOpenEditModule(moduleWidthCm, moduleHeightCm) },
                onDecrement = {
                    when (selectedProperty) {
                        InspectorProperty.WIDTH -> moduleWidthCm = (moduleWidthCm - 5).coerceAtLeast(40)
                        InspectorProperty.HEIGHT -> moduleHeightCm = (moduleHeightCm - 5).coerceAtLeast(40)
                        InspectorProperty.CLEARANCE -> moduleClearanceCm = (moduleClearanceCm - 5).coerceAtLeast(40)
                    }
                },
                onIncrement = {
                    when (selectedProperty) {
                        InspectorProperty.WIDTH -> moduleWidthCm = (moduleWidthCm + 5).coerceAtMost(140)
                        InspectorProperty.HEIGHT -> moduleHeightCm = (moduleHeightCm + 5).coerceAtMost(100)
                        InspectorProperty.CLEARANCE -> moduleClearanceCm = (moduleClearanceCm + 5).coerceAtMost(85)
                    }
                }
            )
        }
    }
}

@Composable
private fun HighContrastAlzadoCanvas(
    wall: ElevationWall,
    widthCm: Int,
    heightCm: Int,
    clearanceCm: Int,
    contentDescriptionText: String,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier.semantics {
            contentDescription = contentDescriptionText
            role = Role.Image
        }
    ) {
        val labelPaint = Paint().apply {
            isAntiAlias = true
            color = ElevationHighlightStroke.toArgb()
            textSize = 11.5.sp.toPx()
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        val subtlePaint = Paint().apply {
            isAntiAlias = true
            color = ElevationWallStroke.toArgb()
            textSize = 10.sp.toPx()
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }

        val leftDimSpace = 44.dp.toPx()
        val topDimSpace = 30.dp.toPx()
        val bottomDimSpace = 26.dp.toPx()
        val rightMargin = 14.dp.toPx()

        val availW = (size.width - leftDimSpace - rightMargin).coerceAtLeast(120f)
        val availH = (size.height - topDimSpace - bottomDimSpace).coerceAtLeast(120f)

        val wallWidthCm = if (wall == ElevationWall.NORTH) 320f else 240f
        val wallHeightCm = 240f
        val pxPerCm = minOf(availW / wallWidthCm, availH / wallHeightCm)

        val drawW = wallWidthCm * pxPerCm
        val drawH = wallHeightCm * pxPerCm
        val originX = leftDimSpace + (availW - drawW) / 2f
        val originY = topDimSpace + (availH - drawH) / 2f
        val floorY = originY + drawH

        val wallStrokePx = 2.2.dp.toPx()
        val detailStrokePx = 1.4.dp.toPx()
        val highlightStrokePx = 2.4.dp.toPx()
        val dimStrokePx = 1.3.dp.toPx()

        // Outer architectural wall frame
        drawRect(
            color = Color(0xFFFDFDFF),
            topLeft = Offset(originX, originY),
            size = Size(drawW, drawH)
        )
        drawRect(
            color = ElevationWallStroke,
            topLeft = Offset(originX, originY),
            size = Size(drawW, drawH),
            style = Stroke(width = wallStrokePx)
        )

        val baseH = 85f * pxPerCm
        val toeKickH = 10f * pxPerCm
        val counterH = 4f * pxPerCm
        val baseTopY = floorY - baseH
        val clearancePx = clearanceCm * pxPerCm
        val upperH = heightCm * pxPerCm
        val upperBottomY = (baseTopY - clearancePx).coerceAtLeast(originY + 34f * pxPerCm)
        val upperTopY = (upperBottomY - upperH).coerceAtLeast(originY + 6f * pxPerCm)
        val actualUpperH = (upperBottomY - upperTopY).coerceAtLeast(24f * pxPerCm)

        if (wall == ElevationWall.NORTH) {
            // Countertop + base cabinets + toe kick
            drawRect(ElevationCounterFill, Offset(originX, baseTopY), Size(drawW, counterH))
            drawRect(ElevationWallStroke, Offset(originX, baseTopY), Size(drawW, counterH), style = Stroke(detailStrokePx))

            val lowerBodyY = baseTopY + counterH
            val lowerBodyH = baseH - counterH - toeKickH
            val baseColumns = listOf(80f, 50f, 76f, 54f, 60f)
            var bx = originX
            baseColumns.forEachIndexed { idx, colCm ->
                val cw = colCm * pxPerCm
                drawRect(ElevationCabinetFill, Offset(bx, lowerBodyY), Size(cw, lowerBodyH))
                drawRect(ElevationWallStroke, Offset(bx, lowerBodyY), Size(cw, lowerBodyH), style = Stroke(detailStrokePx))
                when (idx) {
                    0 -> {
                        // Sink cabinet: double door + faucet
                        drawLine(ElevationDetailStroke, Offset(bx + cw / 2f, lowerBodyY), Offset(bx + cw / 2f, lowerBodyY + lowerBodyH), detailStrokePx)
                        val faucetX = bx + cw * 0.48f
                        val faucetPath = Path().apply {
                            moveTo(faucetX, baseTopY)
                            lineTo(faucetX, baseTopY - 22f * pxPerCm)
                            quadraticTo(faucetX, baseTopY - 30f * pxPerCm, faucetX + 10f * pxPerCm, baseTopY - 28f * pxPerCm)
                            lineTo(faucetX + 12f * pxPerCm, baseTopY - 20f * pxPerCm)
                        }
                        drawPath(faucetPath, ElevationWallStroke, style = Stroke(2f.dp.toPx()))
                        drawLine(ElevationDetailStroke, Offset(bx + cw * 0.36f, lowerBodyY + 12f * pxPerCm), Offset(bx + cw * 0.44f, lowerBodyY + 12f * pxPerCm), 2f.dp.toPx())
                        drawLine(ElevationDetailStroke, Offset(bx + cw * 0.56f, lowerBodyY + 12f * pxPerCm), Offset(bx + cw * 0.64f, lowerBodyY + 12f * pxPerCm), 2f.dp.toPx())
                    }
                    1, 3 -> {
                        // 3-drawer bank
                        val rowH = lowerBodyH / 3f
                        for (r in 1..2) {
                            drawLine(ElevationDetailStroke, Offset(bx, lowerBodyY + rowH * r), Offset(bx + cw, lowerBodyY + rowH * r), detailStrokePx)
                        }
                        for (r in 0..2) {
                            val cy = lowerBodyY + rowH * r + rowH * 0.4f
                            drawLine(ElevationDetailStroke, Offset(bx + cw * 0.35f, cy), Offset(bx + cw * 0.65f, cy), 1.8.dp.toPx())
                        }
                    }
                    2 -> {
                        // Stove + oven window + burners
                        drawRect(Color(0xFFF1F5F9), Offset(bx + cw * 0.14f, lowerBodyY + lowerBodyH * 0.28f), Size(cw * 0.72f, lowerBodyH * 0.52f))
                        drawRect(ElevationWallStroke, Offset(bx + cw * 0.14f, lowerBodyY + lowerBodyH * 0.28f), Size(cw * 0.72f, lowerBodyH * 0.52f), style = Stroke(detailStrokePx))
                        drawLine(ElevationWallStroke, Offset(bx + cw * 0.22f, lowerBodyY + lowerBodyH * 0.20f), Offset(bx + cw * 0.78f, lowerBodyY + lowerBodyH * 0.20f), 2.2.dp.toPx())
                        drawLine(ElevationWallStroke, Offset(bx + cw * 0.12f, baseTopY - 3f * pxPerCm), Offset(bx + cw * 0.88f, baseTopY - 3f * pxPerCm), 2.2.dp.toPx())
                    }
                    else -> {
                        // Single door + pull
                        drawLine(ElevationDetailStroke, Offset(bx + cw * 0.16f, lowerBodyY + 14f * pxPerCm), Offset(bx + cw * 0.16f, lowerBodyY + 34f * pxPerCm), 2f.dp.toPx())
                    }
                }
                bx += cw
            }

            // Toe kick plinth
            drawRect(ElevationCounterFill, Offset(originX, floorY - toeKickH), Size(drawW, toeKickH))
            drawRect(ElevationWallStroke, Offset(originX, floorY - toeKickH), Size(drawW, toeKickH), style = Stroke(detailStrokePx))

            // Highlighted Selected Module: Alacena superior (left upper cabinet, dynamically sized)
            val selectedW = (widthCm.coerceIn(40, 120)) * pxPerCm
            val selectedLeft = originX
            drawRect(ElevationHighlightFill, Offset(selectedLeft, upperTopY), Size(selectedW, actualUpperH))
            drawRect(ElevationHighlightStroke, Offset(selectedLeft, upperTopY), Size(selectedW, actualUpperH), style = Stroke(highlightStrokePx))
            drawLine(ElevationHighlightStroke, Offset(selectedLeft + selectedW / 2f, upperTopY), Offset(selectedLeft + selectedW / 2f, upperBottomY), 1.4.dp.toPx())
            drawLine(ElevationHighlightStroke, Offset(selectedLeft + selectedW * 0.36f, upperBottomY - 12f * pxPerCm), Offset(selectedLeft + selectedW * 0.44f, upperBottomY - 12f * pxPerCm), 2.2.dp.toPx())
            drawLine(ElevationHighlightStroke, Offset(selectedLeft + selectedW * 0.56f, upperBottomY - 12f * pxPerCm), Offset(selectedLeft + selectedW * 0.64f, upperBottomY - 12f * pxPerCm), 2.2.dp.toPx())

            // Neighbor upper cabinet (left of hood)
            val hoodCenterX = originX + (80f + 50f + 38f) * pxPerCm
            val hoodHalfW = 38f * pxPerCm
            val leftGapW = (hoodCenterX - hoodHalfW) - (selectedLeft + selectedW)
            if (leftGapW > 18f * pxPerCm) {
                drawRect(ElevationCabinetFill, Offset(selectedLeft + selectedW, upperTopY), Size(leftGapW, actualUpperH))
                drawRect(ElevationWallStroke, Offset(selectedLeft + selectedW, upperTopY), Size(leftGapW, actualUpperH), style = Stroke(detailStrokePx))
            }

            // Range hood chimney + canopy
            val ductW = 24f * pxPerCm
            val canopyTopY = upperBottomY - 22f * pxPerCm
            drawRect(ElevationCounterFill, Offset(hoodCenterX - ductW / 2f, originY), Size(ductW, (canopyTopY - originY).coerceAtLeast(10f)))
            drawRect(ElevationWallStroke, Offset(hoodCenterX - ductW / 2f, originY), Size(ductW, (canopyTopY - originY).coerceAtLeast(10f)), style = Stroke(detailStrokePx))
            val hoodPath = Path().apply {
                moveTo(hoodCenterX - ductW / 2f, canopyTopY)
                lineTo(hoodCenterX + ductW / 2f, canopyTopY)
                lineTo(hoodCenterX + hoodHalfW, upperBottomY)
                lineTo(hoodCenterX - hoodHalfW, upperBottomY)
                close()
            }
            drawPath(hoodPath, ElevationCabinetFill)
            drawPath(hoodPath, ElevationWallStroke, style = Stroke(detailStrokePx))

            // Right upper cabinet bank
            val rightStartX = hoodCenterX + hoodHalfW
            val rightW = (originX + drawW - rightStartX).coerceAtLeast(0f)
            if (rightW > 16f * pxPerCm) {
                drawRect(ElevationCabinetFill, Offset(rightStartX, upperTopY), Size(rightW, actualUpperH))
                drawRect(ElevationWallStroke, Offset(rightStartX, upperTopY), Size(rightW, actualUpperH), style = Stroke(detailStrokePx))
                drawLine(ElevationDetailStroke, Offset(rightStartX + rightW / 2f, upperTopY), Offset(rightStartX + rightW / 2f, upperBottomY), detailStrokePx)
                drawLine(ElevationDetailStroke, Offset(rightStartX, upperTopY + actualUpperH * 0.55f), Offset(rightStartX + rightW, upperTopY + actualUpperH * 0.55f), 1.dp.toPx())
            }

            // Top live blue dimension callout for selected Alacena Width
            drawHorizontalDimension(
                x1 = selectedLeft,
                x2 = selectedLeft + selectedW,
                y = originY - 12.dp.toPx(),
                label = "$widthCm cm",
                color = ElevationHighlightStroke,
                strokePx = dimStrokePx,
                paint = labelPaint
            )
            // Bottom overall wall width
            drawHorizontalDimension(
                x1 = originX,
                x2 = originX + drawW,
                y = floorY + 15.dp.toPx(),
                label = "320 cm",
                color = ElevationWallStroke,
                strokePx = dimStrokePx,
                paint = subtlePaint
            )
        } else {
            // MURO OESTE: Tall Refrigerator tower (left) + Counter & Alacena superior (right)
            val fridgeW = 80f * pxPerCm
            val fridgeH = 185f * pxPerCm
            val fridgeTopY = floorY - fridgeH
            drawRect(Color(0xFFF8FAFC), Offset(originX, fridgeTopY), Size(fridgeW, fridgeH))
            drawRect(ElevationWallStroke, Offset(originX, fridgeTopY), Size(fridgeW, fridgeH), style = Stroke(wallStrokePx))
            drawLine(ElevationDetailStroke, Offset(originX, fridgeTopY + fridgeH * 0.62f), Offset(originX + fridgeW, fridgeTopY + fridgeH * 0.62f), detailStrokePx)
            drawLine(ElevationDetailStroke, Offset(originX + fridgeW - 10f * pxPerCm, fridgeTopY + 24f * pxPerCm), Offset(originX + fridgeW - 10f * pxPerCm, fridgeTopY + fridgeH * 0.54f), 2.2.dp.toPx())
            drawLine(ElevationDetailStroke, Offset(originX + fridgeW - 10f * pxPerCm, fridgeTopY + fridgeH * 0.68f), Offset(originX + fridgeW - 10f * pxPerCm, fridgeTopY + fridgeH * 0.88f), 2.2.dp.toPx())

            val counterX = originX + fridgeW
            val counterW = drawW - fridgeW
            drawRect(ElevationCounterFill, Offset(counterX, baseTopY), Size(counterW, counterH))
            drawRect(ElevationWallStroke, Offset(counterX, baseTopY), Size(counterW, counterH), style = Stroke(detailStrokePx))

            val lowerBodyY = baseTopY + counterH
            val lowerBodyH = baseH - counterH - toeKickH
            drawRect(ElevationCabinetFill, Offset(counterX, lowerBodyY), Size(counterW, lowerBodyH))
            drawRect(ElevationWallStroke, Offset(counterX, lowerBodyY), Size(counterW, lowerBodyH), style = Stroke(detailStrokePx))
            drawLine(ElevationDetailStroke, Offset(counterX + counterW / 2f, lowerBodyY), Offset(counterX + counterW / 2f, lowerBodyY + lowerBodyH), detailStrokePx)
            drawRect(ElevationCounterFill, Offset(counterX, floorY - toeKickH), Size(counterW, toeKickH))
            drawRect(ElevationWallStroke, Offset(counterX, floorY - toeKickH), Size(counterW, toeKickH), style = Stroke(detailStrokePx))

            val selectedW = (widthCm.coerceIn(40, 140) * pxPerCm).coerceAtMost(counterW)
            val selectedLeft = counterX + (counterW - selectedW) / 2f
            drawRect(ElevationHighlightFill, Offset(selectedLeft, upperTopY), Size(selectedW, actualUpperH))
            drawRect(ElevationHighlightStroke, Offset(selectedLeft, upperTopY), Size(selectedW, actualUpperH), style = Stroke(highlightStrokePx))
            drawLine(ElevationHighlightStroke, Offset(selectedLeft + selectedW / 2f, upperTopY), Offset(selectedLeft + selectedW / 2f, upperBottomY), 1.4.dp.toPx())

            drawHorizontalDimension(
                x1 = selectedLeft,
                x2 = selectedLeft + selectedW,
                y = originY - 12.dp.toPx(),
                label = "$widthCm cm",
                color = ElevationHighlightStroke,
                strokePx = dimStrokePx,
                paint = labelPaint
            )
            drawHorizontalDimension(
                x1 = originX,
                x2 = originX + drawW,
                y = floorY + 15.dp.toPx(),
                label = "240 cm",
                color = ElevationWallStroke,
                strokePx = dimStrokePx,
                paint = subtlePaint
            )
        }

        // Left vertical blue dimension callouts: Upper height, Clearance, Base height
        val dimX = originX - 16.dp.toPx()
        drawVerticalDimension(
            x = dimX,
            y1 = upperTopY,
            y2 = upperBottomY,
            label = "$heightCm",
            color = ElevationHighlightStroke,
            strokePx = dimStrokePx,
            paint = labelPaint
        )
        drawVerticalDimension(
            x = dimX,
            y1 = upperBottomY,
            y2 = baseTopY,
            label = "$clearanceCm",
            color = ElevationHighlightStroke,
            strokePx = dimStrokePx,
            paint = labelPaint
        )
        drawVerticalDimension(
            x = dimX,
            y1 = baseTopY,
            y2 = floorY,
            label = "85",
            color = ElevationWallStroke,
            strokePx = dimStrokePx,
            paint = subtlePaint
        )
    }
}

private fun DrawScope.drawHorizontalDimension(
    x1: Float,
    x2: Float,
    y: Float,
    label: String,
    color: Color,
    strokePx: Float,
    paint: Paint
) {
    val tick = 4.dp.toPx()
    drawLine(color, Offset(x1, y), Offset(x2, y), strokePx)
    drawLine(color, Offset(x1, y - tick), Offset(x1, y + tick), strokePx)
    drawLine(color, Offset(x2, y - tick), Offset(x2, y + tick), strokePx)
    drawContext.canvas.nativeCanvas.drawText(
        label,
        (x1 + x2) / 2f,
        y - 4.dp.toPx(),
        paint
    )
}

private fun DrawScope.drawVerticalDimension(
    x: Float,
    y1: Float,
    y2: Float,
    label: String,
    color: Color,
    strokePx: Float,
    paint: Paint
) {
    val tick = 4.dp.toPx()
    drawLine(color, Offset(x, y1), Offset(x, y2), strokePx)
    drawLine(color, Offset(x - tick, y1), Offset(x + tick, y1), strokePx)
    drawLine(color, Offset(x - tick, y2), Offset(x + tick, y2), strokePx)
    drawContext.canvas.nativeCanvas.drawText(
        label,
        x - 14.dp.toPx(),
        (y1 + y2) / 2f + 4.dp.toPx(),
        paint
    )
}

@Composable
private fun WallChipButton(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bg = if (isSelected) {
        MaterialTheme.colorScheme.primaryFixed
    } else {
        MaterialTheme.colorScheme.surfaceContainerLowest
    }
    val borderColor = if (isSelected) {
        MaterialTheme.colorScheme.primaryFixedDim
    } else {
        MaterialTheme.colorScheme.surfaceContainerHighest
    }
    val textColor = if (isSelected) {
        EditorNavyBar
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Surface(
        onClick = onClick,
        modifier = Modifier
            .defaultMinSize(minHeight = 48.dp)
            .semantics {
                role = Role.Tab
                selected = isSelected
            },
        shape = RoundedCornerShape(10.dp),
        color = bg,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
                ),
                color = textColor,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun AlzadoInspectorDock(
    moduleName: String,
    quickLabel: String,
    editLabel: String,
    dimensionText: String,
    selectedProperty: InspectorProperty,
    onSelectProperty: (InspectorProperty) -> Unit,
    onOpenDetail: () -> Unit,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit
) {
    val decreaseCd = stringResource(R.string.alzado_step_decrease)
    val increaseCd = stringResource(R.string.alzado_step_increase)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shadowElevation = 4.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(1.dp)
                    ) {
                        Text(
                            text = quickLabel,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = moduleName,
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = (-0.15).sp
                                ),
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = dimensionText,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontFeatureSettings = "tnum"
                                ),
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1
                            )
                        }
                    }

                    Surface(
                        onClick = onOpenDetail,
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp),
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryFixed
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = null,
                                tint = EditorNavyBar,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = editLabel,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = EditorNavyBar
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                color = MaterialTheme.colorScheme.surfaceContainer,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(3.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        InspectorPropTab(
                            label = stringResource(R.string.alzado_prop_width),
                            isSelected = selectedProperty == InspectorProperty.WIDTH,
                            onClick = { onSelectProperty(InspectorProperty.WIDTH) },
                            modifier = Modifier.weight(1f)
                        )
                        InspectorPropTab(
                            label = stringResource(R.string.alzado_prop_height),
                            isSelected = selectedProperty == InspectorProperty.HEIGHT,
                            onClick = { onSelectProperty(InspectorProperty.HEIGHT) },
                            modifier = Modifier.weight(1f)
                        )
                        InspectorPropTab(
                            label = stringResource(R.string.alzado_prop_clearance),
                            isSelected = selectedProperty == InspectorProperty.CLEARANCE,
                            onClick = { onSelectProperty(InspectorProperty.CLEARANCE) },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(
                            onClick = onDecrement,
                            modifier = Modifier
                                .size(48.dp)
                                .semantics {
                                    contentDescription = decreaseCd
                                    role = Role.Button
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceContainerHighest)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "−",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        Surface(
                            onClick = onIncrement,
                            modifier = Modifier
                                .size(48.dp)
                                .semantics {
                                    contentDescription = increaseCd
                                    role = Role.Button
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primary
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "+",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InspectorPropTab(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .defaultMinSize(minHeight = 48.dp)
            .semantics {
                role = Role.Tab
                selected = isSelected
            },
        shape = RoundedCornerShape(9.dp),
        color = if (isSelected) MaterialTheme.colorScheme.surfaceContainerLowest else Color.Transparent,
        shadowElevation = if (isSelected) 1.dp else 0.dp
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
                ),
                color = if (isSelected) EditorNavyBar else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun Alzado2DScreenPreview() {
    PlanoFacilTheme {
        Alzado2DScreen()
    }
}
