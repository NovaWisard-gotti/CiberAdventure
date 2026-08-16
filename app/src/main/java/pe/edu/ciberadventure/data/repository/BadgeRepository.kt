package pe.edu.ciberadventure.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.Badge

data class BadgeWithStatus(val badge: Badge, val earned: Boolean, val earnedAt: Long?)

class BadgeRepository(private val db: AppDatabase) {

    private val dao = db.badgeDao()

    fun observeBadgesWithStatus(userId: Long): Flow<List<BadgeWithStatus>> =
        combine(dao.observeAllBadges(), dao.observeEarnedBadges(userId)) { badges, earned ->
            val earnedByBadgeId = earned.associateBy { it.badgeId }
            badges.map { badge ->
                val e = earnedByBadgeId[badge.badgeId]
                BadgeWithStatus(badge, e != null, e?.earnedAt)
            }
        }
}
