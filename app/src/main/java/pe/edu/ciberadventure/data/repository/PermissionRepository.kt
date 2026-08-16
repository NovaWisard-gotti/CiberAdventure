package pe.edu.ciberadventure.data.repository

import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.PermissionAttempt
import pe.edu.ciberadventure.data.local.entity.PermissionScenario
import pe.edu.ciberadventure.data.local.seed.ModuleKeys

class PermissionRepository(private val db: AppDatabase, private val coordinator: GameplayCoordinator) {

    private val dao = db.permissionDao()

    suspend fun getAllScenarios(): List<PermissionScenario> = dao.getAllScenarios()

    suspend fun getNextScenario(userId: Long): PermissionScenario? {
        val attempted = dao.getAttemptedScenarioIds(userId).toSet()
        return dao.getAllScenarios().firstOrNull { it.scenarioId !in attempted }
    }

    suspend fun submitAttempt(userId: Long, scenarioId: Long, userJudgedJustified: Boolean): GameplayCoordinator.AttemptResult {
        val scenario = dao.getScenario(scenarioId) ?: return GameplayCoordinator.AttemptResult(0, emptyList())
        val isCorrect = userJudgedJustified == scenario.isJustified
        dao.insertAttempt(PermissionAttempt(userId = userId, scenarioId = scenarioId, userJudgedJustified = userJudgedJustified, isCorrect = isCorrect))
        return coordinator.registerContentAttempt(userId, ModuleKeys.PERMISSIONS, isCorrect)
    }

    suspend fun stats(userId: Long): Pair<Int, Int> = dao.countAttempts(userId) to dao.countCorrect(userId)
}
