package com.ztrene.planofacil.domain.model

import java.util.Locale

/**
 * Datos de membrete del taller mostrados en el encabezado del PDF exportado.
 * Lógica pura sin dependencias de Android para pruebas unitarias directas.
 */
data class WorkshopHeader(
    val name: String,
    val contact: String
) {
    /**
     * Genera un monograma de 1 a 2 caracteres en mayúsculas a partir del nombre del taller.
     */
    fun monogram(fallback: String = DEFAULT_MONOGRAM): String {
        val tokens = name
            .trim()
            .split(WHITESPACE_REGEX)
            .map { token -> token.filter(Char::isLetterOrDigit) }
            .filter(String::isNotEmpty)

        val raw = when {
            tokens.isEmpty() -> fallback
            tokens.size == 1 -> tokens[0].take(2)
            else -> "${tokens[0].first()}${tokens[1].first()}"
        }

        return raw.uppercase(Locale.getDefault()).ifBlank { fallback }
    }

    /**
     * Limpia espacios sobrantes y aplica nombre por defecto si el usuario deja el campo vacío.
     */
    fun sanitized(defaultName: String): WorkshopHeader {
        val cleanName = name.trim().replace(WHITESPACE_REGEX, " ").ifBlank { defaultName.trim() }
        val cleanContact = contact.trim().replace(WHITESPACE_REGEX, " ")
        return WorkshopHeader(name = cleanName, contact = cleanContact)
    }

    /**
     * Formatea la sublínea de contacto junto al folio del plano sin separadores colgantes.
     */
    fun formattedContactLine(planCode: String): String {
        val cleanContact = contact.trim()
        val cleanCode = planCode.trim()
        return when {
            cleanContact.isNotEmpty() && cleanCode.isNotEmpty() -> "$cleanContact · $cleanCode"
            cleanContact.isNotEmpty() -> cleanContact
            else -> cleanCode
        }
    }

    companion object {
        const val DEFAULT_MONOGRAM = "PF"
        private val WHITESPACE_REGEX = Regex("\\s+")
    }
}
