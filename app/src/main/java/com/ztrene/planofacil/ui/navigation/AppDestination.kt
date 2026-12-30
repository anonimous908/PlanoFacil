package com.ztrene.planofacil.ui.navigation

import androidx.compose.runtime.Immutable
import com.ztrene.planofacil.model.EditorMode
import com.ztrene.planofacil.model.HomeTab

/** Superposiciones disponibles encima del editor activo. */
internal enum class EditorOverlay {
    MODULE_CATALOG,
    EDIT_MODULE,
    PDF_PREVIEW
}

/** Contrato cerrado de destinos navegables de la app. */
@Immutable
internal sealed interface AppDestination {
    data object Onboarding : AppDestination

    data class Home(
        val tab: HomeTab = HomeTab.PROJECTS
    ) : AppDestination

    data class NewPlan(
        val originTab: HomeTab = HomeTab.PROJECTS
    ) : AppDestination

    data class Editor(
        val mode: EditorMode = EditorMode.PLAN_2D,
        val overlay: EditorOverlay? = null,
        val originTab: HomeTab = HomeTab.PROJECTS
    ) : AppDestination
}
