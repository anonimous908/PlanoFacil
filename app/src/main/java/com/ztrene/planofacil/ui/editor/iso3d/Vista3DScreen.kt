package com.ztrene.planofacil.ui.editor.iso3d

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoStatusColors
import com.ztrene.planofacil.ui.editor.chrome.BlendedBlueprintImage
import com.ztrene.planofacil.ui.editor.chrome.EditorBottomAction
import com.ztrene.planofacil.ui.editor.chrome.EditorMode
import com.ztrene.planofacil.ui.editor.chrome.EditorScaffold

@Composable
fun Vista3DScreen(
    modifier: Modifier = Modifier,
    projectTitle: String = stringResource(R.string.editor_default_project),
    projectSubtitle: String = stringResource(R.string.editor_default_subtitle),
    onBack: () -> Unit = {},
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {},
    onSelectMode: (EditorMode) -> Unit = {},
    onOpenCatalog: () -> Unit = {},
    onOpenClearances: () -> Unit = {},
    onExportPdf: () -> Unit = {}
) {
    val studioBackdrop = PlanoStatusColors.StudioBackdrop

    EditorScaffold(
        selectedMode = EditorMode.VISTA_3D,
        modifier = modifier,
        projectTitle = projectTitle,
        projectSubtitle = projectSubtitle,
        selectedBottomAction = EditorBottomAction.MUROS,
        containerColor = studioBackdrop,
        onBack = onBack,
        onUndo = onUndo,
        onRedo = onRedo,
        onSelectMode = onSelectMode,
        onBottomAction = { action ->
            when (action) {
                EditorBottomAction.MUROS -> onSelectMode(EditorMode.PLANTA_2D)
                EditorBottomAction.MODULOS -> onOpenCatalog()
                EditorBottomAction.HOLGURAS -> onOpenClearances()
                EditorBottomAction.EXPORTAR -> onExportPdf()
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(studioBackdrop)
                .padding(horizontal = 16.dp, vertical = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            BlendedBlueprintImage(
                drawableRes = R.drawable.preview_vista_3d,
                contentDescription = stringResource(R.string.vista3d_preview_cd),
                modifier = Modifier.fillMaxSize(),
                boostWhiteKeying = true
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun Vista3DScreenPreview() {
    PlanoFacilTheme {
        Vista3DScreen()
    }
}
