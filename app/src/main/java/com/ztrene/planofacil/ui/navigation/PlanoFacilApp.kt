package com.ztrene.planofacil.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.res.stringResource
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.editor.alzado.Alzado2DScreen
import com.ztrene.planofacil.ui.editor.catalog.CatalogoModulosScreen
import com.ztrene.planofacil.ui.editor.catalog.EditarModuloSheetScreen
import com.ztrene.planofacil.ui.editor.iso3d.Vista3DScreen
import com.ztrene.planofacil.ui.editor.planta.EditorPlantaScreen
import com.ztrene.planofacil.ui.export.VistaPreviaPdfScreen
import com.ztrene.planofacil.ui.home.newplan.NuevoPlanoScreen
import com.ztrene.planofacil.ui.home.projects.MisProyectosScreen
import com.ztrene.planofacil.ui.home.settings.AjustesScreen
import com.ztrene.planofacil.ui.home.templates.PlantillasScreen
import com.ztrene.planofacil.ui.onboarding.UsuarioNuevoScreen

/**
 * Contenido raíz de la app. Conecta las pantallas con el estado de navegación;
 * [PlanoFacilAppState] concentra las transiciones y `MainActivity` solo aloja
 * este contenido.
 */
@Composable
internal fun PlanoFacilApp() {
    val defaults = PlanoFacilDefaults(
        projectTitle = stringResource(R.string.editor_default_project),
        unit = stringResource(R.string.edit_module_unit_cm),
        moduleName = stringResource(R.string.alzado_inspector_module),
        fridgeName = stringResource(R.string.catalog_item_fridge),
        workshopName = stringResource(R.string.pdf_company_name),
        workshopContact = stringResource(R.string.pdf_company_contact)
    )
    val state = rememberSaveable(saver = PlanoFacilAppState.saver(defaults)) {
        PlanoFacilAppState(defaults)
    }
    val editorSubtitle = "${state.activeUnit} · Piso 1"

    // Prop visual del prototipo: la capa de dominio deberá aportar el estado real.
    val previewHasCollision = true

    BackHandler(enabled = state.canNavigateBack) {
        state.goBack()
    }

    when (state.currentScreen) {
        AppScreen.ONBOARDING -> {
            UsuarioNuevoScreen(
                onGetStarted = state::finishOnboarding
            )
        }

        AppScreen.PROYECTOS -> {
            MisProyectosScreen(
                onOpenProject = state::openProject,
                onNewPlan = state::startNewPlan,
                onSelectTab = state::selectHomeTab
            )
        }

        AppScreen.PLANTILLAS -> {
            PlantillasScreen(
                onUseTemplate = state::openProject,
                onSelectTab = state::selectHomeTab
            )
        }

        AppScreen.AJUSTES -> {
            AjustesScreen(
                workshopName = state.workshopName,
                workshopContact = state.workshopContact,
                onUpdateWorkshopHeader = state::updateWorkshopHeader,
                onSelectTab = state::selectHomeTab
            )
        }

        AppScreen.NUEVO_PLANO -> {
            NuevoPlanoScreen(
                onClose = state::cancelNewPlan,
                onCreatePlan = { _, _, unit, _ -> state.createNewPlan(unit) }
            )
        }

        AppScreen.EDITOR_PLANTA -> {
            EditorPlantaScreen(
                projectTitle = state.activeProjectTitle,
                projectSubtitle = editorSubtitle,
                showClearances = state.showClearances,
                hasCollision = previewHasCollision,
                onBack = state::leaveEditor,
                onSelectMode = state::selectEditorMode,
                onOpenCatalog = state::openCatalog,
                onToggleClearances = state::toggleClearances,
                onInspectCollision = state::inspectCollision,
                onOpenEditModule = state::editDefaultModuleFromPlanta,
                onExportPdf = state::openPdfPreview
            )
        }

        AppScreen.ALZADO_2D -> {
            Alzado2DScreen(
                projectTitle = state.activeProjectTitle,
                projectSubtitle = editorSubtitle,
                onBack = state::leaveEditor,
                onSelectMode = state::selectEditorMode,
                onOpenCatalog = state::openCatalog,
                onOpenClearances = state::openClearances,
                onOpenEditModule = state::editModuleFromElevation,
                onExportPdf = state::openPdfPreview
            )
        }

        AppScreen.VISTA_3D -> {
            Vista3DScreen(
                projectTitle = state.activeProjectTitle,
                projectSubtitle = editorSubtitle,
                hasCollision = previewHasCollision,
                onBack = state::leaveEditor,
                onSelectMode = state::selectEditorMode,
                onOpenCatalog = state::openCatalog,
                onOpenClearances = state::openClearances,
                onInspectCollision = state::inspectCollision,
                onExportPdf = state::openPdfPreview
            )
        }

        AppScreen.CATALOGO_MODULOS -> {
            CatalogoModulosScreen(
                onClose = state::closeCatalog,
                onSelectModule = { module, resolvedName ->
                    state.selectCatalogModule(
                        resolvedName = resolvedName,
                        widthCm = module.defaultWidthCm,
                        depthCm = module.defaultDepthCm,
                        heightCm = module.defaultHeightCm
                    )
                }
            )
        }

        AppScreen.EDITAR_MODULO -> {
            EditarModuloSheetScreen(
                moduleName = state.selectedModuleName,
                initialWidthText = state.selectedModuleWidthText,
                initialDepthText = state.selectedModuleDepthText,
                initialHeightText = state.selectedModuleHeightText,
                initialOpening = state.selectedModuleOpening,
                onClose = state::closeModuleEditor,
                onDelete = state::closeModuleEditor,
                onDuplicate = state::closeModuleEditor,
                onApply = state::applyModuleEdits
            )
        }

        AppScreen.VISTA_PREVIA_PDF -> {
            VistaPreviaPdfScreen(
                projectTitle = state.activeProjectTitle,
                workshopName = state.workshopName,
                workshopContact = state.workshopContact,
                hasCollision = previewHasCollision,
                onBack = state::closePdfPreview
            )
        }
    }
}
