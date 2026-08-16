package pe.edu.ciberadventure.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.entity.PermissionAttempt
import pe.edu.ciberadventure.data.local.entity.PermissionScenario

@Dao
interface PermissionDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertScenarios(scenarios: List<PermissionScenario>)

    @Query("SELECT COUNT(*) FROM permission_scenario")
    suspend fun countScenarios(): Int

    @Query("SELECT * FROM permission_scenario ORDER BY difficulty ASC, scenarioId ASC")
    suspend fun getAllScenarios(): List<PermissionScenario>

    @Query("SELECT * FROM permission_scenario WHERE scenarioId = :id")
    suspend fun getScenario(id: Long): PermissionScenario?

    @Insert
    suspend fun insertAttempt(attempt: PermissionAttempt): Long

    @Query("SELECT * FROM permission_attempt WHERE userId = :userId ORDER BY timestamp DESC")
    fun observeAttempts(userId: Long): Flow<List<PermissionAttempt>>

    @Query("SELECT scenarioId FROM permission_attempt WHERE userId = :userId")
    suspend fun getAttemptedScenarioIds(userId: Long): List<Long>

    @Query("SELECT COUNT(*) FROM permission_attempt WHERE userId = :userId")
    suspend fun countAttempts(userId: Long): Int

    @Query("SELECT COUNT(*) FROM permission_attempt WHERE userId = :userId AND isCorrect = 1")
    suspend fun countCorrect(userId: Long): Int
}
