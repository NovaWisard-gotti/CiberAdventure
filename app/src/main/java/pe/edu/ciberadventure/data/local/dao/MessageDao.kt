package pe.edu.ciberadventure.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.entity.FakeMessage
import pe.edu.ciberadventure.data.local.entity.MessageAttempt

@Dao
interface MessageDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMessages(messages: List<FakeMessage>)

    @Query("SELECT COUNT(*) FROM fake_message")
    suspend fun countMessages(): Int

    @Query("SELECT * FROM fake_message ORDER BY difficulty ASC, messageId ASC")
    suspend fun getAllMessages(): List<FakeMessage>

    @Query("SELECT * FROM fake_message WHERE messageId = :id")
    suspend fun getMessage(id: Long): FakeMessage?

    @Insert
    suspend fun insertAttempt(attempt: MessageAttempt): Long

    @Query("SELECT * FROM message_attempt WHERE userId = :userId ORDER BY timestamp DESC")
    fun observeAttempts(userId: Long): Flow<List<MessageAttempt>>

    @Query("SELECT messageId FROM message_attempt WHERE userId = :userId")
    suspend fun getAttemptedMessageIds(userId: Long): List<Long>

    @Query("SELECT COUNT(*) FROM message_attempt WHERE userId = :userId")
    suspend fun countAttempts(userId: Long): Int

    @Query("SELECT COUNT(*) FROM message_attempt WHERE userId = :userId AND isCorrect = 1")
    suspend fun countCorrect(userId: Long): Int
}
