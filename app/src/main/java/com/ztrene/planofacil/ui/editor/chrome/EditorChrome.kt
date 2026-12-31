package com.ztrene.planofacil.ui.editor.chrome

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.model.EditorMode
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

internal enum class EditorBottomAction {
    WALLS,
    MODULES,
    CLEARANCES,
    EXPORT
}

private val BoostWhiteKeyFilter: ColorFilter = run {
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
}

@Composable
internal fun EditorScaffold(
    selectedMode: EditorMode,
    onBack: () -> Unit,
    onSelectMode: (EditorMode) -> Unit,
    onBottomAction: (EditorBottomAction) -> Unit,
    modifier: Modifier = Modifier,
    projectTitle: String = stringResource(R.string.editor_default_project),
    projectSubtitle: String = stringResource(R.string.editor_default_subtitle),
    selectedBottomAction: EditorBottomAction = EditorBottomAction.WALLS,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLowest,
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {},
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
internal fun EditorTopChrome(
    projectTitle: String,
    projectSubtitle: String,
    selectedMode: EditorMode,
    onBack: () -> Unit,
    onSelectMode: (EditorMode) -> Unit,
    modifier: Modifier = Modifier,
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {}
) {
    val navyBarColor = MaterialTheme.colorScheme.onPrimaryFixed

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
                .background(navyBarColor)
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
                    isSelected = selectedMode == EditorMode.PLAN_2D,
                    onClick = { onSelectMode(EditorMode.PLAN_2D) },
                    modifier = Modifier.weight(1f)
                )
                EditorModeTab(
                    label = stringResource(R.string.editor_mode_alzado),
                    isSelected = selectedMode == EditorMode.ELEVATION_2D,
                    onClick = { onSelectMode(EditorMode.ELEVATION_2D) },
                    modifier = Modifier.weight(1f)
                )
                EditorModeTab(
                    label = stringResource(R.string.editor_mode_3d),
                    isSelected = selectedMode == EditorMode.VIEW_3D,
                    onClick = { onSelectMode(EditorMode.VIEW_3D) },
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
        MaterialTheme.colorScheme.onPrimaryFixed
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
internal fun EditorBottomBar(
    selectedAction: EditorBottomAction,
    onActionClick: (EditorBottomAction) -> Unit,
    modifier: Modifier = Modifier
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
                isSelected = selectedAction == EditorBottomAction.WALLS,
                onClick = { onActionClick(EditorBottomAction.WALLS) },
                modifier = Modifier.weight(1f)
            )
            EditorBottomNavItem(
                label = stringResource(R.string.editor_action_modules),
                icon = Icons.AutoMirrored.Filled.List,
                isSelected = selectedAction == EditorBottomAction.MODULES,
                onClick = { onActionClick(EditorBottomAction.MODULES) },
                modifier = Modifier.weight(1f)
            )
            EditorBottomNavItem(
                label = stringResource(R.string.editor_action_clearances),
                icon = Icons.Filled.Warning,
                isSelected = selectedAction == EditorBottomAction.CLEARANCES,
                onClick = { onActionClick(EditorBottomAction.CLEARANCES) },
                modifier = Modifier.weight(1f)
            )
            EditorBottomNavItem(
                label = stringResource(R.string.editor_action_export),
                icon = Icons.Filled.Share,
                isSelected = selectedAction == EditorBottomAction.EXPORT,
                onClick = { onActionClick(EditorBottomAction.EXPORT) },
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
        MaterialTheme.colorScheme.onPrimaryFixed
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
internal fun ArchitecturalGridBackground(
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(R.drawable.bg_blueprint_grid),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier
    )
}

@Composable
internal fun BlendedBlueprintImage(
    @DrawableRes drawableRes: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    alpha: Float = 1f,
    boostWhiteKeying: Boolean = false
) {
    Image(
        painter = painterResource(drawableRes),
        contentDescription = contentDescription,
        contentScale = ContentScale.Fit,
        alpha = alpha,
        colorFilter = if (boostWhiteKeying) BoostWhiteKeyFilter else null,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun EditorChromePreview() {
    PlanoFacilTheme {
        Column {
            EditorTopChrome(
                projectTitle = "Nuevo plano",
                projectSubtitle = "cm · Piso 1",
                selectedMode = EditorMode.PLAN_2D,
                onBack = {},
                onSelectMode = {}
            )
            EditorBottomBar(
                selectedAction = EditorBottomAction.WALLS,
                onActionClick = {}
            )
        }
    }
}
