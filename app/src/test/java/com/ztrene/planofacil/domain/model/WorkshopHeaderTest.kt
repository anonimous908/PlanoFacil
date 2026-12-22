package com.ztrene.planofacil.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class WorkshopHeaderTest {

    @Test
    fun monogram_usesFirstTwoWordInitialsInUppercase() {
        val header = WorkshopHeader(name = "Carpintería Moderna", contact = "Tel. 55 1234 5678")
        assertEquals("CM", header.monogram())
    }

    @Test
    fun monogram_usesFirstTwoLettersForSingleWordName() {
        val header = WorkshopHeader(name = "ztrene", contact = "")
        assertEquals("ZT", header.monogram())
    }

    @Test
    fun monogram_fallsBackWhenNameIsBlankOrPunctuationOnly() {
        assertEquals("PF", WorkshopHeader(name = "   ", contact = "").monogram())
        assertEquals("PF", WorkshopHeader(name = "---", contact = "").monogram())
    }

    @Test
    fun monogram_ignoresExtraSpacesAndLeadingSymbols() {
        val header = WorkshopHeader(name = "  #Taller   Roble  Sur ", contact = "")
        assertEquals("TR", header.monogram())
    }

    @Test
    fun sanitized_trimsFieldsAndRestoresDefaultNameWhenBlank() {
        val cleaned = WorkshopHeader(name = "   ", contact = "  Tel.  55 9999  ")
            .sanitized(defaultName = "Carpintería Moderna")

        assertEquals("Carpintería Moderna", cleaned.name)
        assertEquals("Tel. 55 9999", cleaned.contact)
    }

    @Test
    fun formattedContactLine_joinsContactAndPlanCodeWithoutDanglingSeparator() {
        val withContact = WorkshopHeader(name = "Taller", contact = "Tel. 55 1234 5678")
        assertEquals("Tel. 55 1234 5678 · Plano #042", withContact.formattedContactLine("Plano #042"))

        val withoutContact = WorkshopHeader(name = "Taller", contact = "   ")
        assertEquals("Plano #042", withoutContact.formattedContactLine("Plano #042"))
    }
}
