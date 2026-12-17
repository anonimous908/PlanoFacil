package com.ztrene.planofacil.ui.editor.alzado

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.component.StatusPill
import com.ztrene.planofacil.ui.editor.chrome.EditorBottomBar
import com.ztrene.planofacil.ui.editor.chrome.EditorTopBar
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

private val WallTabs = listOf("Muro Norte", "Muro Oeste")
private val DimensionTargets = listOf("Ancho", "Alto", "Despeje")

@Composable
fun Alzado2DScreen(
    modifier: Modifier = Modifier,
    projectTitle: String = "Cocina Sra. López",
    selectedModuleTitle: String = "Alacena superior",
    selectedModuleMeasure: String = "80 × 70 cm",
    onHome: () -> Unit = {},
    onSelectMode: (Int) -> Unit = {},
    onSelectTab: (Int) -> Unit = {},
    onDecreaseMeasure: () -> Unit = {},
    onIncreaseMeasure: () -> Unit = {},
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {}
) {
    var unitLabel by rememberSaveable { mutableStateOf("cm") }
    var selectedWallIndex by rememberSaveable { mutableIntStateOf(0) }
    var selectedTargetIndex by rememberSaveable { mutableIntStateOf(0) }
    var melamineMm by rememberSaveable { mutableIntStateOf(18) }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        topBar = {
            EditorTopBar(
                projectTitle = projectTitle,
                unitLabel = unitLabel,
                activeModeIndex = 1,
                onHomeClick = onHome,
                onSelectMode = onSelectMode,
                onToggleUnit = { unitLabel = if (unitLabel == "cm") "m" else "cm" }
            )
        },
        bottomBar = {
            EditorBottomBar(activeTabIndex = 0, onSelectTab = onSelectTab)
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.surfaceContainerLowest)
        ) {
            Image(
                painter = painterResource(id = R.drawable.preview_alzado_2d),
                contentDescription = "Vista previa de Alzado 2D",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 12.dp, end = 12.dp, top = 56.dp, bottom = 128.dp)
            )

            Row(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    WallTabs.forEachIndexed { index, label ->
                        FilterChip(
                            selected = index == selectedWallIndex,
                            onClick = { selectedWallIndex = index },
                            label = { Text(label) }
                        )
                    }
                }
                StatusPill(
                    text = "Melamina $melamineMm mm",
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    onClick = { melamineMm = if (melamineMm == 18) 15 else 18 }
                )
            }

            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.large,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shadowElevation = 2.dp,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = selectedModuleTitle,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(text = selectedModuleMeasure, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                        IconButton(onClick = onUndo, modifier = Modifier.size(36.dp)) {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Deshacer", tint = MaterialTheme.colorScheme.onSurface)
                        }
                        IconButton(onClick = onRedo, modifier = Modifier.size(36.dp)) {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Rehacer", tint = MaterialTheme.colorScheme.onSurface)
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            DimensionTargets.forEachIndexed { index, label ->
                                FilterChip(
                                    selected = index == selectedTargetIndex,
                                    onClick = { selectedTargetIndex = index },
                                    label = { Text(label) }
                                )
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            StepButton("−", "Disminuir medida", MaterialTheme.colorScheme.surfaceContainer, MaterialTheme.colorScheme.onSurface, onDecreaseMeasure)
                            StepButton("+", "Aumentar medida", MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onPrimary, onIncreaseMeasure)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StepButton(
    symbol: String,
    description: String,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.small,
        color = containerColor,
        border = if (containerColor == MaterialTheme.colorScheme.primary) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .size(38.dp)
            .semantics { contentDescription = description }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text = symbol, style = MaterialTheme.typography.titleMedium, color = contentColor)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, device = "spec:width=411dp,height=915dp,dpi=420")
@Composable
private fun Alzado2DPreview() {
    PlanoFacilTheme { Alzado2DScreen() }
}
