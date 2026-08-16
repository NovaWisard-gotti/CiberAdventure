package pe.edu.ciberadventure.data.repository

import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.PrivacyAttempt
import pe.edu.ciberadventure.data.local.entity.PrivacyScenario
import pe.edu.ciberadventure.data.local.seed.ModuleKeys

class PrivacyRepository(private val db: AppDatabase, private val coordinator: GameplayCoordinator) {

    private val dao = db.privacyDao()

    suspend fun getAllScenarios(): List<PrivacyScenario> = dao.getAllScenarios()

    /** Siguiente escenario no respondido todavía por este usuario (o null si ya respondió todos). */
    suspend fun getNextScenario(userId: Long): PrivacyScenario? {
        val attempted = dao.getAttemptedScenarioIds(userId).toSet()
        return dao.getAllScenarios().firstOrNull { it.scenarioId !in attempted }
    }

    suspend fun submitAttempt(userId: Long, scenarioId: Long, selectedOptionIndex: Int): GameplayCoordinator.AttemptResult {
        val scenario = dao.getScenario(scenarioId) ?: return GameplayCoordinator.AttemptResult(0, emptyList())
        val isCorrect = selectedOptionIndex == scenario.correctOptionIndex
        dao.insertAttempt(
            PrivacyAttempt(userId = userId, scenarioId = scenarioId, selectedOptionIndex = selectedOptionIndex, isCorrect = isCorrect)
        )
        return coordinator.registerContentAttempt(userId, ModuleKeys.PRIVACY, isCorrect)
    }

    suspend fun stats(userId: Long): Pair<Int, Int> = dao.countAttempts(userId) to dao.countCorrect(userId)
}
