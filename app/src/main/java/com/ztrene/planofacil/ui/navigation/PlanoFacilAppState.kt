package com.ztrene.planofacil.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.mapSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.ztrene.planofacil.model.EditorMode
import com.ztrene.planofacil.model.HomeTab

/**
 * Estado de navegación pura entre las 11 pantallas de PlanoFácil.
 * No gestiona datos de negocio ni borradores de dominio.
 */
@Stable
internal class PlanoFacilAppState(
    initialDestination: AppDestination = AppDestination.Onboarding
) {
    var currentDestination: AppDestination by mutableStateOf(initialDestination)
        private set

    val canNavigateBack: Boolean
        get() = previousDestinationOrNull() != null

    fun finishOnboarding() {
        if (currentDestination != AppDestination.Onboarding) return
        currentDestination = AppDestination.Home(HomeTab.PROJECTS)
    }

    fun selectHomeTab(tab: HomeTab) {
        if (currentDestination !is AppDestination.Home) return
        currentDestination = AppDestination.Home(tab)
    }

    fun openNewPlan() {
        val home = currentDestination as? AppDestination.Home ?: return
        currentDestination = AppDestination.NewPlan(originTab = home.tab)
    }

    fun openEditor(mode: EditorMode = EditorMode.PLAN_2D) {
        val originTab = when (val destination = currentDestination) {
            is AppDestination.Home -> destination.tab
            is AppDestination.NewPlan -> destination.originTab
            else -> return
        }
        currentDestination = AppDestination.Editor(
            mode = mode,
            overlay = null,
            originTab = originTab
        )
    }

    fun selectEditorMode(mode: EditorMode) {
        val editor = currentDestination as? AppDestination.Editor ?: return
        currentDestination = editor.copy(mode = mode, overlay = null)
    }

    fun openOverlay(overlay: EditorOverlay) {
        val editor = currentDestination as? AppDestination.Editor ?: return
        currentDestination = editor.copy(overlay = overlay)
    }

    fun closeOverlay() {
        val editor = currentDestination as? AppDestination.Editor ?: return
        if (editor.overlay == null) return
        currentDestination = editor.copy(overlay = null)
    }

    fun leaveEditor() {
        val editor = currentDestination as? AppDestination.Editor ?: return
        currentDestination = AppDestination.Home(editor.originTab)
    }

    fun goBack() {
        previousDestinationOrNull()?.let { previous ->
            currentDestination = previous
        }
    }

    private fun previousDestinationOrNull(): AppDestination? = when (val destination = currentDestination) {
        AppDestination.Onboarding -> null
        is AppDestination.Home -> if (destination.tab == HomeTab.PROJECTS) {
            null
        } else {
            AppDestination.Home(HomeTab.PROJECTS)
        }
        is AppDestination.NewPlan -> AppDestination.Home(destination.originTab)
        is AppDestination.Editor -> if (destination.overlay != null) {
            destination.copy(overlay = null)
        } else {
            AppDestination.Home(destination.originTab)
        }
    }

    private enum class SavedKind {
        ONBOARDING,
        HOME,
        NEW_PLAN,
        EDITOR
    }

    private enum class SaveKey(val id: String) {
        KIND("kind"),
        HOME_TAB("home_tab"),
        EDITOR_MODE("editor_mode"),
        EDITOR_OVERLAY("editor_overlay")
    }

    companion object {
        val Saver: Saver<PlanoFacilAppState, Any> = mapSaver(
            save = { state ->
                when (val destination = state.currentDestination) {
                    AppDestination.Onboarding -> mapOf(
                        SaveKey.KIND.id to SavedKind.ONBOARDING.name
                    )

                    is AppDestination.Home -> mapOf(
                        SaveKey.KIND.id to SavedKind.HOME.name,
                        SaveKey.HOME_TAB.id to destination.tab.name
                    )

                    is AppDestination.NewPlan -> mapOf(
                        SaveKey.KIND.id to SavedKind.NEW_PLAN.name,
                        SaveKey.HOME_TAB.id to destination.originTab.name
                    )

                    is AppDestination.Editor -> buildMap {
                        put(SaveKey.KIND.id, SavedKind.EDITOR.name)
                        put(SaveKey.HOME_TAB.id, destination.originTab.name)
                        put(SaveKey.EDITOR_MODE.id, destination.mode.name)
                        destination.overlay?.let { put(SaveKey.EDITOR_OVERLAY.id, it.name) }
                    }
                }
            },
            restore = { saved ->
                val kind = SavedKind.entries.findByName(
                    name = saved[SaveKey.KIND.id] as? String,
                    fallback = SavedKind.ONBOARDING
                )
                val tab = HomeTab.entries.findByName(
                    name = saved[SaveKey.HOME_TAB.id] as? String,
                    fallback = HomeTab.PROJECTS
                )
                val destination = when (kind) {
                    SavedKind.ONBOARDING -> AppDestination.Onboarding
                    SavedKind.HOME -> AppDestination.Home(tab)
                    SavedKind.NEW_PLAN -> AppDestination.NewPlan(originTab = tab)
                    SavedKind.EDITOR -> AppDestination.Editor(
                        mode = EditorMode.entries.findByName(
                            name = saved[SaveKey.EDITOR_MODE.id] as? String,
                            fallback = EditorMode.PLAN_2D
                        ),
                        overlay = EditorOverlay.entries.findByNameOrNull(
                            saved[SaveKey.EDITOR_OVERLAY.id] as? String
                        ),
                        originTab = tab
                    )
                }
                PlanoFacilAppState(initialDestination = destination)
            }
        )

        private fun <T : Enum<T>> List<T>.findByName(name: String?, fallback: T): T =
            findByNameOrNull(name) ?: fallback

        private fun <T : Enum<T>> List<T>.findByNameOrNull(name: String?): T? =
            firstOrNull { it.name == name }
    }
}

@Composable
internal fun rememberPlanoFacilAppState(): PlanoFacilAppState = rememberSaveable(
    saver = PlanoFacilAppState.Saver
) {
    PlanoFacilAppState()
}
