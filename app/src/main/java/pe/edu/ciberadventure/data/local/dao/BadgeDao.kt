package pe.edu.ciberadventure.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.UserBadge

@Dao
interface BadgeDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBadges(badges: List<Badge>)

    @Query("SELECT COUNT(*) FROM badge")
    suspend fun countBadges(): Int

    @Query("SELECT * FROM badge ORDER BY badgeId ASC")
    fun observeAllBadges(): Flow<List<Badge>>

    @Query("SELECT * FROM badge ORDER BY badgeId ASC")
    suspend fun getAllBadges(): List<Badge>

    // OnConflictStrategy.IGNORE + índice único (userId,badgeId) => una insignia
    // solo puede otorgarse una vez por usuario, incluso ante llamadas repetidas.
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun awardBadge(userBadge: UserBadge): Long

    @Query("SELECT badgeId FROM user_badge WHERE userId = :userId")
    suspend fun getEarnedBadgeIds(userId: Long): List<Long>

    @Query("SELECT * FROM user_badge WHERE userId = :userId ORDER BY earnedAt DESC")
    fun observeEarnedBadges(userId: Long): Flow<List<UserBadge>>
}
