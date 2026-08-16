package pe.edu.ciberadventure.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import pe.edu.ciberadventure.data.local.seed.AcademySeed
import pe.edu.ciberadventure.data.local.seed.BadgeSeed
import pe.edu.ciberadventure.data.local.seed.CyberSeed
import pe.edu.ciberadventure.data.local.seed.MessageSeed
import pe.edu.ciberadventure.data.local.seed.MissionSeed
import pe.edu.ciberadventure.data.local.seed.NewsSeed
import pe.edu.ciberadventure.data.local.seed.PasswordSeed
import pe.edu.ciberadventure.data.local.seed.PermissionSeed
import pe.edu.ciberadventure.data.local.seed.PrivacySeed

/**
 * Verifica que el contenido semilla cumple exactamente las cantidades
 * exigidas por la especificación y que cada ítem es internamente consistente
 * (índices de respuesta correcta dentro de rango, opciones no vacías, etc.).
 * Esto evita que un futuro cambio de contenido rompa silenciosamente el juego.
 */
class SeedContentTest {

    @Test
    fun `hay exactamente 35 escenarios de privacidad`() {
        assertEquals(35, PrivacySeed.list().size)
    }

    @Test
    fun `hay exactamente 25 mensajes`() {
        assertEquals(25, MessageSeed.list().size)
    }

    @Test
    fun `hay exactamente 20 noticias`() {
        assertEquals(20, NewsSeed.list().size)
    }

    @Test
    fun `hay exactamente 20 retos de contraseñas`() {
        assertEquals(20, PasswordSeed.list().size)
    }

    @Test
    fun `hay exactamente 18 escenarios de permisos`() {
        assertEquals(18, PermissionSeed.list().size)
    }

    @Test
    fun `hay exactamente 15 escenarios de convivencia`() {
        assertEquals(15, CyberSeed.list().size)
    }

    @Test
    fun `hay exactamente 10 preguntas de mision final`() {
        assertEquals(10, MissionSeed.list().size)
    }

    @Test
    fun `hay exactamente 10 insignias`() {
        assertEquals(10, BadgeSeed.list().size)
    }

    @Test
    fun `hay exactamente 7 modulos de academia`() {
        assertEquals(7, AcademySeed.modules().size)
    }

    @Test
    fun `todos los escenarios de privacidad tienen un indice de respuesta correcta valido`() {
        PrivacySeed.list().forEach { scenario ->
            assertTrue(
                "Escenario '${scenario.situationText}' tiene correctOptionIndex fuera de rango",
                scenario.correctOptionIndex in scenario.options.indices
            )
            assertTrue("Escenario debe tener al menos 2 opciones", scenario.options.size >= 2)
        }
    }

    @Test
    fun `todos los escenarios de convivencia tienen un indice de respuesta correcta valido`() {
        CyberSeed.list().forEach { scenario ->
            assertTrue(scenario.correctOptionIndex in scenario.options.indices)
        }
    }

    @Test
    fun `todas las preguntas de mision tienen un indice de respuesta correcta valido`() {
        MissionSeed.list().forEach { question ->
            assertTrue(question.correctOptionIndex in question.options.indices)
        }
    }

    @Test
    fun `los retos de contraseñas tienen al menos un dato prohibido definido`() {
        PasswordSeed.list().forEach { challenge ->
            assertTrue("Reto '${challenge.promptText}' no define datos a evitar", challenge.forbiddenHints.isNotEmpty())
        }
    }

    @Test
    fun `las claves de los modulos de academia son unicas`() {
        val keys = AcademySeed.modules().map { it.key }
        assertEquals(keys.size, keys.toSet().size)
    }

    @Test
    fun `las claves de las insignias son unicas`() {
        val keys = BadgeSeed.list().map { it.key }
        assertEquals(keys.size, keys.toSet().size)
    }

    @Test
    fun `el modulo de mision requiere mas puntos que cualquier otro modulo para desbloquearse`() {
        val modules = AcademySeed.modules()
        val mission = modules.first { it.key == "MISSION" }
        val others = modules.filter { it.key != "MISSION" }
        assertTrue(others.all { it.minPointsToUnlock <= mission.minPointsToUnlock })
    }

    @Test
    fun `hay al menos un mensaje riesgoso y al menos uno legitimo`() {
        val messages = MessageSeed.list()
        assertTrue(messages.any { it.isRisky })
        assertTrue(messages.any { !it.isRisky })
    }

    @Test
    fun `hay al menos una noticia falsa y al menos una verosimil`() {
        val news = NewsSeed.list()
        assertTrue(news.any { it.isFake })
        assertTrue(news.any { !it.isFake })
    }
}
