package com.ztrene.planofacil.ui.designsystem.component

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R

/**
 * Barra inferior de 3 pestañas principales del Home:
 * 0 = Proyectos · 1 = Plantillas · 2 = Ajustes
 */
@Composable
fun HomeBottomBar(
    selectedTab: Int,
    onSelectTab: (Int) -> Unit = {}
) {
    val itemColors = NavigationBarItemDefaults.colors(
        selectedIconColor = MaterialTheme.colorScheme.onPrimaryFixed,
        selectedTextColor = MaterialTheme.colorScheme.primary,
        indicatorColor = MaterialTheme.colorScheme.primaryFixed,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
    )

    Column {
        Hairline(color = MaterialTheme.colorScheme.surfaceContainerHigh)
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            tonalElevation = 0.dp
        ) {
            NavigationBarItem(
                selected = selectedTab == 0,
                onClick = { onSelectTab(0) },
                colors = itemColors,
                icon = {
                    Icon(
                        imageVector = if (selectedTab == 0) Icons.Filled.Home else Icons.Outlined.Home,
                        contentDescription = null
                    )
                },
                label = {
                    NavigationLabel(
                        text = stringResource(R.string.nav_projects),
                        fontWeight = if (selectedTab == 0) FontWeight.SemiBold else FontWeight.Medium
                    )
                }
            )

            NavigationBarItem(
                selected = selectedTab == 1,
                onClick = { onSelectTab(1) },
                colors = itemColors,
                icon = {
                    Icon(
                        imageVector = if (selectedTab == 1) {
                            Icons.AutoMirrored.Filled.List
                        } else {
                            Icons.AutoMirrored.Outlined.List
                        },
                        contentDescription = null
                    )
                },
                label = {
                    NavigationLabel(
                        text = stringResource(R.string.nav_templates),
                        fontWeight = if (selectedTab == 1) FontWeight.SemiBold else FontWeight.Medium
                    )
                }
            )

            NavigationBarItem(
                selected = selectedTab == 2,
                onClick = { onSelectTab(2) },
                colors = itemColors,
                icon = {
                    Icon(
                        imageVector = if (selectedTab == 2) Icons.Filled.Settings else Icons.Outlined.Settings,
                        contentDescription = null
                    )
                },
                label = {
                    NavigationLabel(
                        text = stringResource(R.string.nav_settings),
                        fontWeight = if (selectedTab == 2) FontWeight.SemiBold else FontWeight.Medium
                    )
                }
            )
        }
    }
}
