package com.ztrene.planofacil.ui.editor.planta

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.component.StatusPill
import com.ztrene.planofacil.ui.editor.chrome.EditorBottomBar
import com.ztrene.planofacil.ui.editor.chrome.EditorTopBar
import androidx.compose.material3.MaterialTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

@Composable
fun EditorPlantaScreen(
    modifier: Modifier = Modifier,
    projectTitle: String? = null,
    areaSummary: String? = null,
    onHome: () -> Unit = {},
    onSelectMode: (Int) -> Unit = {},
    onSelectTab: (Int) -> Unit = {},
    onAddModule: () -> Unit = {},
    onOpenEditSheet: () -> Unit = {},
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {},
    onCenter: () -> Unit = {}
) {
    val title = projectTitle ?: stringResource(R.string.sample_project_title)
    val area = areaSummary ?: stringResource(R.string.sample_project_area_summary)
    var useMeters by rememberSaveable { mutableStateOf(false) }
    val unitLabel = stringResource(if (useMeters) R.string.unit_m else R.string.unit_cm)
    var snap90 by rememberSaveable { mutableStateOf(true) }
    var showClearances by rememberSaveable { mutableStateOf(true) }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        topBar = {
            EditorTopBar(
                projectTitle = title,
                unitLabel = unitLabel,
                activeModeIndex = 0,
                onHomeClick = onHome,
                onSelectMode = onSelectMode,
                onToggleUnit = { useMeters = !useMeters }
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
                painter = painterResource(id = R.drawable.preview_planta_2d),
                contentDescription = stringResource(R.string.editor_preview_planta_description),
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(onClick = onOpenEditSheet)
                    .padding(horizontal = 12.dp, vertical = 56.dp)
            )

            Row(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = showClearances,
                    onClick = { showClearances = !showClearances },
                    label = { Text(stringResource(if (showClearances) R.string.editor_clearances_on else R.string.editor_clearances_off)) }
                )
                StatusPill(
                    text = area,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                )
            }

            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = CircleShape,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shadowElevation = 2.dp,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 4.dp)
                ) {
                    IconButton(onClick = onUndo) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = stringResource(R.string.editor_undo), tint = MaterialTheme.colorScheme.onSurface)
                    }
                    IconButton(onClick = onRedo) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = stringResource(R.string.editor_redo), tint = MaterialTheme.colorScheme.onSurface)
                    }
                    IconButton(onClick = onCenter) {
                        Icon(Icons.Default.Refresh, contentDescription = stringResource(R.string.editor_center), tint = MaterialTheme.colorScheme.onSurface)
                    }
                    IconButton(onClick = { snap90 = !snap90 }) {
                        Icon(
                            Icons.Default.Lock,
                            contentDescription = stringResource(if (snap90) R.string.editor_snap_on else R.string.editor_snap_off),
                            tint = if (snap90) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                        )
                    }
                }
            }

            FloatingActionButton(
                onClick = onAddModule,
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.editor_add_module))
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, device = "spec:width=411dp,height=915dp,dpi=420")
@Composable
private fun EditorPlantaPreview() {
    PlanoFacilTheme { EditorPlantaScreen() }
}
