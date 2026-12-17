package com.ztrene.planofacil

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.ztrene.planofacil.ui.designsystem.component.HomeBottomBar
import com.ztrene.planofacil.ui.editor.alzado.Alzado2DScreen
import com.ztrene.planofacil.ui.editor.catalog.CatalogoModulosScreen
import com.ztrene.planofacil.ui.editor.catalog.EditarModuloSheetScreen
import com.ztrene.planofacil.ui.editor.iso3d.Vista3DScreen
import com.ztrene.planofacil.ui.editor.planta.EditorPlantaScreen
import com.ztrene.planofacil.ui.export.VistaPreviaPdfScreen
import com.ztrene.planofacil.ui.home.projects.MisProyectosScreen
import com.ztrene.planofacil.ui.home.settings.AjustesScreen
import com.ztrene.planofacil.ui.home.templates.PlantillasScreen
import com.ztrene.planofacil.ui.onboarding.UsuarioNuevoScreen
import androidx.compose.material3.MaterialTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoMotion
import com.ztrene.planofacil.ui.designsystem.theme.rememberReduceMotion

private enum class DemoScreen {
    USUARIO_NUEVO,
    HOME,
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
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            PlanoFacilTheme {
                PlanoFacilDemoPrototype()
            }
        }
    }
}

@Composable
private fun PlanoFacilDemoPrototype() {
    var currentName by rememberSaveable { mutableStateOf(DemoScreen.USUARIO_NUEVO.name) }
    var homeTab by rememberSaveable { mutableIntStateOf(0) }
    val current = DemoScreen.valueOf(currentName)
    val reduceMotion = rememberReduceMotion()
    val homeStateHolder = rememberSaveableStateHolder()

    fun goTo(next: DemoScreen) {
        currentName = next.name
    }

    fun handleHomeTab(tabIndex: Int) {
        homeTab = tabIndex.coerceIn(0, 2)
        if (current != DemoScreen.HOME) {
            currentName = DemoScreen.HOME.name
        }
    }

    fun handleModeSwitch(modeIndex: Int) {
        currentName = when (modeIndex) {
            0 -> DemoScreen.EDITOR_PLANTA
            1 -> DemoScreen.ALZADO_2D
            else -> DemoScreen.VISTA_3D
        }.name
    }

    fun handleBottomTab(tabIndex: Int) {
        when (tabIndex) {
            0 -> currentName = DemoScreen.EDITOR_PLANTA.name
            1 -> goTo(DemoScreen.CATALOGO_MODULOS)
            2 -> goTo(DemoScreen.EDITAR_MODULO)
            3 -> goTo(DemoScreen.VISTA_PREVIA_PDF)
        }
    }

    BackHandler(
        enabled = !(current == DemoScreen.HOME && homeTab == 0) &&
            current != DemoScreen.USUARIO_NUEVO
    ) {
        when (current) {
            DemoScreen.HOME -> homeTab = 0
            DemoScreen.CATALOGO_MODULOS,
            DemoScreen.EDITAR_MODULO,
            DemoScreen.VISTA_PREVIA_PDF -> currentName = DemoScreen.EDITOR_PLANTA.name
            else -> currentName = DemoScreen.HOME.name
        }
    }

    AnimatedContent(
        targetState = current,
        transitionSpec = {
            if (reduceMotion) {
                fadeIn(tween(PlanoMotion.REDUCED_MS)) togetherWith
                    fadeOut(tween(PlanoMotion.REDUCED_MS))
            } else {
                (
                    fadeIn(tween(PlanoMotion.SCREEN_MS)) +
                        slideInVertically(tween(PlanoMotion.SCREEN_MS)) { it / 28 }
                    ) togetherWith fadeOut(tween(PlanoMotion.EXIT_MS))
            }
        },
        label = "pantallas"
    ) { screen ->
        when (screen) {
            DemoScreen.USUARIO_NUEVO -> UsuarioNuevoScreen(
                onGetStarted = {
                    homeTab = 0
                    currentName = DemoScreen.HOME.name
                }
            )

            DemoScreen.HOME -> {
                Scaffold(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    bottomBar = {
                        HomeBottomBar(
                            selectedTab = homeTab,
                            onSelectTab = ::handleHomeTab
                        )
                    }
                ) { homePadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = homePadding.calculateBottomPadding())
                    ) {
                        Crossfade(
                            targetState = homeTab,
                            animationSpec = if (reduceMotion) snap() else tween(110),
                            label = "homeTabs"
                        ) { activeTab ->
                            homeStateHolder.SaveableStateProvider(key = "home_tab_$activeTab") {
                                when (activeTab) {
                                    0 -> MisProyectosScreen(
                                        onOpenProject = { goTo(DemoScreen.EDITOR_PLANTA) },
                                        onNewPlan = { goTo(DemoScreen.EDITOR_PLANTA) },
                                        onSelectHomeTab = ::handleHomeTab,
                                        showBottomBar = false
                                    )

                                    1 -> PlantillasScreen(
                                        onSelectTemplate = { goTo(DemoScreen.EDITOR_PLANTA) },
                                        onNewPlan = { goTo(DemoScreen.EDITOR_PLANTA) },
                                        onSelectHomeTab = ::handleHomeTab,
                                        showBottomBar = false
                                    )

                                    else -> AjustesScreen(
                                        onSelectHomeTab = ::handleHomeTab,
                                        showBottomBar = false
                                    )
                                }
                            }
                        }
                    }
                }
            }

            DemoScreen.EDITOR_PLANTA -> EditorPlantaScreen(
                onHome = {
                    homeTab = 0
                    currentName = DemoScreen.HOME.name
                },
                onSelectMode = ::handleModeSwitch,
                onSelectTab = ::handleBottomTab,
                onAddModule = { goTo(DemoScreen.CATALOGO_MODULOS) },
                onOpenEditSheet = { goTo(DemoScreen.EDITAR_MODULO) }
            )

            DemoScreen.ALZADO_2D -> Alzado2DScreen(
                onHome = {
                    homeTab = 0
                    currentName = DemoScreen.HOME.name
                },
                onSelectMode = ::handleModeSwitch,
                onSelectTab = ::handleBottomTab
            )

            DemoScreen.VISTA_3D -> Vista3DScreen(
                onHome = {
                    homeTab = 0
                    currentName = DemoScreen.HOME.name
                },
                onSelectMode = ::handleModeSwitch,
                onSelectTab = ::handleBottomTab
            )

            DemoScreen.CATALOGO_MODULOS -> CatalogoModulosScreen(
                onBack = { currentName = DemoScreen.EDITOR_PLANTA.name },
                onSelectModule = { currentName = DemoScreen.EDITOR_PLANTA.name }
            )

            DemoScreen.EDITAR_MODULO -> EditarModuloSheetScreen(
                onClose = { currentName = DemoScreen.EDITOR_PLANTA.name }
            )

            DemoScreen.VISTA_PREVIA_PDF -> VistaPreviaPdfScreen(
                onBack = { currentName = DemoScreen.EDITOR_PLANTA.name }
            )
        }
    }
}
