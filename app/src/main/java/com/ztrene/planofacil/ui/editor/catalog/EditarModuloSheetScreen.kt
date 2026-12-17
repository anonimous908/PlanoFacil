package com.ztrene.planofacil.ui.editor.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.component.Eyebrow
import com.ztrene.planofacil.ui.designsystem.component.Hairline
import com.ztrene.planofacil.ui.editor.planta.EditorPlantaScreen
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

private val OpeningOptions = listOf(
    R.string.opening_90,
    R.string.opening_110,
    R.string.opening_sliding
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarModuloSheetScreen(
    modifier: Modifier = Modifier,
    moduleLabel: String? = null,
    initialWidth: String = "80",
    initialDepth: String = "60",
    initialHeight: String = "85",
    onClose: () -> Unit = {},
    onApply: (width: String, depth: String, height: String, openingIndex: Int) -> Unit = { _, _, _, _ -> onClose() },
    onDelete: () -> Unit = onClose,
    onRotate: () -> Unit = {},
    onFlipDoor: () -> Unit = {},
    onDuplicate: () -> Unit = {},
    backgroundContent: @Composable () -> Unit = { EditorPlantaScreen() }
) {
    val moduleLabelText = moduleLabel ?: stringResource(R.string.edit_module_label_default)
    var ancho by rememberSaveable(initialWidth) { mutableStateOf(initialWidth) }
    var fondo by rememberSaveable(initialDepth) { mutableStateOf(initialDepth) }
    var alto by rememberSaveable(initialHeight) { mutableStateOf(initialHeight) }
    var selectedOpening by rememberSaveable { mutableIntStateOf(0) }

    Box(modifier = modifier.fillMaxSize()) {
        backgroundContent()

        ModalBottomSheet(
            onDismissRequest = onClose,
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            dragHandle = { BottomSheetDefaults.DragHandle() }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Eyebrow(text = moduleLabelText)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stringResource(R.string.edit_module_title),
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    TextButton(
                        onClick = onDelete,
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) {
                        Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(stringResource(R.string.edit_module_delete))
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MeasureField(stringResource(R.string.edit_module_width), ancho, { ancho = it.filter(Char::isDigit).take(3) }, Modifier.weight(1f))
                    MeasureField(stringResource(R.string.edit_module_depth), fondo, { fondo = it.filter(Char::isDigit).take(3) }, Modifier.weight(1f))
                    MeasureField(stringResource(R.string.edit_module_height), alto, { alto = it.filter(Char::isDigit).take(3) }, Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(16.dp))
                Eyebrow(text = stringResource(R.string.edit_module_opening_title))
                Spacer(modifier = Modifier.height(8.dp))

                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    OpeningOptions.forEachIndexed { index, labelRes ->
                        SegmentedButton(
                            selected = index == selectedOpening,
                            onClick = { selectedOpening = index },
                            shape = SegmentedButtonDefaults.itemShape(index = index, count = OpeningOptions.size)
                        ) {
                            Text(stringResource(labelRes), maxLines = 1, softWrap = false)
                        }
                    }
                }

                Hairline(modifier = Modifier.padding(vertical = 16.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    QuickActionButton(stringResource(R.string.edit_module_rotate), onRotate, Modifier.weight(1f))
                    QuickActionButton(stringResource(R.string.edit_module_flip_door), onFlipDoor, Modifier.weight(1f))
                    QuickActionButton(stringResource(R.string.edit_module_duplicate), onDuplicate, Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { onApply(ancho, fondo, alto, selectedOpening) },
                    modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(stringResource(R.string.edit_module_apply))
                }
            }
        }
    }
}

@Composable
private fun MeasureField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
        suffix = { Text(stringResource(R.string.unit_cm), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant) },
        singleLine = true,
        textStyle = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Monospace),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = MaterialTheme.shapes.medium,
        modifier = modifier
    )
}

@Composable
private fun QuickActionButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = 44.dp),
        shape = MaterialTheme.shapes.medium,
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        Text(text = label, style = MaterialTheme.typography.labelMedium, textAlign = TextAlign.Center, maxLines = 2)
    }
}

@Preview(showBackground = true, showSystemUi = true, device = "spec:width=411dp,height=915dp,dpi=420")
@Composable
private fun EditarModuloSheetPreview() {
    PlanoFacilTheme { EditarModuloSheetScreen() }
}
