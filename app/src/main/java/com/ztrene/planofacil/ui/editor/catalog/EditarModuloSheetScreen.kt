package com.ztrene.planofacil.ui.editor.catalog

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.model.DoorOpeningOption
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.editor.chrome.ArchitecturalGridBackground
import com.ztrene.planofacil.ui.editor.chrome.BlendedBlueprintImage

@Composable
internal fun EditarModuloSheetScreen(
    onClose: () -> Unit,
    onDelete: () -> Unit,
    onApply: () -> Unit,
    modifier: Modifier = Modifier,
    moduleName: String = stringResource(R.string.edit_module_default_title),
    initialWidthText: String = "",
    initialDepthText: String = "",
    initialHeightText: String = "",
    initialOpening: DoorOpeningOption = DoorOpeningOption.DEG_90,
    initialDoorFlipped: Boolean = false
) {
    var widthText by rememberSaveable(moduleName, initialWidthText) { mutableStateOf(initialWidthText) }
    var depthText by rememberSaveable(moduleName, initialDepthText) { mutableStateOf(initialDepthText) }
    var heightText by rememberSaveable(moduleName, initialHeightText) { mutableStateOf(initialHeightText) }
    var selectedOpeningName by rememberSaveable(moduleName, initialOpening) { mutableStateOf(initialOpening.name) }
    var doorFlipped by rememberSaveable(moduleName, initialDoorFlipped) { mutableStateOf(initialDoorFlipped) }

    val selectedOpening = DoorOpeningOption.entries.firstOrNull {
        it.name == selectedOpeningName
    } ?: DoorOpeningOption.DEG_90

    val isSliding = selectedOpening == DoorOpeningOption.SLIDING
    val doorSideLabel = stringResource(
        if (doorFlipped) R.string.edit_module_door_right else R.string.edit_module_door_left
    )
    val subtitleText = if (isSliding) {
        stringResource(R.string.edit_module_subtitle)
    } else {
        "${stringResource(R.string.edit_module_subtitle)} · $doorSideLabel"
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .statusBarsPadding()
        ) {
            ArchitecturalGridBackground(modifier = Modifier.fillMaxSize())
            BlendedBlueprintImage(
                drawableRes = R.drawable.preview_planta_2d,
                contentDescription = stringResource(R.string.planta_preview_cd),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            )
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            shadowElevation = 14.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 22.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = moduleName,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = (-0.4).sp
                            ),
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = subtitleText,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .defaultMinSize(minHeight = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable(role = Role.Button, onClick = onDelete)
                                .padding(horizontal = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Delete,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stringResource(R.string.edit_module_delete),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.error
                            )
                        }

                        IconButton(
                            onClick = onClose,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = stringResource(R.string.edit_module_close),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SplitMeasureField(
                        label = stringResource(R.string.edit_module_width),
                        value = widthText,
                        onValueChange = { widthText = it },
                        unit = stringResource(R.string.edit_module_unit_cm),
                        imeAction = ImeAction.Next,
                        modifier = Modifier.weight(1f)
                    )
                    SplitMeasureField(
                        label = stringResource(R.string.edit_module_depth),
                        value = depthText,
                        onValueChange = { depthText = it },
                        unit = stringResource(R.string.edit_module_unit_cm),
                        imeAction = ImeAction.Next,
                        modifier = Modifier.weight(1f)
                    )
                    SplitMeasureField(
                        label = stringResource(R.string.edit_module_height),
                        value = heightText,
                        onValueChange = { heightText = it },
                        unit = stringResource(R.string.edit_module_unit_cm),
                        imeAction = ImeAction.Done,
                        modifier = Modifier.weight(1f)
                    )
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.edit_module_opening_label),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    OpeningPillSelector(
                        selectedOption = selectedOpening,
                        onSelect = { selectedOpeningName = it.name }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    TonalQuickActionButton(
                        label = stringResource(R.string.edit_module_rotate_90),
                        enabled = true,
                        onClick = {},
                        modifier = Modifier.weight(1f)
                    )
                    TonalQuickActionButton(
                        label = if (isSliding) {
                            stringResource(R.string.edit_module_flip_door)
                        } else {
                            doorSideLabel
                        },
                        enabled = !isSliding,
                        onClick = { doorFlipped = !doorFlipped },
                        modifier = Modifier.weight(1f)
                    )
                    TonalQuickActionButton(
                        label = stringResource(R.string.edit_module_duplicate),
                        enabled = true,
                        onClick = {},
                        modifier = Modifier.weight(1f)
                    )
                }

                Button(
                    onClick = onApply,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = CircleShape
                ) {
                    Text(
                        text = stringResource(R.string.edit_module_apply),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun SplitMeasureField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    unit: String,
    imeAction: ImeAction,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(MaterialTheme.colorScheme.surfaceContainerLowest)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    shape = RoundedCornerShape(10.dp)
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(start = 10.dp, end = 6.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                if (value.isEmpty()) {
                    Text(
                        text = stringResource(R.string.new_plan_measure_placeholder),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.outline
                    )
                }
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        imeAction = imeAction
                    ),
                    textStyle = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontFeatureSettings = "tnum"
                    ),
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight()
                    .background(MaterialTheme.colorScheme.outlineVariant)
            )
            Box(
                modifier = Modifier
                    .width(38.dp)
                    .fillMaxHeight()
                    .background(MaterialTheme.colorScheme.surfaceContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = unit,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun OpeningPillSelector(
    selectedOption: DoorOpeningOption,
    onSelect: (DoorOpeningOption) -> Unit,
    modifier: Modifier = Modifier
) {
    val options = listOf(
        DoorOpeningOption.DEG_90 to stringResource(R.string.edit_module_opening_90),
        DoorOpeningOption.DEG_110 to stringResource(R.string.edit_module_opening_110),
        DoorOpeningOption.SLIDING to stringResource(R.string.edit_module_opening_sliding)
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
                shape = CircleShape
            )
            .selectableGroup(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        options.forEachIndexed { index, (option, label) ->
            val isSelected = option == selectedOption
            val showLeftDivider = index > 0 && !isSelected && options[index - 1].first != selectedOption

            if (showLeftDivider) {
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primaryFixed else Color.Transparent
                    )
                    .then(
                        if (isSelected) {
                            Modifier.border(
                                border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
                                shape = CircleShape
                            )
                        } else {
                            Modifier
                        }
                    )
                    .selectable(
                        selected = isSelected,
                        role = Role.RadioButton,
                        onClick = { onSelect(option) }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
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
}

@Composable
private fun TonalQuickActionButton(
    label: String,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .defaultMinSize(minHeight = 48.dp)
            .alpha(if (enabled) 1f else 0.42f),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontSize = 11.5.sp,
                    lineHeight = 14.sp,
                    letterSpacing = (-0.15).sp,
                    fontWeight = FontWeight.SemiBold
                ),
                color = if (enabled) {
                    MaterialTheme.colorScheme.onSurface
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                textAlign = TextAlign.Center,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun EditarModuloSheetScreenPreview() {
    PlanoFacilTheme {
        EditarModuloSheetScreen(
            moduleName = "Refrigerador",
            initialWidthText = "80",
            initialDepthText = "60",
            initialHeightText = "85",
            onClose = {},
            onDelete = {},
            onApply = {}
        )
    }
}
