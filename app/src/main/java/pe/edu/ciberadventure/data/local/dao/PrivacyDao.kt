package pe.edu.ciberadventure.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.entity.PrivacyAttempt
import pe.edu.ciberadventure.data.local.entity.PrivacyScenario

@Dao
interface PrivacyDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertScenarios(scenarios: List<PrivacyScenario>)

    @Query("SELECT COUNT(*) FROM privacy_scenario")
    suspend fun countScenarios(): Int

    @Query("SELECT * FROM privacy_scenario ORDER BY difficulty ASC, scenarioId ASC")
    suspend fun getAllScenarios(): List<PrivacyScenario>

    @Query("SELECT * FROM privacy_scenario WHERE scenarioId = :id")
    suspend fun getScenario(id: Long): PrivacyScenario?

    @Insert
    suspend fun insertAttempt(attempt: PrivacyAttempt): Long

    @Query("SELECT * FROM privacy_attempt WHERE userId = :userId ORDER BY timestamp DESC")
    fun observeAttempts(userId: Long): Flow<List<PrivacyAttempt>>

    @Query("SELECT scenarioId FROM privacy_attempt WHERE userId = :userId")
    suspend fun getAttemptedScenarioIds(userId: Long): List<Long>

    @Query("SELECT COUNT(*) FROM privacy_attempt WHERE userId = :userId")
    suspend fun countAttempts(userId: Long): Int

    @Query("SELECT COUNT(*) FROM privacy_attempt WHERE userId = :userId AND isCorrect = 1")
    suspend fun countCorrect(userId: Long): Int
}
