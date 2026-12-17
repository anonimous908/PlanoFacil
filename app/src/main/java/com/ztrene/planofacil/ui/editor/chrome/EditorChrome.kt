package com.ztrene.planofacil.ui.editor.chrome

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.ui.designsystem.component.Hairline
import com.ztrene.planofacil.ui.designsystem.component.NavigationLabel
import com.ztrene.planofacil.ui.designsystem.component.StatusPill

private val EditorModes = listOf("Planta 2D", "Alzado 2D", "Vista 3D")

private data class EditorTabItem(val label: String, val selectedIcon: ImageVector, val unselectedIcon: ImageVector)

private val EditorTabs = listOf(
    EditorTabItem("Muros", Icons.Filled.Edit, Icons.Outlined.Edit),
    EditorTabItem("Módulos", Icons.AutoMirrored.Filled.List, Icons.AutoMirrored.Outlined.List),
    EditorTabItem("Holguras", Icons.Filled.Warning, Icons.Outlined.Warning),
    EditorTabItem("Exportar", Icons.Filled.Share, Icons.Outlined.Share)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditorTopBar(
    projectTitle: String,
    unitLabel: String,
    activeModeIndex: Int,
    modifier: Modifier = Modifier,
    floorLabel: String = "Piso 1",
    onHomeClick: () -> Unit = {},
    onSelectMode: (Int) -> Unit = {},
    onToggleUnit: (() -> Unit)? = null
) {
    Column(modifier = modifier.background(MaterialTheme.colorScheme.surface)) {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface),
            navigationIcon = {
                IconButton(onClick = onHomeClick) {
                    Icon(Icons.Outlined.Home, contentDescription = "Ir a Proyectos", tint = MaterialTheme.colorScheme.onSurface)
                }
            },
            title = {
                Text(
                    text = projectTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            actions = {
                StatusPill(
                    text = "$unitLabel · $floorLabel",
                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    onClick = onToggleUnit,
                    modifier = Modifier.padding(end = 12.dp)
                )
            }
        )

        SingleChoiceSegmentedButtonRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, bottom = 10.dp)
        ) {
            EditorModes.forEachIndexed { index, label ->
                SegmentedButton(
                    selected = index == activeModeIndex,
                    onClick = { onSelectMode(index) },
                    shape = SegmentedButtonDefaults.itemShape(index = index, count = EditorModes.size)
                ) {
                    Text(label, style = MaterialTheme.typography.labelLarge, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
                }
            }
        }
        Hairline()
    }
}

@Composable
fun EditorBottomBar(
    activeTabIndex: Int,
    modifier: Modifier = Modifier,
    onSelectTab: (Int) -> Unit = {},
    showAlertDot: Boolean = false
) {
    val itemColors = NavigationBarItemDefaults.colors(
        selectedIconColor = MaterialTheme.colorScheme.primary,
        selectedTextColor = MaterialTheme.colorScheme.primary,
        indicatorColor = MaterialTheme.colorScheme.primaryFixed,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
    )

    Column(modifier = modifier) {
        Hairline()
        NavigationBar(containerColor = MaterialTheme.colorScheme.surface, tonalElevation = 0.dp) {
            EditorTabs.forEachIndexed { index, tab ->
                val selected = activeTabIndex == index
                NavigationBarItem(
                    selected = selected,
                    onClick = { onSelectTab(index) },
                    icon = {
                        Box {
                            Icon(if (selected) tab.selectedIcon else tab.unselectedIcon, contentDescription = null)
                            if (index == 2 && showAlertDot) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .offset(x = 4.dp, y = (-3).dp)
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.error)
                                )
                            }
                        }
                    },
                    label = { NavigationLabel(tab.label) },
                    colors = itemColors
                )
            }
        }
    }
}
