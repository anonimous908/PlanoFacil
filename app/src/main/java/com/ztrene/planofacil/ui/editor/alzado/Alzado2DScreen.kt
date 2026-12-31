package com.ztrene.planofacil.ui.editor.alzado

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
import com.ztrene.planofacil.model.EditorMode
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.editor.chrome.ArchitecturalGridBackground
import com.ztrene.planofacil.ui.editor.chrome.BlendedBlueprintImage
import com.ztrene.planofacil.ui.editor.chrome.EditorBottomAction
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

@Composable
internal fun Alzado2DScreen(
    onBack: () -> Unit,
    onSelectMode: (EditorMode) -> Unit,
    onOpenCatalog: () -> Unit,
    onOpenClearances: () -> Unit,
    onOpenEditModule: () -> Unit,
    onExportPdf: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedWallName by rememberSaveable { mutableStateOf(ElevationWall.NORTH.name) }
    var selectedPropertyName by rememberSaveable { mutableStateOf(InspectorProperty.WIDTH.name) }
    var moduleWidthCm by rememberSaveable { mutableIntStateOf(80) }
    var moduleHeightCm by rememberSaveable { mutableIntStateOf(70) }
    var moduleClearanceCm by rememberSaveable { mutableIntStateOf(55) }

    val selectedWall = ElevationWall.entries.firstOrNull {
        it.name == selectedWallName
    } ?: ElevationWall.NORTH
    val selectedProperty = InspectorProperty.entries.firstOrNull {
        it.name == selectedPropertyName
    } ?: InspectorProperty.WIDTH

    val activeDimensionText = when (selectedProperty) {
        InspectorProperty.WIDTH, InspectorProperty.HEIGHT -> "$moduleWidthCm × $moduleHeightCm cm"
        InspectorProperty.CLEARANCE -> "$moduleClearanceCm cm"
    }

    EditorScaffold(
        selectedMode = EditorMode.ELEVATION_2D,
        modifier = modifier,
        selectedBottomAction = EditorBottomAction.WALLS,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        onBack = onBack,
        onSelectMode = onSelectMode,
        onBottomAction = { action ->
            when (action) {
                EditorBottomAction.WALLS -> onSelectMode(EditorMode.PLAN_2D)
                EditorBottomAction.MODULES -> onOpenCatalog()
                EditorBottomAction.CLEARANCES -> onOpenClearances()
                EditorBottomAction.EXPORT -> onExportPdf()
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
                                onClick = { selectedWallName = ElevationWall.NORTH.name }
                            )
                            WallChipButton(
                                label = stringResource(R.string.alzado_wall_west),
                                isSelected = selectedWall == ElevationWall.WEST,
                                onClick = { selectedWallName = ElevationWall.WEST.name }
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primaryFixedDim)
                        ) {
                            Text(
                                text = stringResource(R.string.alzado_material_pill),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryFixed,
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
                                onClick = onOpenEditModule
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        BlendedBlueprintImage(
                            drawableRes = R.drawable.preview_alzado_2d,
                            contentDescription = stringResource(R.string.alzado_preview_cd),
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
                onSelectProperty = { selectedPropertyName = it.name },
                onOpenDetail = onOpenEditModule,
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
private fun WallChipButton(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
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
        MaterialTheme.colorScheme.onPrimaryFixed
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Surface(
        onClick = onClick,
        modifier = modifier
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
                style = MaterialTheme.typography.labelMedium,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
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
    onIncrement: () -> Unit,
    modifier: Modifier = Modifier
) {
    val decreaseCd = stringResource(R.string.alzado_step_decrease)
    val increaseCd = stringResource(R.string.alzado_step_increase)
    val navyColor = MaterialTheme.colorScheme.onPrimaryFixed

    Surface(
        modifier = modifier.fillMaxWidth(),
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
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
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
                                tint = navyColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = editLabel,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = navyColor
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
                style = MaterialTheme.typography.labelMedium,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                color = if (isSelected) {
                    MaterialTheme.colorScheme.onPrimaryFixed
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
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
        Alzado2DScreen(
            onBack = {},
            onSelectMode = {},
            onOpenCatalog = {},
            onOpenClearances = {},
            onOpenEditModule = {},
            onExportPdf = {}
        )
    }
}
