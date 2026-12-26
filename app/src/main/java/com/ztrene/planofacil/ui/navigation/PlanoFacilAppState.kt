package com.ztrene.planofacil.ui.navigation

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.mapSaver
import androidx.compose.runtime.setValue
import com.ztrene.planofacil.ui.editor.catalog.DoorOpeningOption
import com.ztrene.planofacil.ui.editor.chrome.EditorMode

internal enum class AppScreen {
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

internal data class PlanoFacilDefaults(
    val projectTitle: String,
    val unit: String,
    val moduleName: String,
    val fridgeName: String,
    val workshopName: String,
    val workshopContact: String
)

private val editorScreens = setOf(
    AppScreen.EDITOR_PLANTA,
    AppScreen.ALZADO_2D,
    AppScreen.VISTA_3D
)

private const val DEFAULT_MODULE_WIDTH_CM = "80"
private const val DEFAULT_MODULE_DEPTH_CM = "60"
private const val DEFAULT_MODULE_HEIGHT_CM = "85"

/**
 * Estado y transiciones de navegación de la app.
 *
 * Mantener las transiciones aquí permite probarlas sin UI y evita que
 * [MainActivity] conozca las pantallas o sus callbacks.
 */
@Stable
internal class PlanoFacilAppState(
    private val defaults: PlanoFacilDefaults,
    initialScreen: AppScreen = AppScreen.ONBOARDING,
    initialLastEditorScreen: AppScreen = AppScreen.EDITOR_PLANTA,
    initialProjectTitle: String = defaults.projectTitle,
    initialUnit: String = defaults.unit,
    initialShowClearances: Boolean = false,
    initialWorkshopName: String = defaults.workshopName,
    initialWorkshopContact: String = defaults.workshopContact,
    initialModuleName: String = defaults.moduleName,
    initialModuleWidth: String = DEFAULT_MODULE_WIDTH_CM,
    initialModuleDepth: String = DEFAULT_MODULE_DEPTH_CM,
    initialModuleHeight: String = DEFAULT_MODULE_HEIGHT_CM,
    initialModuleOpening: DoorOpeningOption = DoorOpeningOption.DEG_90
) {
    var currentScreen by mutableStateOf(initialScreen)
        private set
    var lastEditorScreen by mutableStateOf(initialLastEditorScreen)
        private set
    var activeProjectTitle by mutableStateOf(initialProjectTitle)
        private set
    var activeUnit by mutableStateOf(initialUnit)
        private set
    var showClearances by mutableStateOf(initialShowClearances)
        private set
    var workshopName by mutableStateOf(initialWorkshopName)
        private set
    var workshopContact by mutableStateOf(initialWorkshopContact)
        private set
    var selectedModuleName by mutableStateOf(initialModuleName)
        private set
    var selectedModuleWidthText by mutableStateOf(initialModuleWidth)
        private set
    var selectedModuleDepthText by mutableStateOf(initialModuleDepth)
        private set
    var selectedModuleHeightText by mutableStateOf(initialModuleHeight)
        private set
    var selectedModuleOpening by mutableStateOf(initialModuleOpening)
        private set

    val canNavigateBack: Boolean
        get() = currentScreen != AppScreen.ONBOARDING && currentScreen != AppScreen.PROYECTOS

    fun finishOnboarding() {
        currentScreen = AppScreen.PROYECTOS
    }

    fun selectHomeTab(tabIndex: Int) {
        currentScreen = when (tabIndex) {
            0 -> AppScreen.PROYECTOS
            1 -> AppScreen.PLANTILLAS
            else -> AppScreen.AJUSTES
        }
    }

    fun openProject(projectName: String) {
        if (projectName.isNotBlank()) {
            activeProjectTitle = projectName
        }
        lastEditorScreen = AppScreen.EDITOR_PLANTA
        currentScreen = AppScreen.EDITOR_PLANTA
    }

    fun startNewPlan() {
        currentScreen = AppScreen.NUEVO_PLANO
    }

    fun cancelNewPlan() {
        currentScreen = AppScreen.PROYECTOS
    }

    fun createNewPlan(unit: String) {
        if (unit.isNotBlank()) {
            activeUnit = unit
        }
        activeProjectTitle = defaults.projectTitle
        lastEditorScreen = AppScreen.EDITOR_PLANTA
        currentScreen = AppScreen.EDITOR_PLANTA
    }

    fun selectEditorMode(mode: EditorMode) {
        val target = when (mode) {
            EditorMode.PLANTA_2D -> AppScreen.EDITOR_PLANTA
            EditorMode.ALZADO_2D -> AppScreen.ALZADO_2D
            EditorMode.VISTA_3D -> AppScreen.VISTA_3D
        }
        lastEditorScreen = target
        currentScreen = target
    }

    fun openCatalog() {
        checkEditorScreen()
        lastEditorScreen = currentScreen
        currentScreen = AppScreen.CATALOGO_MODULOS
    }

    fun closeCatalog() {
        currentScreen = lastEditorScreen
    }

    fun toggleClearances() {
        showClearances = !showClearances
    }

    fun openClearances() {
        showClearances = true
        lastEditorScreen = AppScreen.EDITOR_PLANTA
        currentScreen = AppScreen.EDITOR_PLANTA
    }

    fun inspectCollision() {
        checkEditorScreen()
        lastEditorScreen = currentScreen
        selectedModuleName = defaults.fridgeName
        selectedModuleWidthText = "80"
        selectedModuleDepthText = "70"
        selectedModuleHeightText = "180"
        selectedModuleOpening = DoorOpeningOption.DEG_90
        currentScreen = AppScreen.EDITAR_MODULO
    }

    fun editDefaultModuleFromPlanta() {
        lastEditorScreen = AppScreen.EDITOR_PLANTA
        selectedModuleName = defaults.moduleName
        selectedModuleWidthText = "80"
        selectedModuleDepthText = "35"
        selectedModuleHeightText = "70"
        selectedModuleOpening = DoorOpeningOption.DEG_90
        currentScreen = AppScreen.EDITAR_MODULO
    }

    fun editModuleFromElevation(widthCm: Int, heightCm: Int) {
        lastEditorScreen = AppScreen.ALZADO_2D
        selectedModuleName = defaults.moduleName
        selectedModuleWidthText = widthCm.toString()
        selectedModuleDepthText = "35"
        selectedModuleHeightText = heightCm.toString()
        selectedModuleOpening = DoorOpeningOption.DEG_90
        currentScreen = AppScreen.EDITAR_MODULO
    }

    fun selectCatalogModule(
        resolvedName: String,
        widthCm: Int,
        depthCm: Int,
        heightCm: Int
    ) {
        selectedModuleName = resolvedName
        selectedModuleWidthText = widthCm.toString()
        selectedModuleDepthText = depthCm.toString()
        selectedModuleHeightText = heightCm.toString()
        selectedModuleOpening = DoorOpeningOption.DEG_90
        currentScreen = AppScreen.EDITAR_MODULO
    }

    fun applyModuleEdits(
        widthText: String,
        depthText: String,
        heightText: String,
        opening: DoorOpeningOption
    ) {
        selectedModuleWidthText = widthText
        selectedModuleDepthText = depthText
        selectedModuleHeightText = heightText
        selectedModuleOpening = opening
        currentScreen = lastEditorScreen
    }

    fun closeModuleEditor() {
        currentScreen = lastEditorScreen
    }

    fun openPdfPreview() {
        checkEditorScreen()
        lastEditorScreen = currentScreen
        currentScreen = AppScreen.VISTA_PREVIA_PDF
    }

    fun closePdfPreview() {
        currentScreen = lastEditorScreen
    }

    fun leaveEditor() {
        currentScreen = AppScreen.PROYECTOS
    }

    fun updateWorkshopHeader(name: String, contact: String) {
        workshopName = name
        workshopContact = contact
    }

    fun goBack() {
        if (!canNavigateBack) return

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
            AppScreen.PROYECTOS -> currentScreen
        }
    }

