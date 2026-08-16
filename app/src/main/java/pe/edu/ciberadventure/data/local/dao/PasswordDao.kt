package pe.edu.ciberadventure.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.entity.PasswordAttempt
import pe.edu.ciberadventure.data.local.entity.PasswordChallenge

@Dao
interface PasswordDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertChallenges(challenges: List<PasswordChallenge>)

    @Query("SELECT COUNT(*) FROM password_challenge")
    suspend fun countChallenges(): Int

    @Query("SELECT * FROM password_challenge ORDER BY difficulty ASC, challengeId ASC")
    suspend fun getAllChallenges(): List<PasswordChallenge>

    @Query("SELECT * FROM password_challenge WHERE challengeId = :id")
    suspend fun getChallenge(id: Long): PasswordChallenge?

    @Insert
    suspend fun insertAttempt(attempt: PasswordAttempt): Long

    @Query("SELECT * FROM password_attempt WHERE userId = :userId ORDER BY timestamp DESC")
    fun observeAttempts(userId: Long): Flow<List<PasswordAttempt>>

    @Query("SELECT challengeId FROM password_attempt WHERE userId = :userId")
    suspend fun getAttemptedChallengeIds(userId: Long): List<Long>

    @Query("SELECT COUNT(*) FROM password_attempt WHERE userId = :userId")
    suspend fun countAttempts(userId: Long): Int

    @Query("SELECT COUNT(*) FROM password_attempt WHERE userId = :userId AND passed = 1")
    suspend fun countPassed(userId: Long): Int
}
