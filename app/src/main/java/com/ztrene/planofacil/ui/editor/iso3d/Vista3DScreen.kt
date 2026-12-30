package com.ztrene.planofacil.ui.editor.iso3d

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
import com.ztrene.planofacil.ui.editor.chrome.BlendedBlueprintImage
import com.ztrene.planofacil.ui.editor.chrome.EditorBottomAction
import com.ztrene.planofacil.ui.editor.chrome.EditorScaffold

@Composable
internal fun Vista3DScreen(
    onBack: () -> Unit,
    onSelectMode: (EditorMode) -> Unit,
    onOpenCatalog: () -> Unit,
    onOpenClearances: () -> Unit,
    onOpenEditModule: () -> Unit,
    onExportPdf: () -> Unit,
    modifier: Modifier = Modifier,
    hasCollision: Boolean = false
) {
    val studioBackdrop = MaterialTheme.colorScheme.surfaceContainerLow
    val extendedColors = PlanoFacilThemeDefaults.extendedColors

    EditorScaffold(
        selectedMode = EditorMode.VIEW_3D,
        modifier = modifier,
        selectedBottomAction = EditorBottomAction.WALLS,
        containerColor = studioBackdrop,
        onBack = onBack,
        onSelectMode = onSelectMode,
        onBottomAction = { action ->
            when (action) {
                EditorBottomAction.WALLS -> onSelectMode(EditorMode.PLAN_2D)
                EditorBottomAction.MODULES -> onOpenCatalog()
                EditorBottomAction.CLEARANCES -> onOpenClearances()
                EditorBottomAction.EXPORT -> onExportPdf()
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(studioBackdrop)
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        enabled = hasCollision,
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onOpenEditModule
                    ),
                contentAlignment = Alignment.Center
            ) {
                BlendedBlueprintImage(
                    drawableRes = R.drawable.preview_vista_3d,
                    contentDescription = stringResource(R.string.vista3d_preview_cd),
                    modifier = Modifier.fillMaxSize(),
                    boostWhiteKeying = true
                )
            }

            if (hasCollision) {
                Surface(
                    onClick = onOpenEditModule,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .defaultMinSize(minHeight = 48.dp),
                    shape = CircleShape,
                    color = extendedColors.collisionContainer,
                    border = BorderStroke(1.dp, extendedColors.collision),
                    shadowElevation = 3.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Warning,
                            contentDescription = null,
                            tint = extendedColors.collision,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = stringResource(R.string.editor_collision_fridge),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = extendedColors.onCollisionContainer
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun Vista3DScreenPreview() {
    PlanoFacilTheme {
        Vista3DScreen(
            hasCollision = true,
            onBack = {},
            onSelectMode = {},
            onOpenCatalog = {},
            onOpenClearances = {},
            onOpenEditModule = {},
            onExportPdf = {}
        )
    }
}