    private fun checkEditorScreen() {
        check(currentScreen in editorScreens) {
            "La acción requiere estar en el editor, no en $currentScreen"
        }
    }

    companion object {
        private const val KEY_CURRENT_SCREEN = "currentScreen"
        private const val KEY_LAST_EDITOR_SCREEN = "lastEditorScreen"
        private const val KEY_PROJECT_TITLE = "projectTitle"
        private const val KEY_UNIT = "unit"
        private const val KEY_SHOW_CLEARANCES = "showClearances"
        private const val KEY_WORKSHOP_NAME = "workshopName"
        private const val KEY_WORKSHOP_CONTACT = "workshopContact"
        private const val KEY_MODULE_NAME = "moduleName"
        private const val KEY_MODULE_WIDTH = "moduleWidth"
        private const val KEY_MODULE_DEPTH = "moduleDepth"
        private const val KEY_MODULE_HEIGHT = "moduleHeight"
        private const val KEY_MODULE_OPENING = "moduleOpening"

        /**
         * Permite que `rememberSaveable` conserve el estado al rotar la
         * pantalla o cuando Android recrea la actividad.
         */
        fun saver(defaults: PlanoFacilDefaults) = mapSaver(
            save = { state ->
                mapOf(
                    KEY_CURRENT_SCREEN to state.currentScreen.name,
                    KEY_LAST_EDITOR_SCREEN to state.lastEditorScreen.name,
                    KEY_PROJECT_TITLE to state.activeProjectTitle,
                    KEY_UNIT to state.activeUnit,
                    KEY_SHOW_CLEARANCES to state.showClearances,
                    KEY_WORKSHOP_NAME to state.workshopName,
                    KEY_WORKSHOP_CONTACT to state.workshopContact,
                    KEY_MODULE_NAME to state.selectedModuleName,
                    KEY_MODULE_WIDTH to state.selectedModuleWidthText,
                    KEY_MODULE_DEPTH to state.selectedModuleDepthText,
                    KEY_MODULE_HEIGHT to state.selectedModuleHeightText,
                    KEY_MODULE_OPENING to state.selectedModuleOpening.name
                )
            },
            restore = { saved ->
                PlanoFacilAppState(
                    defaults = defaults,
                    initialScreen = enumFromName(
                        saved[KEY_CURRENT_SCREEN] as? String,
                        AppScreen.ONBOARDING
                    ),
                    initialLastEditorScreen = enumFromName(
                        saved[KEY_LAST_EDITOR_SCREEN] as? String,
                        AppScreen.EDITOR_PLANTA
                    ),
                    initialProjectTitle = saved[KEY_PROJECT_TITLE] as? String
                        ?: defaults.projectTitle,
                    initialUnit = saved[KEY_UNIT] as? String ?: defaults.unit,
                    initialShowClearances = saved[KEY_SHOW_CLEARANCES] as? Boolean ?: false,
                    initialWorkshopName = saved[KEY_WORKSHOP_NAME] as? String
                        ?: defaults.workshopName,
                    initialWorkshopContact = saved[KEY_WORKSHOP_CONTACT] as? String
                        ?: defaults.workshopContact,
                    initialModuleName = saved[KEY_MODULE_NAME] as? String
                        ?: defaults.moduleName,
                    initialModuleWidth = saved[KEY_MODULE_WIDTH] as? String
                        ?: DEFAULT_MODULE_WIDTH_CM,
                    initialModuleDepth = saved[KEY_MODULE_DEPTH] as? String
                        ?: DEFAULT_MODULE_DEPTH_CM,
                    initialModuleHeight = saved[KEY_MODULE_HEIGHT] as? String
                        ?: DEFAULT_MODULE_HEIGHT_CM,
                    initialModuleOpening = enumFromName(
                        saved[KEY_MODULE_OPENING] as? String,
                        DoorOpeningOption.DEG_90
                    )
                )
            }
        )

        private inline fun <reified T : Enum<T>> enumFromName(name: String?, fallback: T): T =
            name?.let { runCatching { enumValueOf<T>(it) }.getOrNull() } ?: fallback
    }
}
