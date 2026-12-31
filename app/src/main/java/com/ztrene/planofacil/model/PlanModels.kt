package com.ztrene.planofacil.model

/** Pestañas principales de la barra inferior del Home. */
enum class HomeTab {
    PROJECTS,
    TEMPLATES,
    SETTINGS
}

/** Unidades de medida mostradas en los selectores de UI. */
enum class MeasurementUnit(val symbol: String) {
    CM("cm"),
    M("m"),
    MM("mm"),
    IN("in")
}

/** Vistas principales del editor de planos. */
enum class EditorMode {
    PLAN_2D,
    ELEVATION_2D,
    VIEW_3D
}

/** Tipo de apertura de puerta en la hoja de edición de módulo. */
enum class DoorOpeningOption {
    DEG_90,
    DEG_110,
    SLIDING
}
