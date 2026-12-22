package com.ztrene.planofacil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.ztrene.planofacil.domain.model.WorkshopHeader
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.editor.alzado.Alzado2DScreen
import com.ztrene.planofacil.ui.editor.catalog.CatalogoModulosScreen
import com.ztrene.planofacil.ui.editor.catalog.DoorOpeningOption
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
    val defaultAlacenaName = stringResource(R.string.alzado_inspector_module)
    val fridgeModuleName = stringResource(R.string.catalog_item_fridge)
    val defaultWorkshopName = stringResource(R.string.pdf_company_name)
    val defaultWorkshopContact = stringResource(R.string.pdf_company_contact)

    var currentScreen by remember { mutableStateOf(AppScreen.ONBOARDING) }
    var lastEditorScreen by remember { mutableStateOf(AppScreen.EDITOR_PLANTA) }
    var activeProjectTitle by remember { mutableStateOf(defaultProjectTitle) }
    var activeUnit by remember { mutableStateOf(defaultUnit) }
    var showClearances by remember { mutableStateOf(false) }
    var workshopName by rememberSaveable { mutableStateOf(defaultWorkshopName) }
    var workshopContact by rememberSaveable { mutableStateOf(defaultWorkshopContact) }
    val workshopHeader = WorkshopHeader(name = workshopName, contact = workshopContact)

    // Pure UI display prop for the visual prototype preview (domain layer will supply real state)
    val previewHasCollision = true

    var selectedModuleName by remember { mutableStateOf(defaultAlacenaName) }
    var selectedModuleWidthText by remember { mutableStateOf("80") }
    var selectedModuleDepthText by remember { mutableStateOf("60") }
    var selectedModuleHeightText by remember { mutableStateOf("85") }
    var selectedModuleOpening by remember { mutableStateOf(DoorOpeningOption.DEG_90) }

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

    val openFridgeEditor: (AppScreen) -> Unit = { sourceScreen ->
        lastEditorScreen = sourceScreen
        selectedModuleName = fridgeModuleName
        selectedModuleWidthText = "80"
        selectedModuleDepthText = "70"
        selectedModuleHeightText = "180"
        selectedModuleOpening = DoorOpeningOption.DEG_90
        currentScreen = AppScreen.EDITAR_MODULO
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
                workshopHeader = workshopHeader,
                onUpdateWorkshopHeader = { updated ->
                    workshopName = updated.name
                    workshopContact = updated.contact
                },
                onSelectTab = navigateHomeTab
            )
        }

        AppScreen.NUEVO_PLANO -> {
            NuevoPlanoScreen(
                onClose = { currentScreen = AppScreen.PROYECTOS },
                onCreatePlan = { _: String, _: String, unit: String, _: String ->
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
                hasCollision = previewHasCollision,
                onBack = { currentScreen = AppScreen.PROYECTOS },
                onSelectMode = navigateEditorMode,
                onOpenCatalog = {
                    lastEditorScreen = AppScreen.EDITOR_PLANTA
                    currentScreen = AppScreen.CATALOGO_MODULOS
                },
                onToggleClearances = { showClearances = !showClearances },
                onInspectCollision = { openFridgeEditor(AppScreen.EDITOR_PLANTA) },
                onOpenEditModule = {
                    lastEditorScreen = AppScreen.EDITOR_PLANTA
                    selectedModuleName = defaultAlacenaName
                    selectedModuleWidthText = "80"
                    selectedModuleDepthText = "35"
                    selectedModuleHeightText = "70"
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
                onOpenEditModule = { widthCm, heightCm ->
                    lastEditorScreen = AppScreen.ALZADO_2D
                    selectedModuleName = defaultAlacenaName
                    selectedModuleWidthText = widthCm.toString()
                    selectedModuleDepthText = "35"
                    selectedModuleHeightText = heightCm.toString()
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
                hasCollision = previewHasCollision,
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
                onInspectCollision = { openFridgeEditor(AppScreen.VISTA_3D) },
                onExportPdf = {
                    lastEditorScreen = AppScreen.VISTA_3D
                    currentScreen = AppScreen.VISTA_PREVIA_PDF
                }
            )
        }

        AppScreen.CATALOGO_MODULOS -> {
            CatalogoModulosScreen(
                onClose = { currentScreen = lastEditorScreen },
                onSelectModule = { module, resolvedName ->
                    selectedModuleName = resolvedName
                    selectedModuleWidthText = module.defaultWidthCm.toString()
                    selectedModuleDepthText = module.defaultDepthCm.toString()
                    selectedModuleHeightText = module.defaultHeightCm.toString()
                    currentScreen = AppScreen.EDITAR_MODULO
                }
            )
        }

        AppScreen.EDITAR_MODULO -> {
            EditarModuloSheetScreen(
                moduleName = selectedModuleName,
                initialWidthText = selectedModuleWidthText,
                initialDepthText = selectedModuleDepthText,
                initialHeightText = selectedModuleHeightText,
                initialOpening = selectedModuleOpening,
                onClose = { currentScreen = lastEditorScreen },
                onDelete = { currentScreen = lastEditorScreen },
                onDuplicate = { currentScreen = lastEditorScreen },
                onApply = { widthText, depthText, heightText, opening ->
                    selectedModuleWidthText = widthText
                    selectedModuleDepthText = depthText
                    selectedModuleHeightText = heightText
                    selectedModuleOpening = opening
                    currentScreen = lastEditorScreen
                }
            )
        }

        AppScreen.VISTA_PREVIA_PDF -> {
            VistaPreviaPdfScreen(
                projectTitle = activeProjectTitle,
                workshopHeader = workshopHeader,
                hasCollision = previewHasCollision,
                onBack = { currentScreen = lastEditorScreen }
            )
        }
    }
}
