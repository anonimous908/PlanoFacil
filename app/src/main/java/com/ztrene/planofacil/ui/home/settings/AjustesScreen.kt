package com.ztrene.planofacil.ui.home.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.component.HomeBottomBar
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

@Composable
fun AjustesScreen(
    modifier: Modifier = Modifier,
    onOpenPlanes: () -> Unit = {},
    onBackup: () -> Unit = {},
    onSelectHomeTab: (Int) -> Unit = {},
    showBottomBar: Boolean = true,
    onOpenFaq: () -> Unit = {},
    onReportBug: () -> Unit = {},
    onRateApp: () -> Unit = {},
    onOpenPrivacy: () -> Unit = {},
    onAppearanceChange: (Int) -> Unit = {},
    onLanguageChange: (Int) -> Unit = {}
) {
    val appearanceModes = listOf(
        R.string.settings_appearance_light,
        R.string.settings_appearance_dark,
        R.string.settings_appearance_system
    )
    val supportedLanguages = listOf(
        R.string.settings_language_spanish,
        R.string.settings_language_english
    )
    var appearanceIndex by rememberSaveable { mutableIntStateOf(0) }
    var languageIndex by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = if (showBottomBar) {
            ScaffoldDefaults.contentWindowInsets
        } else {
            WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal)
        },
        bottomBar = {
            if (showBottomBar) {
                HomeBottomBar(selectedTab = 2, onSelectTab = onSelectHomeTab)
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "header") {
                Text(
                    text = stringResource(R.string.settings_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.semantics { heading() }
                )
            }

            item(key = "group_account") {
                SettingsGroup(title = stringResource(R.string.settings_account_section)) {
                    SettingsListRow(
                        icon = Icons.Outlined.Star,
                        title = stringResource(R.string.settings_subscription),
                        trailingValue = stringResource(R.string.settings_subscription_free),
                        onClick = onOpenPlanes
                    )
                    SettingsDivider()
                    SettingsListRow(
                        icon = Icons.Outlined.Refresh,
                        title = stringResource(R.string.settings_local_backup),
                        onClick = onBackup
                    )
                }
            }

            item(key = "group_preferences") {
                SettingsGroup(title = stringResource(R.string.settings_preferences_section)) {
                    SettingsListRow(
                        icon = Icons.Outlined.Edit,
                        title = stringResource(R.string.settings_appearance),
                        trailingValue = stringResource(appearanceModes[appearanceIndex]),
                        onClick = {
                            appearanceIndex = (appearanceIndex + 1) % appearanceModes.size
                            onAppearanceChange(appearanceIndex)
                        }
                    )
                    SettingsDivider()
                    SettingsListRow(
                        icon = Icons.Outlined.Settings,
                        title = stringResource(R.string.settings_language),
                        trailingValue = stringResource(supportedLanguages[languageIndex]),
                        onClick = {
                            languageIndex = (languageIndex + 1) % supportedLanguages.size
                            onLanguageChange(languageIndex)
                        }
                    )
                }
            }

            item(key = "group_support") {
                SettingsGroup(title = stringResource(R.string.settings_support_section)) {
                    SettingsListRow(
                        icon = Icons.Outlined.Info,
                        title = stringResource(R.string.settings_faq),
                        onClick = onOpenFaq
                    )
                    SettingsDivider()
                    SettingsListRow(
                        icon = Icons.Outlined.Warning,
                        title = stringResource(R.string.settings_report_bug),
                        onClick = onReportBug
                    )
                    SettingsDivider()
                    SettingsListRow(
                        icon = Icons.Outlined.ThumbUp,
                        title = stringResource(R.string.settings_rate_app),
                        onClick = onRateApp
                    )
                }
            }

            item(key = "group_legal") {
                SettingsGroup(title = stringResource(R.string.settings_privacy_section)) {
                    SettingsListRow(
                        icon = Icons.Outlined.Lock,
                        title = stringResource(R.string.settings_privacy_policy),
                        onClick = onOpenPrivacy
                    )
                    SettingsDivider()
                    SettingsListRow(
                        icon = Icons.Outlined.CheckCircle,
                        title = stringResource(R.string.settings_version),
                        trailingValue = stringResource(R.string.settings_version_value),
                        onClick = null
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsGroup(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .semantics { heading() }
        )
        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(content = content)
        }
    }
}

@Composable
private fun SettingsListRow(
    icon: ImageVector,
    title: String,
    trailingValue: String? = null,
    onClick: (() -> Unit)?
) {
    ListItem(
        modifier = if (onClick != null) {
            Modifier.clickable(role = Role.Button, onClick = onClick)
        } else {
            Modifier
        },
        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
        leadingContent = {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        },
        headlineContent = {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        trailingContent = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                if (trailingValue != null) {
                    Text(
                        text = trailingValue,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (onClick != null) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    )
}

@Composable
private fun SettingsDivider() {
    HorizontalDivider(
        color = MaterialTheme.colorScheme.outlineVariant,
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}

@Preview(
    name = "Phone chico",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=360dp,height=640dp,dpi=320"
)
@Preview(
    name = "Phone estándar",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=915dp,dpi=420"
)
@Preview(
    name = "Landscape",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=915dp,height=411dp,dpi=420"
)
@Preview(
    name = "Tablet",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=800dp,height=1280dp,dpi=360"
)
@Composable
private fun AjustesPreview() {
    PlanoFacilTheme { AjustesScreen() }
}
