package com.ztrene.planofacil.ui.designsystem.component

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.model.HomeTab
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

private data class HomeTabDescriptor(
    val tab: HomeTab,
    @param:StringRes val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val HomeTabDescriptors = listOf(
    HomeTabDescriptor(
        tab = HomeTab.PROJECTS,
        labelRes = R.string.nav_projects,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    HomeTabDescriptor(
        tab = HomeTab.TEMPLATES,
        labelRes = R.string.nav_templates,
        selectedIcon = Icons.AutoMirrored.Filled.List,
        unselectedIcon = Icons.AutoMirrored.Outlined.List
    ),
    HomeTabDescriptor(
        tab = HomeTab.SETTINGS,
        labelRes = R.string.nav_settings,
        selectedIcon = Icons.Filled.Settings,
        unselectedIcon = Icons.Outlined.Settings
    )
)

/** Barra inferior de 3 pestañas principales del Home. */
@Composable
internal fun HomeBottomBar(
    selectedTab: HomeTab,
    onSelectTab: (HomeTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val itemColors = NavigationBarItemDefaults.colors(
        selectedIconColor = colors.onPrimaryFixed,
        selectedTextColor = colors.primary,
        indicatorColor = colors.primaryFixed,
        unselectedIconColor = colors.onSurfaceVariant,
        unselectedTextColor = colors.onSurfaceVariant
    )

    Column(modifier = modifier) {
        HorizontalDivider(
            thickness = 1.dp,
            color = colors.surfaceContainerHigh
        )
        NavigationBar(
            containerColor = colors.surfaceContainerLowest,
            tonalElevation = 0.dp
        ) {
            HomeTabDescriptors.forEach { item ->
                val isSelected = selectedTab == item.tab
                NavigationBarItem(
                    selected = isSelected,
                    onClick = { onSelectTab(item.tab) },
                    colors = itemColors,
                    icon = {
                        Icon(
                            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = null
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(item.labelRes),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeBottomBarPreview() {
    PlanoFacilTheme {
        HomeBottomBar(
            selectedTab = HomeTab.PROJECTS,
            onSelectTab = {}
        )
    }
}
