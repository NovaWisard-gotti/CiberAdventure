package pe.edu.ciberadventure.data.repository

import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.PasswordAttempt
import pe.edu.ciberadventure.data.local.entity.PasswordChallenge
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.domain.logic.PasswordStrengthEvaluator
import pe.edu.ciberadventure.domain.logic.PasswordStrengthResult

class PasswordRepository(private val db: AppDatabase, private val coordinator: GameplayCoordinator) {

    private val dao = db.passwordDao()

    suspend fun getAllChallenges(): List<PasswordChallenge> = dao.getAllChallenges()

    suspend fun getNextChallenge(userId: Long): PasswordChallenge? {
        val attempted = dao.getAttemptedChallengeIds(userId).toSet()
        return dao.getAllChallenges().firstOrNull { it.challengeId !in attempted }
    }

    /** Evalúa la contraseña en vivo, SIN guardar nada todavía (para el medidor mientras el usuario escribe). */
    fun evaluateLive(password: String, challenge: PasswordChallenge): PasswordStrengthResult =
        PasswordStrengthEvaluator.evaluate(password, challenge.minLength, challenge.forbiddenHints)

    /**
     * Confirma el intento: por privacidad, NO se guarda el texto de la
     * contraseña, solo sus métricas derivadas.
     */
    suspend fun submitAttempt(userId: Long, challengeId: Long, password: String): GameplayCoordinator.AttemptResult {
        val challenge = dao.getChallenge(challengeId) ?: return GameplayCoordinator.AttemptResult(0, emptyList())
        val result = PasswordStrengthEvaluator.evaluate(password, challenge.minLength, challenge.forbiddenHints)
        dao.insertAttempt(
            PasswordAttempt(
                userId = userId,
                challengeId = challengeId,
                passwordLength = password.length,
                strengthScore = result.score,
                containedForbiddenData = result.containsForbiddenData,
                passed = result.passed
            )
        )
        return coordinator.registerContentAttempt(userId, ModuleKeys.PASSWORD, result.passed)
    }

    suspend fun stats(userId: Long): Pair<Int, Int> = dao.countAttempts(userId) to dao.countPassed(userId)
}
