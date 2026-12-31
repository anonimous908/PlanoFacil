package com.ztrene.planofacil.ui.navigation

import androidx.compose.runtime.saveable.SaverScope
import com.ztrene.planofacil.model.EditorMode
import com.ztrene.planofacil.model.HomeTab
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PlanoFacilAppStateTest {

    @Test
    fun startsAtOnboardingWithoutBackNavigation() {
        val state = PlanoFacilAppState()

        assertEquals(AppDestination.Onboarding, state.currentDestination)
        assertFalse(state.canNavigateBack)

        state.goBack()
        assertEquals(AppDestination.Onboarding, state.currentDestination)
    }

    @Test
    fun finishOnboardingOpensProjectsHome() {
        val state = PlanoFacilAppState()

        state.finishOnboarding()

        assertEquals(AppDestination.Home(HomeTab.PROJECTS), state.currentDestination)
        assertFalse(state.canNavigateBack)
    }

    @Test
    fun homeTabsSwitchAndBackReturnsToProjects() {
        val state = PlanoFacilAppState()
        state.finishOnboarding()

        state.selectHomeTab(HomeTab.TEMPLATES)
        assertEquals(AppDestination.Home(HomeTab.TEMPLATES), state.currentDestination)
        assertTrue(state.canNavigateBack)

        state.selectHomeTab(HomeTab.SETTINGS)
        assertEquals(AppDestination.Home(HomeTab.SETTINGS), state.currentDestination)

        state.goBack()
        assertEquals(AppDestination.Home(HomeTab.PROJECTS), state.currentDestination)
        assertFalse(state.canNavigateBack)
    }

    @Test
    fun newPlanPreservesOriginTabOnBackAndEditorTransition() {
        val state = PlanoFacilAppState()
        state.finishOnboarding()
        state.selectHomeTab(HomeTab.TEMPLATES)

        state.openNewPlan()
        assertEquals(AppDestination.NewPlan(originTab = HomeTab.TEMPLATES), state.currentDestination)
        assertTrue(state.canNavigateBack)

        state.goBack()
        assertEquals(AppDestination.Home(HomeTab.TEMPLATES), state.currentDestination)

        state.openNewPlan()
        state.openEditor(EditorMode.PLAN_2D)
        assertEquals(
            AppDestination.Editor(
                mode = EditorMode.PLAN_2D,
                overlay = null,
                originTab = HomeTab.TEMPLATES
            ),
            state.currentDestination
        )

        state.leaveEditor()
        assertEquals(AppDestination.Home(HomeTab.TEMPLATES), state.currentDestination)
    }

    @Test
    fun editorModesAndOverlaysNavigateCleanly() {
        val state = PlanoFacilAppState()
        state.finishOnboarding()
        state.openEditor()

        state.selectEditorMode(EditorMode.ELEVATION_2D)
        assertEquals(
            AppDestination.Editor(mode = EditorMode.ELEVATION_2D, overlay = null),
            state.currentDestination
        )

        state.openOverlay(EditorOverlay.MODULE_CATALOG)
        assertEquals(
            AppDestination.Editor(
                mode = EditorMode.ELEVATION_2D,
                overlay = EditorOverlay.MODULE_CATALOG
            ),
            state.currentDestination
        )

        state.openOverlay(EditorOverlay.EDIT_MODULE)
        assertEquals(
            AppDestination.Editor(
                mode = EditorMode.ELEVATION_2D,
                overlay = EditorOverlay.EDIT_MODULE
            ),
            state.currentDestination
        )

        state.goBack()
        assertEquals(
            AppDestination.Editor(mode = EditorMode.ELEVATION_2D, overlay = null),
            state.currentDestination
        )

        state.openOverlay(EditorOverlay.PDF_PREVIEW)
        state.closeOverlay()
        assertEquals(
            AppDestination.Editor(mode = EditorMode.ELEVATION_2D, overlay = null),
            state.currentDestination
        )

        state.selectEditorMode(EditorMode.VIEW_3D)
        state.goBack()
        assertEquals(AppDestination.Home(HomeTab.PROJECTS), state.currentDestination)
    }

    @Test
    fun invalidTransitionsAreIgnored() {
        val state = PlanoFacilAppState()

        state.selectHomeTab(HomeTab.SETTINGS)
        state.openNewPlan()
        state.openEditor()
        state.openOverlay(EditorOverlay.PDF_PREVIEW)
        assertEquals(AppDestination.Onboarding, state.currentDestination)

        state.finishOnboarding()
        state.openOverlay(EditorOverlay.MODULE_CATALOG)
        state.selectEditorMode(EditorMode.VIEW_3D)
        assertEquals(AppDestination.Home(HomeTab.PROJECTS), state.currentDestination)
    }

    @Test
    fun saverRoundTripsAllDestinationsAndHandlesCorruptInput() {
        val saverScope = SaverScope { true }
        val destinations = listOf(
            AppDestination.Onboarding,
            AppDestination.Home(HomeTab.SETTINGS),
            AppDestination.NewPlan(originTab = HomeTab.TEMPLATES),
            AppDestination.Editor(
                mode = EditorMode.ELEVATION_2D,
                overlay = EditorOverlay.PDF_PREVIEW,
                originTab = HomeTab.TEMPLATES
            )
        )

        destinations.forEach { expected ->
            val original = PlanoFacilAppState(initialDestination = expected)
            val saved = with(PlanoFacilAppState.Saver) { saverScope.save(original) }
            assertNotNull(saved)
            val restored = PlanoFacilAppState.Saver.restore(saved!!)
            assertNotNull(restored)
            assertEquals(expected, restored!!.currentDestination)
        }

        val fallback = PlanoFacilAppState.Saver.restore(
            listOf("kind", "UNKNOWN", "home_tab", "INVALID")
        )
        assertNotNull(fallback)
        assertEquals(AppDestination.Onboarding, fallback!!.currentDestination)
    }
}
