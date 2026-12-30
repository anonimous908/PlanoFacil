package com.ztrene.planofacil.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import com.ztrene.planofacil.model.EditorMode
import com.ztrene.planofacil.model.HomeTab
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
 * Contenido raíz de la app. Conecta las 11 pantallas únicamente con la navegación pura
 * definida en [PlanoFacilAppState].
 */
@Composable
internal fun PlanoFacilApp() {
    val state = rememberPlanoFacilAppState()

    BackHandler(enabled = state.canNavigateBack) {
        state.goBack()
    }

    when (val destination = state.currentDestination) {
        AppDestination.Onboarding -> {
            UsuarioNuevoScreen(
                onGetStarted = state::finishOnboarding
            )
        }

        is AppDestination.Home -> {
            when (destination.tab) {
                HomeTab.PROJECTS -> {
                    MisProyectosScreen(
                        onOpenProject = { state.openEditor(EditorMode.PLAN_2D) },
                        onNewPlan = state::openNewPlan,
                        onSelectTab = state::selectHomeTab
                    )
                }

                HomeTab.TEMPLATES -> {
                    PlantillasScreen(
                        onUseTemplate = { state.openEditor(EditorMode.PLAN_2D) },
                        onNewPlan = state::openNewPlan,
                        onSelectTab = state::selectHomeTab
                    )
                }

                HomeTab.SETTINGS -> {
                    AjustesScreen(
                        onSelectTab = state::selectHomeTab
                    )
                }
            }
        }

        is AppDestination.NewPlan -> {
            NuevoPlanoScreen(
                onClose = state::goBack,
                onCreatePlan = { state.openEditor(EditorMode.PLAN_2D) }
            )
        }

        is AppDestination.Editor -> {
            EditorDestinationContent(
                destination = destination,
                state = state
            )
        }
    }
}

@Composable
private fun EditorDestinationContent(
    destination: AppDestination.Editor,
    state: PlanoFacilAppState
) {
    when (destination.overlay) {
        EditorOverlay.MODULE_CATALOG -> {
            CatalogoModulosScreen(
                onClose = state::closeOverlay,
                onSelectModule = { state.openOverlay(EditorOverlay.EDIT_MODULE) }
            )
        }

        EditorOverlay.EDIT_MODULE -> {
            EditarModuloSheetScreen(
                onClose = state::closeOverlay,
                onDelete = state::closeOverlay,
                onApply = state::closeOverlay
            )
        }

        EditorOverlay.PDF_PREVIEW -> {
            VistaPreviaPdfScreen(
                onBack = state::closeOverlay
            )
        }

        null -> {
            when (destination.mode) {
                EditorMode.PLAN_2D -> {
                    EditorPlantaScreen(
                        onBack = state::leaveEditor,
                        onSelectMode = state::selectEditorMode,
                        onOpenCatalog = { state.openOverlay(EditorOverlay.MODULE_CATALOG) },
                        onOpenEditModule = { state.openOverlay(EditorOverlay.EDIT_MODULE) },
                        onExportPdf = { state.openOverlay(EditorOverlay.PDF_PREVIEW) }
                    )
                }

                EditorMode.ELEVATION_2D -> {
                    Alzado2DScreen(
                        onBack = state::leaveEditor,
                        onSelectMode = state::selectEditorMode,
                        onOpenCatalog = { state.openOverlay(EditorOverlay.MODULE_CATALOG) },
                        onOpenClearances = { state.selectEditorMode(EditorMode.PLAN_2D) },
                        onOpenEditModule = { state.openOverlay(EditorOverlay.EDIT_MODULE) },
                        onExportPdf = { state.openOverlay(EditorOverlay.PDF_PREVIEW) }
                    )
                }

                EditorMode.VIEW_3D -> {
                    Vista3DScreen(
                        onBack = state::leaveEditor,
                        onSelectMode = state::selectEditorMode,
                        onOpenCatalog = { state.openOverlay(EditorOverlay.MODULE_CATALOG) },
                        onOpenClearances = { state.selectEditorMode(EditorMode.PLAN_2D) },
                        onOpenEditModule = { state.openOverlay(EditorOverlay.EDIT_MODULE) },
                        onExportPdf = { state.openOverlay(EditorOverlay.PDF_PREVIEW) }
                    )
                }
            }
        }
    }
}
