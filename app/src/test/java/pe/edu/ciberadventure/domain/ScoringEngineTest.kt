package pe.edu.ciberadventure.domain

import org.junit.Assert.assertEquals
import org.junit.Test
import pe.edu.ciberadventure.domain.logic.ScoringEngine

class ScoringEngineTest {

    @Test
    fun `respuesta correcta otorga los puntos base`() {
        assertEquals(ScoringEngine.POINTS_PER_CORRECT, ScoringEngine.pointsForAttempt(true))
    }

    @Test
    fun `respuesta incorrecta nunca resta puntos, otorga cero`() {
        assertEquals(0, ScoringEngine.pointsForAttempt(false))
    }

    @Test
    fun `completar una lección otorga puntos fijos`() {
        assertEquals(ScoringEngine.POINTS_PER_LESSON, ScoringEngine.pointsForLessonCompleted())
    }

    @Test
    fun `pregunta de mision correcta otorga mas puntos que un reto normal`() {
        val missionPoints = ScoringEngine.pointsForMissionQuestion(true)
        assertEquals(ScoringEngine.POINTS_PER_MISSION_CORRECT, missionPoints)
        assert(missionPoints > ScoringEngine.POINTS_PER_CORRECT)
    }

    @Test
    fun `nivel 1 para cero o pocos puntos`() {
        assertEquals(1, ScoringEngine.levelForPoints(0))
        assertEquals(1, ScoringEngine.levelForPoints(49))
    }

    @Test
    fun `sube de nivel cada 50 puntos`() {
        assertEquals(2, ScoringEngine.levelForPoints(50))
        assertEquals(3, ScoringEngine.levelForPoints(100))
        assertEquals(5, ScoringEngine.levelForPoints(203))
    }

    @Test
    fun `puntos negativos nunca bajan del nivel 1 (caso límite)`() {
        assertEquals(1, ScoringEngine.levelForPoints(-10))
    }

    @Test
    fun `puntos para siguiente nivel se calculan correctamente`() {
        assertEquals(20, ScoringEngine.pointsToNextLevel(30)) // nivel 1 (0-49) -> necesita llegar a 50
        assertEquals(50, ScoringEngine.pointsToNextLevel(50)) // justo al subir a nivel 2, faltan 50 para el nivel 3
    }

    @Test
    fun `porcentaje de acierto evita division entre cero`() {
        assertEquals(0, ScoringEngine.accuracyPercent(correct = 0, total = 0))
    }

    @Test
    fun `porcentaje de acierto se calcula correctamente para casos normales`() {
        assertEquals(50, ScoringEngine.accuracyPercent(correct = 5, total = 10))
        assertEquals(100, ScoringEngine.accuracyPercent(correct = 10, total = 10))
    }

    @Test
    fun `porcentaje de acierto queda acotado entre 0 y 100`() {
        val percent = ScoringEngine.accuracyPercent(correct = 12, total = 10) // caso anómalo defensivo
        assertEquals(100, percent)
    }
}
