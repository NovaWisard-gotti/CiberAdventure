package pe.edu.ciberadventure.data.repository

import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.FinalMission
import pe.edu.ciberadventure.data.local.entity.FinalMissionAttempt
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.domain.logic.ScoringEngine

class MissionRepository(private val db: AppDatabase, private val coordinator: GameplayCoordinator) {

    private val dao = db.missionDao()

    suspend fun getAllQuestions(): List<FinalMission> = dao.getAllQuestions().sortedBy { it.orderIndex }

    fun newSessionId(): Long = System.currentTimeMillis()

    suspend fun submitAnswer(
        userId: Long,
        sessionId: Long,
        question: FinalMission,
        selectedOptionIndex: Int
    ): GameplayCoordinator.AttemptResult {
        val isCorrect = selectedOptionIndex == question.correctOptionIndex
        dao.insertAttempt(
            FinalMissionAttempt(
                userId = userId,
                missionQuestionId = question.missionQuestionId,
                sessionId = sessionId,
                selectedOptionIndex = selectedOptionIndex,
                isCorrect = isCorrect
            )
        )
        return coordinator.registerContentAttempt(
            userId, ModuleKeys.MISSION, isCorrect,
            pointsOverride = ScoringEngine.pointsForMissionQuestion(isCorrect)
        )
    }

    suspend fun finishSession(userId: Long, sessionId: Long): GameplayCoordinator.AttemptResult {
        val attempts = dao.getAttemptsForSession(userId, sessionId)
        val correct = attempts.count { it.isCorrect }
        return coordinator.registerMissionCompleted(userId, correct, attempts.size)
    }

    /** Resumen (aciertos, total) de una sesión ya respondida, leído directamente de la base de datos. */
    suspend fun sessionSummary(userId: Long, sessionId: Long): Pair<Int, Int> {
        val attempts = dao.getAttemptsForSession(userId, sessionId)
        return attempts.count { it.isCorrect } to attempts.size
    }
}
