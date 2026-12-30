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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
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
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.BuildConfig
import com.ztrene.planofacil.R
import com.ztrene.planofacil.model.HomeTab
import com.ztrene.planofacil.ui.designsystem.component.HomeBottomBar
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import java.util.Locale

private val AppearanceModeRes = listOf(
    R.string.settings_appearance_light,
    R.string.settings_appearance_dark,
    R.string.settings_appearance_system
)

private enum class SettingsDialogType {
    NONE,
    WORKSHOP_HEADER,
    FAQ,
    REPORT_ISSUE,
    PRIVACY
}

@Composable
internal fun AjustesScreen(
    onSelectTab: (HomeTab) -> Unit,
    modifier: Modifier = Modifier,
    appVersion: String = BuildConfig.VERSION_NAME
) {
    var appearanceIndex by rememberSaveable { mutableIntStateOf(0) }
    var activeDialogName by rememberSaveable { mutableStateOf(SettingsDialogType.NONE.name) }
    val activeDialog = SettingsDialogType.entries.firstOrNull {
        it.name == activeDialogName
    } ?: SettingsDialogType.NONE

    var workshopName by rememberSaveable { mutableStateOf("") }
    var workshopContact by rememberSaveable { mutableStateOf("") }
    val versionDisplay = "v$appVersion"
    val workshopTrailing = workshopName.ifEmpty {
        stringResource(R.string.settings_workshop_unconfigured)
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        bottomBar = {
            HomeBottomBar(
                selectedTab = HomeTab.SETTINGS,
                onSelectTab = onSelectTab
            )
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
                        icon = Icons.Outlined.Build,
                        title = stringResource(R.string.settings_workshop_header),
                        trailingValue = workshopTrailing,
                        onClick = { activeDialogName = SettingsDialogType.WORKSHOP_HEADER.name }
                    )
                    SettingsInsetDivider()
                    SettingsRow(
                        icon = Icons.Outlined.Refresh,
                        title = stringResource(R.string.settings_local_backup),
                        onClick = {}
                    )
                }
            }

            item(key = "group_preferences") {
                SettingsSection(title = stringResource(R.string.settings_preferences_section)) {
                    SettingsRow(
                        icon = Icons.Outlined.Edit,
                        title = stringResource(R.string.settings_appearance),
                        trailingValue = stringResource(AppearanceModeRes[appearanceIndex]),
                        onClick = { appearanceIndex = (appearanceIndex + 1) % AppearanceModeRes.size }
                    )
                    SettingsInsetDivider()
                    SettingsRow(
                        icon = Icons.Outlined.Settings,
                        title = stringResource(R.string.settings_language),
                        trailingValue = stringResource(R.string.settings_language_spanish),
                        onClick = {}
                    )
                }
            }

            item(key = "group_support") {
                SettingsSection(title = stringResource(R.string.settings_support_section)) {
                    SettingsRow(
                        icon = Icons.Outlined.Info,
                        title = stringResource(R.string.settings_faq),
                        onClick = { activeDialogName = SettingsDialogType.FAQ.name }
                    )
                    SettingsInsetDivider()
                    SettingsRow(
                        icon = Icons.Outlined.Warning,
                        title = stringResource(R.string.settings_report_bug),
                        onClick = { activeDialogName = SettingsDialogType.REPORT_ISSUE.name }
                    )
                    SettingsInsetDivider()
                    SettingsRow(
                        icon = Icons.Outlined.ThumbUp,
                        title = stringResource(R.string.settings_rate_app),
                        trailingValue = stringResource(R.string.settings_coming_soon),
                        onClick = {}
                    )
                }
            }

            item(key = "group_privacy") {
                SettingsSection(title = stringResource(R.string.settings_privacy_section)) {
                    SettingsRow(
                        icon = Icons.Outlined.Lock,
                        title = stringResource(R.string.settings_privacy_policy),
                        onClick = { activeDialogName = SettingsDialogType.PRIVACY.name }
                    )
                    SettingsInsetDivider()
                    SettingsRow(
                        icon = Icons.Outlined.CheckCircle,
                        title = stringResource(R.string.settings_version),
                        trailingValue = versionDisplay,
                        onClick = null
                    )
                }
            }
        }
    }

    when (activeDialog) {
        SettingsDialogType.WORKSHOP_HEADER -> {
            WorkshopHeaderDialog(
                initialName = workshopName,
                initialContact = workshopContact,
                onDismiss = { activeDialogName = SettingsDialogType.NONE.name },
                onSave = { name, contact ->
                    workshopName = name
                    workshopContact = contact
                    activeDialogName = SettingsDialogType.NONE.name
                }
            )
        }

        SettingsDialogType.FAQ -> {
            InfoAlertDialog(
                title = stringResource(R.string.settings_faq),
                body = stringResource(R.string.settings_faq_body),
                onDismiss = { activeDialogName = SettingsDialogType.NONE.name }
            )
        }

        SettingsDialogType.REPORT_ISSUE -> {
            ReportIssueDialog(
                versionDisplay = versionDisplay,
                onDismiss = { activeDialogName = SettingsDialogType.NONE.name }
            )
        }

        SettingsDialogType.PRIVACY -> {
            InfoAlertDialog(
                title = stringResource(R.string.settings_privacy_policy),
                body = stringResource(R.string.settings_privacy_body),
                onDismiss = { activeDialogName = SettingsDialogType.NONE.name }
            )
        }

        SettingsDialogType.NONE -> Unit
    }
}

