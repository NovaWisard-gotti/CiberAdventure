package pe.edu.ciberadventure.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.entity.FinalMission
import pe.edu.ciberadventure.data.local.entity.FinalMissionAttempt

@Dao
interface MissionDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertQuestions(questions: List<FinalMission>)

    @Query("SELECT COUNT(*) FROM final_mission")
    suspend fun countQuestions(): Int

    @Query("SELECT * FROM final_mission ORDER BY orderIndex ASC")
    suspend fun getAllQuestions(): List<FinalMission>

    @Insert
    suspend fun insertAttempt(attempt: FinalMissionAttempt): Long

    @Query("SELECT * FROM final_mission_attempt WHERE userId = :userId AND sessionId = :sessionId ORDER BY timestamp ASC")
    suspend fun getAttemptsForSession(userId: Long, sessionId: Long): List<FinalMissionAttempt>

    @Query("SELECT * FROM final_mission_attempt WHERE userId = :userId ORDER BY timestamp DESC")
    fun observeAttempts(userId: Long): Flow<List<FinalMissionAttempt>>

    @Query("SELECT MAX(sessionId) FROM final_mission_attempt WHERE userId = :userId")
    suspend fun getLastSessionId(userId: Long): Long?
}
