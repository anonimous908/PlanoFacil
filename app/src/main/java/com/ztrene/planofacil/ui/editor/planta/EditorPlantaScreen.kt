package com.ztrene.planofacil.ui.editor.planta

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoStatusColors
import com.ztrene.planofacil.ui.editor.chrome.ArchitecturalGridBackground
import com.ztrene.planofacil.ui.editor.chrome.BlendedBlueprintImage
import com.ztrene.planofacil.ui.editor.chrome.EditorBottomAction
import com.ztrene.planofacil.ui.editor.chrome.EditorMode
import com.ztrene.planofacil.ui.editor.chrome.EditorNavyBar
import com.ztrene.planofacil.ui.editor.chrome.EditorScaffold

private val ClearanceFill = PlanoStatusColors.WhatsAppGreen.copy(alpha = 0.15f)
private val ClearanceStroke = PlanoStatusColors.WhatsAppGreen
private val ClearancePillBg = PlanoStatusColors.SuccessContainer

@Composable
fun EditorPlantaScreen(
    modifier: Modifier = Modifier,
    projectTitle: String = stringResource(R.string.editor_default_project),
    projectSubtitle: String = stringResource(R.string.editor_default_subtitle),
    metricsLabel: String = stringResource(R.string.planta_metrics_default),
    showClearances: Boolean = false,
    hasCollision: Boolean = true,
    onBack: () -> Unit = {},
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {},
    onSelectMode: (EditorMode) -> Unit = {},
    onOpenCatalog: () -> Unit = {},
    onToggleClearances: () -> Unit = {},
    onInspectCollision: () -> Unit = {},
    onOpenEditModule: () -> Unit = {},
    onExportPdf: () -> Unit = {}
) {
    val activeBottomAction = if (showClearances) {
        EditorBottomAction.HOLGURAS
    } else {
        EditorBottomAction.MUROS
    }

    EditorScaffold(
        selectedMode = EditorMode.PLANTA_2D,
        modifier = modifier,
        projectTitle = projectTitle,
        projectSubtitle = projectSubtitle,
        selectedBottomAction = activeBottomAction,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        onBack = onBack,
        onUndo = onUndo,
        onRedo = onRedo,
        onSelectMode = onSelectMode,
        onBottomAction = { action ->
            when (action) {
                EditorBottomAction.MUROS -> if (showClearances) onToggleClearances()
                EditorBottomAction.MODULOS -> onOpenCatalog()
                EditorBottomAction.HOLGURAS -> onToggleClearances()
                EditorBottomAction.EXPORTAR -> onExportPdf()
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            ArchitecturalGridBackground(modifier = Modifier.fillMaxSize())

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primaryFixedDim),
                    shadowElevation = 2.dp
                ) {
                    Text(
                        text = metricsLabel,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontFeatureSettings = "tnum"
                        ),
                        color = EditorNavyBar,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                    )
                }

                if (hasCollision) {
                    Surface(
                        onClick = onInspectCollision,
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp),
                        shape = CircleShape,
                        color = PlanoStatusColors.CollisionContainer,
                        border = BorderStroke(1.dp, PlanoStatusColors.CollisionRed),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Warning,
                                contentDescription = null,
                                tint = PlanoStatusColors.CollisionRed,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = stringResource(R.string.editor_collision_fridge),
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = PlanoStatusColors.OnCollisionContainer
                            )
                        }
                    }
                } else if (showClearances) {
                    Surface(
                        shape = CircleShape,
                        color = ClearancePillBg
                    ) {
                        Text(
                            text = stringResource(R.string.planta_clearances_active),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = ClearanceStroke,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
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
                            onClick = if (hasCollision) onInspectCollision else onOpenEditModule
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    BlendedBlueprintImage(
                        drawableRes = R.drawable.preview_planta_2d,
                        contentDescription = stringResource(R.string.planta_preview_cd),
                        modifier = Modifier.fillMaxSize()
                    )

                    if (showClearances || hasCollision) {
                        PlantaOverlayCanvas(
                            showClearances = showClearances,
                            showCollision = hasCollision,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PlantaOverlayCanvas(
    showClearances: Boolean,
    showCollision: Boolean,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)

        if (showClearances) {
            val boxW = size.width * 0.24f
            val boxH = size.height * 0.26f
            val left = size.width * 0.35f
            val top = size.height * 0.37f

            drawRoundRect(
                color = ClearanceFill,
                topLeft = Offset(left, top),
                size = Size(boxW, boxH),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
            )
            drawRoundRect(
                color = ClearanceStroke,
                topLeft = Offset(left, top),
                size = Size(boxW, boxH),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
                style = Stroke(width = 1.8.dp.toPx(), pathEffect = dash)
            )
        }

        if (showCollision) {
            val clashLeft = size.width * 0.23f
            val clashTop = size.height * 0.59f
            val clashW = size.width * 0.19f
            val clashH = size.height * 0.12f
            val corner = CornerRadius(4.dp.toPx(), 4.dp.toPx())

            drawRoundRect(
                color = PlanoStatusColors.CollisionFill,
                topLeft = Offset(clashLeft, clashTop),
                size = Size(clashW, clashH),
                cornerRadius = corner
            )
            clipRect(clashLeft, clashTop, clashLeft + clashW, clashTop + clashH) {
                val step = 10.dp.toPx()
                var hx = clashLeft - clashH
                while (hx < clashLeft + clashW) {
                    drawLine(
                        color = PlanoStatusColors.CollisionRed.copy(alpha = 0.55f),
                        start = Offset(hx, clashTop + clashH),
                        end = Offset(hx + clashH, clashTop),
                        strokeWidth = 1.2.dp.toPx()
                    )
                    hx += step
                }
            }
            drawRoundRect(
                color = PlanoStatusColors.CollisionRed,
                topLeft = Offset(clashLeft, clashTop),
                size = Size(clashW, clashH),
                cornerRadius = corner,
                style = Stroke(width = 2.dp.toPx())
            )
            drawArc(
                color = PlanoStatusColors.CollisionRed,
                startAngle = -90f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = Offset(clashLeft + clashW * 0.25f, clashTop - clashH * 0.2f),
                size = Size(clashW * 0.95f, clashH * 1.15f),
                style = Stroke(width = 1.8.dp.toPx(), pathEffect = dash)
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun EditorPlantaScreenPreview() {
    PlanoFacilTheme {
        EditorPlantaScreen()
    }
}
