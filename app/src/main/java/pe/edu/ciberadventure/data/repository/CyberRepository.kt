package pe.edu.ciberadventure.data.repository

import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.CyberAttempt
import pe.edu.ciberadventure.data.local.entity.CyberScenario
import pe.edu.ciberadventure.data.local.seed.ModuleKeys

class CyberRepository(private val db: AppDatabase, private val coordinator: GameplayCoordinator) {

    private val dao = db.cyberDao()

    suspend fun getAllScenarios(): List<CyberScenario> = dao.getAllScenarios()

    suspend fun getNextScenario(userId: Long): CyberScenario? {
        val attempted = dao.getAttemptedScenarioIds(userId).toSet()
        return dao.getAllScenarios().firstOrNull { it.scenarioId !in attempted }
    }

    suspend fun submitAttempt(userId: Long, scenarioId: Long, selectedOptionIndex: Int): GameplayCoordinator.AttemptResult {
        val scenario = dao.getScenario(scenarioId) ?: return GameplayCoordinator.AttemptResult(0, emptyList())
        val isCorrect = selectedOptionIndex == scenario.correctOptionIndex
        dao.insertAttempt(CyberAttempt(userId = userId, scenarioId = scenarioId, selectedOptionIndex = selectedOptionIndex, isCorrect = isCorrect))
        return coordinator.registerContentAttempt(userId, ModuleKeys.CYBER, isCorrect)
    }

    suspend fun stats(userId: Long): Pair<Int, Int> = dao.countAttempts(userId) to dao.countCorrect(userId)
}
