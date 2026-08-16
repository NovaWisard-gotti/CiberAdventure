package pe.edu.ciberadventure.domain.logic

/**
 * Reglas de puntaje y niveles. Lógica pura y testeable: no depende de Room
 * ni de Android. Se evitan mecánicas de castigo: una respuesta incorrecta
 * nunca resta puntos, solo no otorga los puntos de acierto.
 */
object ScoringEngine {

    const val POINTS_PER_CORRECT = 10
    const val POINTS_PER_LESSON = 5
    const val POINTS_PER_MISSION_CORRECT = 15

    /** Puntos por un intento correcto/incorrecto de un reto normal (quiz, escenario, etc.). */
    fun pointsForAttempt(isCorrect: Boolean): Int = if (isCorrect) POINTS_PER_CORRECT else 0

    fun pointsForLessonCompleted(): Int = POINTS_PER_LESSON

    fun pointsForMissionQuestion(isCorrect: Boolean): Int = if (isCorrect) POINTS_PER_MISSION_CORRECT else 0

    /**
     * Nivel del jugador según puntos totales. Cada 50 puntos se sube un
     * nivel, empezando en el nivel 1 (nunca se puede bajar de nivel).
     */
    fun levelForPoints(totalPoints: Int): Int {
        if (totalPoints < 0) return 1
        return (totalPoints / 50) + 1
    }

    /** Puntos que faltan para el siguiente nivel (para barras de progreso). */
    fun pointsToNextLevel(totalPoints: Int): Int {
        val currentLevel = levelForPoints(totalPoints)
        val nextLevelThreshold = currentLevel * 50
        return (nextLevelThreshold - totalPoints).coerceAtLeast(0)
    }

    /** Porcentaje de aciertos (0..100), evitando división entre cero. */
    fun accuracyPercent(correct: Int, total: Int): Int {
        if (total <= 0) return 0
        return ((correct.toDouble() / total.toDouble()) * 100).toInt().coerceIn(0, 100)
    }
}
