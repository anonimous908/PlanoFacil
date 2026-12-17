package com.ztrene.planofacil.ui.editor.iso3d

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.FilterChip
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
fun Vista3DScreen(
    modifier: Modifier = Modifier,
    projectTitle: String? = null,
    onHome: () -> Unit = {},
    onSelectMode: (Int) -> Unit = {},
    onSelectTab: (Int) -> Unit = {},
    onRotateLeft: () -> Unit = {},
    onResetCamera: () -> Unit = {},
    onRotateRight: () -> Unit = {}
) {
    val title = projectTitle ?: stringResource(R.string.sample_project_title)
    var useMeters by rememberSaveable { mutableStateOf(false) }
    val unitLabel = stringResource(if (useMeters) R.string.unit_m else R.string.unit_cm)
    var showClearances by rememberSaveable { mutableStateOf(true) }
    var showDimensions by rememberSaveable { mutableStateOf(true) }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            EditorTopBar(
                projectTitle = title,
                unitLabel = unitLabel,
                activeModeIndex = 2,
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
                .background(MaterialTheme.colorScheme.background)
        ) {
            Image(
                painter = painterResource(id = R.drawable.preview_vista_3d),
                contentDescription = stringResource(R.string.editor_preview_3d_description),
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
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
                StatusPill(
                    text = stringResource(R.string.editor_isometric_pill),
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    FilterChip(
                        selected = showClearances,
                        onClick = { showClearances = !showClearances },
                        label = { Text(stringResource(R.string.editor_clearances_chip)) }
                    )
                    FilterChip(
                        selected = showDimensions,
                        onClick = { showDimensions = !showDimensions },
                        label = { Text(stringResource(R.string.editor_dimensions_chip)) }
                    )
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = CircleShape,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shadowElevation = 2.dp,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 6.dp)
                ) {
                    IconButton(onClick = onRotateLeft) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = stringResource(R.string.editor_rotate_left), tint = MaterialTheme.colorScheme.onSurface)
                    }
                    IconButton(onClick = onResetCamera) {
                        Icon(Icons.Default.Refresh, contentDescription = stringResource(R.string.editor_center_camera), tint = MaterialTheme.colorScheme.primary)
                    }
                    IconButton(onClick = onRotateRight) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = stringResource(R.string.editor_rotate_right), tint = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, device = "spec:width=411dp,height=915dp,dpi=420")
@Composable
private fun Vista3DPreview() {
    PlanoFacilTheme { Vista3DScreen() }
}
