package com.ztrene.planofacil.ui.editor.chrome

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoStatusColors
import kotlin.math.roundToInt

enum class EditorMode {
    PLANTA_2D,
    ALZADO_2D,
    VISTA_3D
}

enum class EditorBottomAction {
    MUROS,
    MODULOS,
    HOLGURAS,
    EXPORTAR
}

internal val EditorNavyBar = PlanoStatusColors.NavyBar

@Composable
fun EditorScaffold(
    selectedMode: EditorMode,
    modifier: Modifier = Modifier,
    projectTitle: String = stringResource(R.string.editor_default_project),
    projectSubtitle: String = stringResource(R.string.editor_default_subtitle),
    selectedBottomAction: EditorBottomAction = EditorBottomAction.MUROS,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLowest,
    onBack: () -> Unit = {},
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {},
    onSelectMode: (EditorMode) -> Unit = {},
    onBottomAction: (EditorBottomAction) -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = modifier,
        containerColor = containerColor,
        topBar = {
            EditorTopChrome(
                projectTitle = projectTitle,
                projectSubtitle = projectSubtitle,
                selectedMode = selectedMode,
                onBack = onBack,
                onUndo = onUndo,
                onRedo = onRedo,
                onSelectMode = onSelectMode
            )
        },
        bottomBar = {
            EditorBottomBar(
                selectedAction = selectedBottomAction,
                onActionClick = onBottomAction
            )
        },
        content = content
    )
}

