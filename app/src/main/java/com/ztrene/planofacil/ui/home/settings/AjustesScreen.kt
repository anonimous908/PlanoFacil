package com.ztrene.planofacil.ui.home.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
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
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.component.HomeBottomBar
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import kotlinx.coroutines.launch

@Composable
fun AjustesScreen(
    onSelectTab: (Int) -> Unit = {}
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

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val backupSavedMessage = stringResource(R.string.settings_local_backup_saved)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            HomeBottomBar(selectedTab = 2, onSelectTab = onSelectTab)
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(26.dp)
        ) {
            item(key = "header") {
                Text(
                    text = stringResource(R.string.settings_title),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.semantics { heading() }
                )
            }

            item(key = "group_account") {
                SettingsSection(title = stringResource(R.string.settings_account_section)) {
                    SettingsRow(
                        icon = Icons.Outlined.Refresh,
                        title = stringResource(R.string.settings_local_backup),
                        onClick = {
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar(backupSavedMessage)
                            }
                        }
                    )
                }
            }

            item(key = "group_preferences") {
                SettingsSection(title = stringResource(R.string.settings_preferences_section)) {
                    SettingsRow(
                        icon = Icons.Outlined.Edit,
                        title = stringResource(R.string.settings_appearance),
                        trailingValue = stringResource(appearanceModes[appearanceIndex]),
                        onClick = {
                            appearanceIndex = (appearanceIndex + 1) % appearanceModes.size
                        }
                    )
                    SettingsInsetDivider()
                    SettingsRow(
                        icon = Icons.Outlined.Settings,
                        title = stringResource(R.string.settings_language),
                        trailingValue = stringResource(supportedLanguages[languageIndex]),
                        onClick = {
                            languageIndex = (languageIndex + 1) % supportedLanguages.size
                        }
                    )
                }
            }

            item(key = "group_support") {
                SettingsSection(title = stringResource(R.string.settings_support_section)) {
                    SettingsRow(
                        icon = Icons.Outlined.Info,
                        title = stringResource(R.string.settings_faq),
                        onClick = {}
                    )
                    SettingsInsetDivider()
                    SettingsRow(
                        icon = Icons.Outlined.Warning,
                        title = stringResource(R.string.settings_report_bug),
                        onClick = {}
                    )
                    SettingsInsetDivider()
                    SettingsRow(
                        icon = Icons.Outlined.ThumbUp,
                        title = stringResource(R.string.settings_rate_app),
                        onClick = {}
                    )
                }
            }

            item(key = "group_privacy") {
                SettingsSection(title = stringResource(R.string.settings_privacy_section)) {
                    SettingsRow(
                        icon = Icons.Outlined.Lock,
                        title = stringResource(R.string.settings_privacy_policy),
                        onClick = {}
                    )
                    SettingsInsetDivider()
                    SettingsRow(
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
private fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall.copy(
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.1).sp
            ),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .padding(start = 2.dp, bottom = 4.dp)
                .semantics { heading() }
        )
        Column(content = content)
    }
}

@Composable
private fun SettingsRow(
    icon: ImageVector,
    title: String,
    trailingValue: String? = null,
    onClick: (() -> Unit)?
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 54.dp)
            .then(
                if (onClick != null) {
                    Modifier.clickable(role = Role.Button, onClick = onClick)
                } else {
                    Modifier
                }
            )
            .padding(horizontal = 2.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(22.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (trailingValue != null) {
                Text(
                    text = trailingValue,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
            if (onClick != null) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Composable
private fun SettingsInsetDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = 38.dp),
        thickness = 1.dp,
        color = MaterialTheme.colorScheme.surfaceContainer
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
@Composable
private fun AjustesPreview() {
    PlanoFacilTheme {
        AjustesScreen()
    }
}
