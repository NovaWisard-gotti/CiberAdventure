package pe.edu.ciberadventure.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import pe.edu.ciberadventure.domain.logic.PasswordStrengthEvaluator

/** Pruebas del motor real del medidor de contraseñas (lógica de dominio pura). */
class PasswordStrengthEvaluatorTest {

    @Test
    fun `contraseña vacía obtiene puntaje cero y no aprueba`() {
        val result = PasswordStrengthEvaluator.evaluate("", minLength = 8, forbiddenHints = emptyList())
        assertEquals(0, result.score)
        assertFalse(result.passed)
    }

    @Test
    fun `contraseña fuerte con todos los criterios aprueba`() {
        val result = PasswordStrengthEvaluator.evaluate("Az7\$vLmQ2!", minLength = 8, forbiddenHints = listOf("mateo", "rocky"))
        assertTrue(result.hasUpper)
        assertTrue(result.hasLower)
        assertTrue(result.hasDigit)
        assertTrue(result.hasSymbol)
        assertTrue(result.meetsMinLength)
        assertEquals(100, result.score)
        assertTrue(result.passed)
    }

    @Test
    fun `contraseña que contiene un dato prohibido nunca aprueba, sin importar su complejidad`() {
        val result = PasswordStrengthEvaluator.evaluate("Mateo2014!", minLength = 8, forbiddenHints = listOf("mateo", "2014"))
        assertTrue(result.containsForbiddenData)
        assertFalse(result.passed)
    }

    @Test
    fun `la detección de datos prohibidos no distingue mayúsculas de minúsculas`() {
        val result = PasswordStrengthEvaluator.evaluate("ROCKY123!", minLength = 8, forbiddenHints = listOf("rocky"))
        assertTrue(result.containsForbiddenData)
    }

    @Test
    fun `contraseña corta no cumple longitud mínima aunque sea compleja`() {
        val result = PasswordStrengthEvaluator.evaluate("Az7\$v", minLength = 8, forbiddenHints = emptyList())
        assertFalse(result.meetsMinLength)
        assertFalse(result.passed)
    }

    @Test
    fun `solo letras minúsculas obtiene puntaje bajo`() {
        val result = PasswordStrengthEvaluator.evaluate("abcdefgh", minLength = 8, forbiddenHints = emptyList())
        assertEquals(40, result.score) // minúsculas + longitud mínima = 2 criterios de 5
        assertFalse(result.passed)
    }

    @Test
    fun `las etiquetas de fortaleza son consistentes con los rangos de puntaje`() {
        assertEquals("Muy débil", PasswordStrengthEvaluator.label(0))
        assertEquals("Débil", PasswordStrengthEvaluator.label(20))
        assertEquals("Regular", PasswordStrengthEvaluator.label(40))
        assertEquals("Fuerte", PasswordStrengthEvaluator.label(60))
        assertEquals("Muy fuerte", PasswordStrengthEvaluator.label(80))
    }

    @Test
    fun `el puntaje nunca es negativo incluso con dato prohibido y contraseña débil`() {
        val result = PasswordStrengthEvaluator.evaluate("ana", minLength = 8, forbiddenHints = listOf("ana"))
        assertTrue(result.score >= 0)
    }
}
