package com.ztrene.planofacil.ui.navigation

import androidx.compose.runtime.saveable.SaverScope
import com.ztrene.planofacil.ui.editor.catalog.DoorOpeningOption
import com.ztrene.planofacil.ui.editor.chrome.EditorMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlanoFacilAppStateTest {
    private val defaults = PlanoFacilDefaults(
        projectTitle = "Proyecto sin título",
        unit = "cm",
        moduleName = "Alacena",
        fridgeName = "Refrigerador",
        workshopName = "Taller de ejemplo",
        workshopContact = "Tel. 55 0000 0000"
    )

    private fun newState() = PlanoFacilAppState(defaults)

    @Test
    fun onboarding_cannot_go_back_and_finishes_in_projects() {
        val state = newState()

        assertEquals(AppScreen.ONBOARDING, state.currentScreen)
        assertFalse(state.canNavigateBack)

        state.goBack()
        assertEquals(AppScreen.ONBOARDING, state.currentScreen)

        state.finishOnboarding()
        assertEquals(AppScreen.PROYECTOS, state.currentScreen)
        assertFalse(state.canNavigateBack)
    }

    @Test
    fun home_tabs_map_to_their_screen() {
        val state = newState()
        state.finishOnboarding()

        state.selectHomeTab(0)
        assertEquals(AppScreen.PROYECTOS, state.currentScreen)

        state.selectHomeTab(1)
        assertEquals(AppScreen.PLANTILLAS, state.currentScreen)

        state.selectHomeTab(2)
        assertEquals(AppScreen.AJUSTES, state.currentScreen)
        assertTrue(state.canNavigateBack)
    }

    @Test
    fun opening_project_updates_title_only_when_not_blank() {
        val state = newState()

        state.openProject("   ")
        assertEquals(defaults.projectTitle, state.activeProjectTitle)
        assertEquals(AppScreen.EDITOR_PLANTA, state.currentScreen)
        assertEquals(AppScreen.EDITOR_PLANTA, state.lastEditorScreen)

        state.openProject("Cocina integral")
        assertEquals("Cocina integral", state.activeProjectTitle)
    }

    @Test
    fun editor_modes_update_current_and_last_editor_screen() {
        val state = newState()
        state.openProject("Cocina")

        state.selectEditorMode(EditorMode.ALZADO_2D)
        assertEquals(AppScreen.ALZADO_2D, state.currentScreen)
        assertEquals(AppScreen.ALZADO_2D, state.lastEditorScreen)

        state.selectEditorMode(EditorMode.VISTA_3D)
        assertEquals(AppScreen.VISTA_3D, state.currentScreen)
        assertEquals(AppScreen.VISTA_3D, state.lastEditorScreen)

        state.selectEditorMode(EditorMode.PLANTA_2D)
        assertEquals(AppScreen.EDITOR_PLANTA, state.currentScreen)
        assertEquals(AppScreen.EDITOR_PLANTA, state.lastEditorScreen)
    }

    @Test
    fun catalog_returns_to_the_editor_that_opened_it() {
        val state = newState()
        state.openProject("Cocina")
        state.selectEditorMode(EditorMode.VISTA_3D)

        state.openCatalog()
        assertEquals(AppScreen.CATALOGO_MODULOS, state.currentScreen)
        assertEquals(AppScreen.VISTA_3D, state.lastEditorScreen)
        assertTrue(state.canNavigateBack)

        state.goBack()
        assertEquals(AppScreen.VISTA_3D, state.currentScreen)
        assertEquals(AppScreen.VISTA_3D, state.lastEditorScreen)
    }

    @Test
    fun selecting_catalog_module_prefills_draft_and_apply_returns_to_origin() {
        val state = newState()
        state.openProject("Cocina")
        state.selectEditorMode(EditorMode.ALZADO_2D)
        state.openCatalog()

        state.selectCatalogModule(
            resolvedName = "Refrigerador",
            widthCm = 80,
            depthCm = 70,
            heightCm = 180
        )

        assertEquals(AppScreen.EDITAR_MODULO, state.currentScreen)
        assertEquals("Refrigerador", state.selectedModuleName)
        assertEquals("80", state.selectedModuleWidthText)
        assertEquals("70", state.selectedModuleDepthText)
        assertEquals("180", state.selectedModuleHeightText)
        assertEquals(DoorOpeningOption.DEG_90, state.selectedModuleOpening)

        state.applyModuleEdits(
            widthText = "90",
            depthText = "75",
            heightText = "185",
            opening = DoorOpeningOption.SLIDING
        )

        assertEquals(AppScreen.ALZADO_2D, state.currentScreen)
        assertEquals("90", state.selectedModuleWidthText)
        assertEquals("75", state.selectedModuleDepthText)
        assertEquals("185", state.selectedModuleHeightText)
        assertEquals(DoorOpeningOption.SLIDING, state.selectedModuleOpening)
    }

    @Test
    fun collision_inspection_opens_fridge_and_returns_to_origin() {
        val state = newState()
        state.openProject("Cocina")
        state.selectEditorMode(EditorMode.VISTA_3D)

        state.inspectCollision()

        assertEquals(AppScreen.EDITAR_MODULO, state.currentScreen)
        assertEquals(AppScreen.VISTA_3D, state.lastEditorScreen)
        assertEquals(defaults.fridgeName, state.selectedModuleName)
        assertEquals("80", state.selectedModuleWidthText)
        assertEquals("70", state.selectedModuleDepthText)
        assertEquals("180", state.selectedModuleHeightText)
        assertEquals(DoorOpeningOption.DEG_90, state.selectedModuleOpening)

        state.closeModuleEditor()
        assertEquals(AppScreen.VISTA_3D, state.currentScreen)
    }

    @Test
    fun new_plan_applies_unit_and_returns_to_projects_when_cancelled() {
        val state = newState()
        state.finishOnboarding()
        state.openProject("Proyecto anterior")
        state.startNewPlan()

        assertEquals(AppScreen.NUEVO_PLANO, state.currentScreen)
        state.cancelNewPlan()
        assertEquals(AppScreen.PROYECTOS, state.currentScreen)

        state.startNewPlan()
        state.createNewPlan(unit = "m")
        assertEquals(AppScreen.EDITOR_PLANTA, state.currentScreen)
        assertEquals(AppScreen.EDITOR_PLANTA, state.lastEditorScreen)
        assertEquals("m", state.activeUnit)
        assertEquals(defaults.projectTitle, state.activeProjectTitle)
    }

    @Test
    fun clearances_are_enabled_when_opening_from_an_elevation_or_3d_view() {
        val state = newState()
        state.openProject("Cocina")
        state.selectEditorMode(EditorMode.VISTA_3D)

        state.openClearances()

        assertTrue(state.showClearances)
        assertEquals(AppScreen.EDITOR_PLANTA, state.currentScreen)
        assertEquals(AppScreen.EDITOR_PLANTA, state.lastEditorScreen)

        state.toggleClearances()
        assertFalse(state.showClearances)
    }

    @Test
    fun pdf_preview_returns_to_its_originating_editor() {
        val state = newState()
        state.openProject("Cocina")
        state.selectEditorMode(EditorMode.ALZADO_2D)

        state.openPdfPreview()
        assertEquals(AppScreen.VISTA_PREVIA_PDF, state.currentScreen)
        assertEquals(AppScreen.ALZADO_2D, state.lastEditorScreen)

        state.closePdfPreview()
        assertEquals(AppScreen.ALZADO_2D, state.currentScreen)
    }

    @Test
    fun workshop_header_update_is_stored_in_state() {
        val state = newState()

        state.updateWorkshopHeader(name = "Taller Azul", contact = "Tel. 55 1111 2222")

        assertEquals("Taller Azul", state.workshopName)
        assertEquals("Tel. 55 1111 2222", state.workshopContact)
    }

    @Test
    fun go_back_from_editor_returns_to_projects_and_disables_handler() {
        val state = newState()
        state.openProject("Cocina")

        state.goBack()

        assertEquals(AppScreen.PROYECTOS, state.currentScreen)
        assertFalse(state.canNavigateBack)
    }

    @Test
    fun saver_round_trip_preserves_navigation_and_draft_state() {
        val original = newState()
        original.finishOnboarding()
        original.openProject("Cocina")
        original.selectEditorMode(EditorMode.ALZADO_2D)
        original.editModuleFromElevation(widthCm = 120, heightCm = 90)
        original.applyModuleEdits(
            widthText = "120",
            depthText = "35",
            heightText = "95",
            opening = DoorOpeningOption.SLIDING
        )
        original.toggleClearances()
        original.updateWorkshopHeader(name = "Taller Azul", contact = "Tel. 55 1111 2222")

        val saver = PlanoFacilAppState.saver(defaults)
        val scope = object : SaverScope {
            override fun canBeSaved(value: Any): Boolean = true
        }
        val saved = with(saver) { with(scope) { save(original) } }
        val restored = saver.restore(requireNotNull(saved))

        requireNotNull(restored)
        assertEquals(original.currentScreen, restored.currentScreen)
        assertEquals(original.lastEditorScreen, restored.lastEditorScreen)
        assertEquals(original.activeProjectTitle, restored.activeProjectTitle)
        assertEquals(original.activeUnit, restored.activeUnit)
        assertEquals(original.showClearances, restored.showClearances)
        assertEquals(original.workshopName, restored.workshopName)
        assertEquals(original.workshopContact, restored.workshopContact)
        assertEquals(original.selectedModuleName, restored.selectedModuleName)
        assertEquals(original.selectedModuleWidthText, restored.selectedModuleWidthText)
        assertEquals(original.selectedModuleDepthText, restored.selectedModuleDepthText)
        assertEquals(original.selectedModuleHeightText, restored.selectedModuleHeightText)
        assertEquals(original.selectedModuleOpening, restored.selectedModuleOpening)
    }
}
