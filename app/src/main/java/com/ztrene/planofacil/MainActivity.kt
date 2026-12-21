package com.ztrene.planofacil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.editor.alzado.Alzado2DScreen
import com.ztrene.planofacil.ui.editor.catalog.CatalogoModulosScreen
import com.ztrene.planofacil.ui.editor.catalog.EditarModuloSheetScreen
import com.ztrene.planofacil.ui.editor.chrome.EditorMode
import com.ztrene.planofacil.ui.editor.iso3d.Vista3DScreen
import com.ztrene.planofacil.ui.editor.planta.EditorPlantaScreen
import com.ztrene.planofacil.ui.export.VistaPreviaPdfScreen
import com.ztrene.planofacil.ui.home.newplan.NuevoPlanoScreen
import com.ztrene.planofacil.ui.home.projects.MisProyectosScreen
import com.ztrene.planofacil.ui.home.settings.AjustesScreen
import com.ztrene.planofacil.ui.home.templates.PlantillasScreen
import com.ztrene.planofacil.ui.onboarding.UsuarioNuevoScreen

private enum class AppScreen {
    ONBOARDING,
    PROYECTOS,
    PLANTILLAS,
    AJUSTES,
    NUEVO_PLANO,
    EDITOR_PLANTA,
    ALZADO_2D,
    VISTA_3D,
    CATALOGO_MODULOS,
    EDITAR_MODULO,
    VISTA_PREVIA_PDF
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.enableEdgeToEdge(window)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars = true
            isAppearanceLightNavigationBars = true
        }
        setContent {
            PlanoFacilTheme {
                PlanoFacilApp()
            }
        }
    }
}

