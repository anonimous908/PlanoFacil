package com.ztrene.planofacil.ui.editor.iso3d

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoStatusColors
import com.ztrene.planofacil.ui.editor.chrome.BlendedBlueprintImage
import com.ztrene.planofacil.ui.editor.chrome.EditorBottomAction
import com.ztrene.planofacil.ui.editor.chrome.EditorMode
import com.ztrene.planofacil.ui.editor.chrome.EditorScaffold

@Composable
fun Vista3DScreen(
    modifier: Modifier = Modifier,
    projectTitle: String = stringResource(R.string.editor_default_project),
    projectSubtitle: String = stringResource(R.string.editor_default_subtitle),
    hasCollision: Boolean = true,
    onBack: () -> Unit = {},
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {},
    onSelectMode: (EditorMode) -> Unit = {},
    onOpenCatalog: () -> Unit = {},
    onOpenClearances: () -> Unit = {},
    onInspectCollision: () -> Unit = {},
    onExportPdf: () -> Unit = {}
) {
    val studioBackdrop = PlanoStatusColors.StudioBackdrop

    EditorScaffold(
        selectedMode = EditorMode.VISTA_3D,
        modifier = modifier,
        projectTitle = projectTitle,
        projectSubtitle = projectSubtitle,
        selectedBottomAction = EditorBottomAction.MUROS,
        containerColor = studioBackdrop,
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(studioBackdrop)
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        enabled = hasCollision,
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onInspectCollision
                    ),
                contentAlignment = Alignment.Center
            ) {
                BlendedBlueprintImage(
                    drawableRes = R.drawable.preview_vista_3d,
                    contentDescription = stringResource(R.string.vista3d_preview_cd),
                    modifier = Modifier.fillMaxSize(),
                    boostWhiteKeying = true
                )

                if (hasCollision) {
                    CollisionVolume3DOverlay(modifier = Modifier.fillMaxSize())
                }
            }

            if (hasCollision) {
                Surface(
                    onClick = onInspectCollision,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .defaultMinSize(minHeight = 48.dp),
                    shape = CircleShape,
                    color = PlanoStatusColors.CollisionContainer,
                    border = BorderStroke(1.dp, PlanoStatusColors.CollisionRed),
                    shadowElevation = 3.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Warning,
                            contentDescription = null,
                            tint = PlanoStatusColors.CollisionRed,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = stringResource(R.string.editor_collision_fridge),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = PlanoStatusColors.OnCollisionContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CollisionVolume3DOverlay(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        // Isometric 3D translucent red collision volume over the refrigerator/door swing clash zone
        val cx = size.width * 0.30f
        val cy = size.height * 0.54f
        val dx = size.width * 0.085f
        val dy = size.width * 0.048f
        val h = size.height * 0.135f

        val topTop = Offset(cx, cy - h - dy)
        val topRight = Offset(cx + dx, cy - h)
        val topBottom = Offset(cx, cy - h + dy)
        val topLeft = Offset(cx - dx, cy - h)

        val botRight = Offset(cx + dx, cy)
        val botBottom = Offset(cx, cy + dy)
        val botLeft = Offset(cx - dx, cy)

        val topFace = Path().apply {
            moveTo(topTop.x, topTop.y)
            lineTo(topRight.x, topRight.y)
            lineTo(topBottom.x, topBottom.y)
            lineTo(topLeft.x, topLeft.y)
            close()
        }
        val leftFace = Path().apply {
            moveTo(topLeft.x, topLeft.y)
            lineTo(topBottom.x, topBottom.y)
            lineTo(botBottom.x, botBottom.y)
            lineTo(botLeft.x, botLeft.y)
            close()
        }
        val rightFace = Path().apply {
            moveTo(topBottom.x, topBottom.y)
            lineTo(topRight.x, topRight.y)
            lineTo(botRight.x, botRight.y)
            lineTo(botBottom.x, botBottom.y)
            close()
        }
        val outerSilhouette = Path().apply {
            moveTo(topTop.x, topTop.y)
            lineTo(topRight.x, topRight.y)
            lineTo(botRight.x, botRight.y)
            lineTo(botBottom.x, botBottom.y)
            lineTo(botLeft.x, botLeft.y)
            lineTo(topLeft.x, topLeft.y)
            close()
        }

        drawPath(topFace, color = PlanoStatusColors.CollisionFill)
        drawPath(leftFace, color = PlanoStatusColors.CollisionFill.copy(alpha = 0.36f))
        drawPath(rightFace, color = PlanoStatusColors.CollisionFill.copy(alpha = 0.24f))

        clipPath(outerSilhouette) {
            val step = 10.dp.toPx()
            val minX = cx - dx - h
            val maxX = cx + dx + h
            var hx = minX
            while (hx < maxX) {
                drawLine(
                    color = PlanoStatusColors.CollisionRed.copy(alpha = 0.45f),
                    start = Offset(hx, cy + dy + 8f),
                    end = Offset(hx + h, cy - h - dy - 8f),
                    strokeWidth = 1.2.dp.toPx()
                )
                hx += step
            }
        }

        val borderPx = 2.dp.toPx()
        drawPath(outerSilhouette, color = PlanoStatusColors.CollisionRed, style = Stroke(borderPx))
        drawLine(PlanoStatusColors.CollisionRed, topLeft, topBottom, 1.4.dp.toPx())
        drawLine(PlanoStatusColors.CollisionRed, topRight, topBottom, 1.4.dp.toPx())
        drawLine(PlanoStatusColors.CollisionRed, topBottom, botBottom, 1.4.dp.toPx())
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun Vista3DScreenPreview() {
    PlanoFacilTheme {
        Vista3DScreen()
    }
}
