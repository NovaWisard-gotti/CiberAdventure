package pe.edu.ciberadventure.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.entity.CyberAttempt
import pe.edu.ciberadventure.data.local.entity.CyberScenario

@Dao
interface CyberDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertScenarios(scenarios: List<CyberScenario>)

    @Query("SELECT COUNT(*) FROM cyber_scenario")
    suspend fun countScenarios(): Int

    @Query("SELECT * FROM cyber_scenario ORDER BY difficulty ASC, scenarioId ASC")
    suspend fun getAllScenarios(): List<CyberScenario>

    @Query("SELECT * FROM cyber_scenario WHERE scenarioId = :id")
    suspend fun getScenario(id: Long): CyberScenario?

    @Insert
    suspend fun insertAttempt(attempt: CyberAttempt): Long

    @Query("SELECT * FROM cyber_attempt WHERE userId = :userId ORDER BY timestamp DESC")
    fun observeAttempts(userId: Long): Flow<List<CyberAttempt>>

    @Query("SELECT scenarioId FROM cyber_attempt WHERE userId = :userId")
    suspend fun getAttemptedScenarioIds(userId: Long): List<Long>

    @Query("SELECT COUNT(*) FROM cyber_attempt WHERE userId = :userId")
    suspend fun countAttempts(userId: Long): Int

    @Query("SELECT COUNT(*) FROM cyber_attempt WHERE userId = :userId AND isCorrect = 1")
    suspend fun countCorrect(userId: Long): Int
}