@Composable
private fun PlanoFacilApp() {
    val defaultProjectTitle = stringResource(R.string.editor_default_project)
    val defaultUnit = stringResource(R.string.edit_module_unit_cm)

    var currentScreen by remember { mutableStateOf(AppScreen.ONBOARDING) }
    var lastEditorScreen by remember { mutableStateOf(AppScreen.EDITOR_PLANTA) }
    var activeProjectTitle by remember { mutableStateOf(defaultProjectTitle) }
    var activeUnit by remember { mutableStateOf(defaultUnit) }
    var showClearances by remember { mutableStateOf(false) }

    var selectedModuleWidthCm by remember { mutableIntStateOf(80) }
    var selectedModuleDepthCm by remember { mutableIntStateOf(60) }
    var selectedModuleHeightCm by remember { mutableIntStateOf(85) }

    val navigateHomeTab: (Int) -> Unit = { tabIndex ->
        currentScreen = when (tabIndex) {
            0 -> AppScreen.PROYECTOS
            1 -> AppScreen.PLANTILLAS
            else -> AppScreen.AJUSTES
        }
    }

    val navigateEditorMode: (EditorMode) -> Unit = { mode ->
        val target = when (mode) {
            EditorMode.PLANTA_2D -> AppScreen.EDITOR_PLANTA
            EditorMode.ALZADO_2D -> AppScreen.ALZADO_2D
            EditorMode.VISTA_3D -> AppScreen.VISTA_3D
        }
        lastEditorScreen = target
        currentScreen = target
    }

    val openEditorForProject: (String) -> Unit = { projectName ->
        if (projectName.isNotBlank()) {
            activeProjectTitle = projectName
        }
        lastEditorScreen = AppScreen.EDITOR_PLANTA
        currentScreen = AppScreen.EDITOR_PLANTA
    }

    BackHandler(enabled = currentScreen != AppScreen.ONBOARDING && currentScreen != AppScreen.PROYECTOS) {
        currentScreen = when (currentScreen) {
            AppScreen.PLANTILLAS,
            AppScreen.AJUSTES,
            AppScreen.NUEVO_PLANO,
            AppScreen.EDITOR_PLANTA,
            AppScreen.ALZADO_2D,
            AppScreen.VISTA_3D -> AppScreen.PROYECTOS

            AppScreen.CATALOGO_MODULOS,
            AppScreen.EDITAR_MODULO,
            AppScreen.VISTA_PREVIA_PDF -> lastEditorScreen

            AppScreen.ONBOARDING,
            AppScreen.PROYECTOS -> AppScreen.PROYECTOS
        }
    }

    val editorSubtitle = "$activeUnit · Piso 1"

    when (currentScreen) {
        AppScreen.ONBOARDING -> {
            UsuarioNuevoScreen(
                onGetStarted = { currentScreen = AppScreen.PROYECTOS }
            )
        }

        AppScreen.PROYECTOS -> {
            MisProyectosScreen(
                onOpenProject = openEditorForProject,
                onNewPlan = { currentScreen = AppScreen.NUEVO_PLANO },
                onSelectTab = navigateHomeTab
            )
        }

        AppScreen.PLANTILLAS -> {
            PlantillasScreen(
                onUseTemplate = openEditorForProject,
                onSelectTab = navigateHomeTab
            )
        }

        AppScreen.AJUSTES -> {
            AjustesScreen(
                onSelectTab = navigateHomeTab
            )
        }

        AppScreen.NUEVO_PLANO -> {
            NuevoPlanoScreen(
                onClose = { currentScreen = AppScreen.PROYECTOS },
                onCreatePlan = { _, _, unit, _ ->
                    if (unit.isNotBlank()) {
                        activeUnit = unit
                    }
                    activeProjectTitle = defaultProjectTitle
                    lastEditorScreen = AppScreen.EDITOR_PLANTA
                    currentScreen = AppScreen.EDITOR_PLANTA
                }
            )
        }

        AppScreen.EDITOR_PLANTA -> {
            EditorPlantaScreen(
                projectTitle = activeProjectTitle,
                projectSubtitle = editorSubtitle,
                showClearances = showClearances,
                onBack = { currentScreen = AppScreen.PROYECTOS },
                onSelectMode = navigateEditorMode,
                onOpenCatalog = {
                    lastEditorScreen = AppScreen.EDITOR_PLANTA
                    currentScreen = AppScreen.CATALOGO_MODULOS
                },
                onToggleClearances = { showClearances = !showClearances },
                onOpenEditModule = {
                    lastEditorScreen = AppScreen.EDITOR_PLANTA
                    currentScreen = AppScreen.EDITAR_MODULO
                },
                onExportPdf = {
                    lastEditorScreen = AppScreen.EDITOR_PLANTA
                    currentScreen = AppScreen.VISTA_PREVIA_PDF
                }
            )
        }

        AppScreen.ALZADO_2D -> {
            Alzado2DScreen(
                projectTitle = activeProjectTitle,
                projectSubtitle = editorSubtitle,
                onBack = { currentScreen = AppScreen.PROYECTOS },
                onSelectMode = navigateEditorMode,
                onOpenCatalog = {
                    lastEditorScreen = AppScreen.ALZADO_2D
                    currentScreen = AppScreen.CATALOGO_MODULOS
                },
                onOpenClearances = {
                    showClearances = true
                    lastEditorScreen = AppScreen.EDITOR_PLANTA
                    currentScreen = AppScreen.EDITOR_PLANTA
                },
                onOpenEditModule = {
                    lastEditorScreen = AppScreen.ALZADO_2D
                    currentScreen = AppScreen.EDITAR_MODULO
                },
                onExportPdf = {
                    lastEditorScreen = AppScreen.ALZADO_2D
                    currentScreen = AppScreen.VISTA_PREVIA_PDF
                }
            )
        }

        AppScreen.VISTA_3D -> {
            Vista3DScreen(
                projectTitle = activeProjectTitle,
                projectSubtitle = editorSubtitle,
                onBack = { currentScreen = AppScreen.PROYECTOS },
                onSelectMode = navigateEditorMode,
                onOpenCatalog = {
                    lastEditorScreen = AppScreen.VISTA_3D
                    currentScreen = AppScreen.CATALOGO_MODULOS
                },
                onOpenClearances = {
                    showClearances = true
                    lastEditorScreen = AppScreen.EDITOR_PLANTA
                    currentScreen = AppScreen.EDITOR_PLANTA
                },
                onExportPdf = {
                    lastEditorScreen = AppScreen.VISTA_3D
                    currentScreen = AppScreen.VISTA_PREVIA_PDF
                }
            )
        }

        AppScreen.CATALOGO_MODULOS -> {
            CatalogoModulosScreen(
                onClose = { currentScreen = lastEditorScreen },
                onSelectModule = { module ->
                    selectedModuleWidthCm = module.defaultWidthCm
                    selectedModuleDepthCm = module.defaultDepthCm
                    selectedModuleHeightCm = module.defaultHeightCm
                    currentScreen = AppScreen.EDITAR_MODULO
                }
            )
        }

        AppScreen.EDITAR_MODULO -> {
            EditarModuloSheetScreen(
                initialWidthCm = selectedModuleWidthCm,
                initialDepthCm = selectedModuleDepthCm,
                initialHeightCm = selectedModuleHeightCm,
                onClose = { currentScreen = lastEditorScreen },
                onDelete = { currentScreen = lastEditorScreen },
                onDuplicate = { currentScreen = lastEditorScreen },
                onApply = { widthCm, depthCm, heightCm, _ ->
                    selectedModuleWidthCm = widthCm
                    selectedModuleDepthCm = depthCm
                    selectedModuleHeightCm = heightCm
                    currentScreen = lastEditorScreen
                }
            )
        }

        AppScreen.VISTA_PREVIA_PDF -> {
            VistaPreviaPdfScreen(
                projectTitle = activeProjectTitle,
                onBack = { currentScreen = lastEditorScreen }
            )
        }
    }
}