@Composable
private fun WorkshopHeaderDialog(
    initialName: String,
    initialContact: String,
    onDismiss: () -> Unit,
    onSave: (name: String, contact: String) -> Unit
) {
    var draftName by rememberSaveable(initialName) { mutableStateOf(initialName) }
    var draftContact by rememberSaveable(initialContact) { mutableStateOf(initialContact) }
    val previewTitle = draftName.ifBlank {
        stringResource(R.string.settings_workshop_unconfigured)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = stringResource(R.string.settings_workshop_dialog_title)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(1.dp)
                    ) {
                        Text(
                            text = previewTitle.uppercase(Locale.getDefault()),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (draftContact.isNotBlank()) {
                            Text(
                                text = draftContact,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = draftName,
                    onValueChange = { draftName = it },
                    label = { Text(text = stringResource(R.string.settings_workshop_name_label)) },
                    placeholder = { Text(text = stringResource(R.string.settings_workshop_name_placeholder)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = draftContact,
                    onValueChange = { draftContact = it },
                    label = { Text(text = stringResource(R.string.settings_workshop_contact_label)) },
                    placeholder = { Text(text = stringResource(R.string.settings_workshop_contact_placeholder)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Text(text = stringResource(R.string.settings_workshop_cancel))
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onSave(draftName, draftContact) },
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Text(text = stringResource(R.string.settings_workshop_save))
            }
        }
    )
}

@Composable
private fun ReportIssueDialog(
    versionDisplay: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = stringResource(R.string.settings_report_bug)) },
        text = { Text(text = stringResource(R.string.settings_report_body, versionDisplay)) },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.settings_dialog_close))
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.settings_report_confirm))
            }
        }
    )
}

@Composable
private fun InfoAlertDialog(
    title: String,
    body: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = title) },
        text = { Text(text = body) },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.settings_dialog_close))
            }
        }
    )
}

@Composable
private fun SettingsSection(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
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
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    trailingValue: String? = null
) {
    Row(
        modifier = modifier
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
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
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
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.widthIn(max = 156.dp)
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
private fun SettingsInsetDivider(modifier: Modifier = Modifier) {
    HorizontalDivider(
        modifier = modifier.padding(start = 38.dp),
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
        AjustesScreen(onSelectTab = {})
    }
}