@Composable
fun EditorTopChrome(
    projectTitle: String,
    projectSubtitle: String,
    selectedMode: EditorMode,
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {},
    onSelectMode: (EditorMode) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 58.dp)
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.editor_back_projects),
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = projectTitle,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.25).sp,
                        lineHeight = 20.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = projectSubtitle,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Medium,
                        lineHeight = 14.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(
                onClick = onUndo,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = stringResource(R.string.editor_undo),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(
                onClick = onRedo,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = stringResource(R.string.editor_redo),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(EditorNavyBar)
                .padding(horizontal = 10.dp, vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(2.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                EditorModeTab(
                    label = stringResource(R.string.editor_mode_planta),
                    isSelected = selectedMode == EditorMode.PLANTA_2D,
                    onClick = { onSelectMode(EditorMode.PLANTA_2D) },
                    modifier = Modifier.weight(1f)
                )
                EditorModeTab(
                    label = stringResource(R.string.editor_mode_alzado),
                    isSelected = selectedMode == EditorMode.ALZADO_2D,
                    onClick = { onSelectMode(EditorMode.ALZADO_2D) },
                    modifier = Modifier.weight(1f)
                )
                EditorModeTab(
                    label = stringResource(R.string.editor_mode_3d),
                    isSelected = selectedMode == EditorMode.VISTA_3D,
                    onClick = { onSelectMode(EditorMode.VISTA_3D) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun EditorModeTab(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = if (isSelected) {
        MaterialTheme.colorScheme.surfaceContainerLowest
    } else {
        Color.Transparent
    }
    val contentColor = if (isSelected) {
        EditorNavyBar
    } else {
        MaterialTheme.colorScheme.primaryFixedDim
    }

    Surface(
        onClick = onClick,
        modifier = modifier
            .defaultMinSize(minHeight = 48.dp)
            .semantics {
                role = Role.Tab
                selected = isSelected
            },
        shape = RoundedCornerShape(12.dp),
        color = containerColor,
        contentColor = contentColor
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 12.5.sp,
                    letterSpacing = (-0.2).sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
                ),
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun EditorBottomBar(
    selectedAction: EditorBottomAction,
    modifier: Modifier = Modifier,
    onActionClick: (EditorBottomAction) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .navigationBarsPadding()
    ) {
        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.surfaceContainerHigh
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 6.dp, end = 6.dp, top = 6.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            EditorBottomNavItem(
                label = stringResource(R.string.editor_action_walls),
                icon = Icons.Filled.Edit,
                isSelected = selectedAction == EditorBottomAction.MUROS,
                onClick = { onActionClick(EditorBottomAction.MUROS) },
                modifier = Modifier.weight(1f)
            )
            EditorBottomNavItem(
                label = stringResource(R.string.editor_action_modules),
                icon = Icons.AutoMirrored.Filled.List,
                isSelected = selectedAction == EditorBottomAction.MODULOS,
                onClick = { onActionClick(EditorBottomAction.MODULOS) },
                modifier = Modifier.weight(1f)
            )
            EditorBottomNavItem(
                label = stringResource(R.string.editor_action_clearances),
                icon = Icons.Filled.Warning,
                isSelected = selectedAction == EditorBottomAction.HOLGURAS,
                onClick = { onActionClick(EditorBottomAction.HOLGURAS) },
                modifier = Modifier.weight(1f)
            )
            EditorBottomNavItem(
                label = stringResource(R.string.editor_action_export),
                icon = Icons.Filled.Share,
                isSelected = selectedAction == EditorBottomAction.EXPORTAR,
                onClick = { onActionClick(EditorBottomAction.EXPORTAR) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun EditorBottomNavItem(
    label: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val indicatorColor = if (isSelected) {
        MaterialTheme.colorScheme.primaryFixed
    } else {
        Color.Transparent
    }
    val iconTint = if (isSelected) {
        EditorNavyBar
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }
    val labelColor = if (isSelected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Column(
        modifier = modifier
            .defaultMinSize(minHeight = 64.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(role = Role.Tab, onClick = onClick)
            .padding(vertical = 4.dp)
            .semantics { selected = isSelected },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically)
    ) {
        Box(
            modifier = Modifier
                .width(64.dp)
                .height(32.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(indicatorColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(22.dp)
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.sp
            ),
            color = labelColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun ArchitecturalGridBackground(
    modifier: Modifier = Modifier
) {
    val baseColor = MaterialTheme.colorScheme.surfaceContainerLowest
    val minorColor = PlanoStatusColors.BlueprintGridMinor
    val majorColor = PlanoStatusColors.BlueprintGridMajor

    Canvas(modifier = modifier.background(baseColor)) {
        val minorStep = 20.dp.toPx()
        val majorStep = 100.dp.toPx()
        val strokePx = 0.75.dp.toPx()

        var x = 0f
        while (x <= size.width) {
            drawLine(
                color = minorColor,
                start = Offset(x, 0f),
                end = Offset(x, size.height),
                strokeWidth = strokePx
            )
            x += minorStep
        }
        var y = 0f
        while (y <= size.height) {
            drawLine(
                color = minorColor,
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = strokePx
            )
            y += minorStep
        }

        var mx = 0f
        while (mx <= size.width) {
            drawLine(
                color = majorColor,
                start = Offset(mx, 0f),
                end = Offset(mx, size.height),
                strokeWidth = strokePx
            )
            mx += majorStep
        }
        var my = 0f
        while (my <= size.height) {
            drawLine(
                color = majorColor,
                start = Offset(0f, my),
                end = Offset(size.width, my),
                strokeWidth = strokePx
            )
            my += majorStep
        }
    }
}

@Composable
fun BlendedBlueprintImage(
    @DrawableRes drawableRes: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    alpha: Float = 1f,
    boostWhiteKeying: Boolean = false
) {
    val bitmap = ImageBitmap.imageResource(id = drawableRes)
    val whiteKeyFilter = remember(boostWhiteKeying) {
        if (boostWhiteKeying) {
            val scale = 1.1664f
            val offset = -10.8f
            ColorFilter.colorMatrix(
                ColorMatrix(
                    floatArrayOf(
                        scale, 0f, 0f, 0f, offset,
                        0f, scale, 0f, 0f, offset,
                        0f, 0f, scale, 0f, offset,
                        0f, 0f, 0f, 1f, 0f
                    )
                )
            )
        } else {
            null
        }
    }
    Canvas(
        modifier = modifier.semantics {
            if (contentDescription != null) {
                this.contentDescription = contentDescription
                this.role = Role.Image
            }
        }
    ) {
        val srcW = bitmap.width.toFloat().coerceAtLeast(1f)
        val srcH = bitmap.height.toFloat().coerceAtLeast(1f)
        val scale = minOf(size.width / srcW, size.height / srcH)
        val dstW = (srcW * scale).roundToInt().coerceAtLeast(1)
        val dstH = (srcH * scale).roundToInt().coerceAtLeast(1)
        val offsetX = ((size.width - dstW) / 2f).roundToInt()
        val offsetY = ((size.height - dstH) / 2f).roundToInt()
        drawImage(
            image = bitmap,
            dstOffset = IntOffset(offsetX, offsetY),
            dstSize = IntSize(dstW, dstH),
            alpha = alpha,
            colorFilter = whiteKeyFilter,
            blendMode = BlendMode.Multiply,
            filterQuality = FilterQuality.High
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EditorChromePreview() {
    PlanoFacilTheme {
        Column {
            EditorTopChrome(
                projectTitle = "Cocina Sra. López",
                projectSubtitle = "cm · Piso 1",
                selectedMode = EditorMode.PLANTA_2D
            )
            EditorBottomBar(selectedAction = EditorBottomAction.MUROS)
        }
    }
}
