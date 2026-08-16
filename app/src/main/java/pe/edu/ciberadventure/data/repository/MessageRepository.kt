package pe.edu.ciberadventure.data.repository

import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.FakeMessage
import pe.edu.ciberadventure.data.local.entity.MessageAttempt
import pe.edu.ciberadventure.data.local.seed.ModuleKeys

class MessageRepository(private val db: AppDatabase, private val coordinator: GameplayCoordinator) {

    private val dao = db.messageDao()

    suspend fun getAllMessages(): List<FakeMessage> = dao.getAllMessages()

    suspend fun getNextMessage(userId: Long): FakeMessage? {
        val attempted = dao.getAttemptedMessageIds(userId).toSet()
        return dao.getAllMessages().firstOrNull { it.messageId !in attempted }
    }

    suspend fun submitAttempt(userId: Long, messageId: Long, userJudgedRisky: Boolean): GameplayCoordinator.AttemptResult {
        val message = dao.getMessage(messageId) ?: return GameplayCoordinator.AttemptResult(0, emptyList())
        val isCorrect = userJudgedRisky == message.isRisky
        dao.insertAttempt(MessageAttempt(userId = userId, messageId = messageId, userJudgedRisky = userJudgedRisky, isCorrect = isCorrect))
        return coordinator.registerContentAttempt(userId, ModuleKeys.MESSAGES, isCorrect)
    }

    suspend fun stats(userId: Long): Pair<Int, Int> = dao.countAttempts(userId) to dao.countCorrect(userId)
}
