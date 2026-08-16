package pe.edu.ciberadventure.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.entity.UserProfile

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(user: UserProfile): Long

    @Update
    suspend fun update(user: UserProfile)

    @Query("SELECT * FROM user_profile ORDER BY createdAt ASC")
    fun observeAllUsers(): Flow<List<UserProfile>>

    @Query("SELECT * FROM user_profile WHERE userId = :userId")
    fun observeUser(userId: Long): Flow<UserProfile?>

    @Query("SELECT * FROM user_profile WHERE userId = :userId")
    suspend fun getUser(userId: Long): UserProfile?

    @Query("SELECT COUNT(*) FROM user_profile")
    suspend fun countUsers(): Int

    @Query("UPDATE user_profile SET totalPoints = totalPoints + :delta WHERE userId = :userId")
    suspend fun addPoints(userId: Long, delta: Int)

    @Query("UPDATE user_profile SET currentLevel = :level WHERE userId = :userId")
    suspend fun setLevel(userId: Long, level: Int)

    @Query("UPDATE user_profile SET missionCompleted = 1, missionScore = :score, missionCompletedAt = :timestamp WHERE userId = :userId")
    suspend fun markMissionCompleted(userId: Long, score: Int, timestamp: Long)

    @Query("UPDATE user_profile SET certificateIssued = 1, certificateIssuedAt = :timestamp WHERE userId = :userId")
    suspend fun markCertificateIssued(userId: Long, timestamp: Long)

    @Delete
    suspend fun delete(user: UserProfile)
}
