package com.ztrene.planofacil.ui.editor.planta

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.model.EditorMode
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilThemeDefaults
import com.ztrene.planofacil.ui.editor.chrome.ArchitecturalGridBackground
import com.ztrene.planofacil.ui.editor.chrome.BlendedBlueprintImage
import com.ztrene.planofacil.ui.editor.chrome.EditorBottomAction
import com.ztrene.planofacil.ui.editor.chrome.EditorScaffold

@Composable
internal fun EditorPlantaScreen(
    onBack: () -> Unit,
    onSelectMode: (EditorMode) -> Unit,
    onOpenCatalog: () -> Unit,
    onOpenEditModule: () -> Unit,
    onExportPdf: () -> Unit,
    modifier: Modifier = Modifier,
    initialShowClearances: Boolean = false,
    hasCollision: Boolean = false
) {
    var showClearances by rememberSaveable { mutableStateOf(initialShowClearances) }
    val extendedColors = PlanoFacilThemeDefaults.extendedColors
    val activeBottomAction = if (showClearances) {
        EditorBottomAction.CLEARANCES
    } else {
        EditorBottomAction.WALLS
    }

    EditorScaffold(
        selectedMode = EditorMode.PLAN_2D,
        modifier = modifier,
        selectedBottomAction = activeBottomAction,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        onBack = onBack,
        onSelectMode = onSelectMode,
        onBottomAction = { action ->
            when (action) {
                EditorBottomAction.WALLS -> showClearances = false
                EditorBottomAction.MODULES -> onOpenCatalog()
                EditorBottomAction.CLEARANCES -> showClearances = !showClearances
                EditorBottomAction.EXPORT -> onExportPdf()
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            ArchitecturalGridBackground(modifier = Modifier.fillMaxSize())

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primaryFixedDim),
                    shadowElevation = 2.dp
                ) {
                    Text(
                        text = stringResource(R.string.planta_metrics_default),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontFeatureSettings = "tnum"
                        ),
                        color = MaterialTheme.colorScheme.onPrimaryFixed,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                    )
                }

                if (hasCollision) {
                    Surface(
                        onClick = onOpenEditModule,
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp),
                        shape = CircleShape,
                        color = extendedColors.collisionContainer,
                        border = BorderStroke(1.dp, extendedColors.collision),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Warning,
                                contentDescription = null,
                                tint = extendedColors.collision,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = stringResource(R.string.editor_collision_fridge),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = extendedColors.onCollisionContainer
                            )
                        }
                    }
                } else if (showClearances) {
                    Surface(
                        shape = CircleShape,
                        color = extendedColors.successContainer
                    ) {
                        Text(
                            text = stringResource(R.string.planta_clearances_active),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = extendedColors.success,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onOpenEditModule
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    BlendedBlueprintImage(
                        drawableRes = R.drawable.preview_planta_2d,
                        contentDescription = stringResource(R.string.planta_preview_cd),
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun EditorPlantaScreenPreview() {
    PlanoFacilTheme {
        EditorPlantaScreen(
            hasCollision = true,
            onBack = {},
            onSelectMode = {},
            onOpenCatalog = {},
            onOpenEditModule = {},
            onExportPdf = {}
        )
    }
}
