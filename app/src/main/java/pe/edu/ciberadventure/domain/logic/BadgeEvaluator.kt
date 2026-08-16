package pe.edu.ciberadventure.domain.logic

import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.BadgeCriteriaType

/** Estadística mínima de un módulo, necesaria para evaluar insignias. */
data class ModuleCompletionStat(
    val moduleKey: String,
    val isCompleted: Boolean,
    val itemsAttempted: Int,
    val itemsCorrect: Int
)

/**
 * Decide qué insignias NUEVAS corresponde otorgar, a partir de datos ya
 * persistidos (puntos, progreso por módulo, si se completó la misión).
 * Es lógica de dominio pura: no escribe en la base de datos ni conoce Room;
 * el repositorio es quien usa el resultado para llamar a BadgeDao.awardBadge.
 */
object BadgeEvaluator {

    private const val CORE_MODULE_COUNT = 6

    fun evaluateNewlyEarned(
        allBadges: List<Badge>,
        alreadyEarnedBadgeIds: Set<Long>,
        totalPoints: Int,
        missionCompleted: Boolean,
        moduleStats: List<ModuleCompletionStat>
    ): List<Badge> {
        val candidates = allBadges.filterNot { it.badgeId in alreadyEarnedBadgeIds }
        return candidates.filter { badge -> meetsCriteria(badge, totalPoints, missionCompleted, moduleStats) }
    }

    private fun meetsCriteria(
        badge: Badge,
        totalPoints: Int,
        missionCompleted: Boolean,
        moduleStats: List<ModuleCompletionStat>
    ): Boolean = when (badge.criteriaType) {
        BadgeCriteriaType.MODULE_COMPLETE ->
            moduleStats.any { it.moduleKey == badge.criteriaModuleKey && it.isCompleted }

        BadgeCriteriaType.PERFECT_MODULE ->
            moduleStats.any { stat ->
                stat.itemsAttempted >= badge.criteriaValue && stat.itemsAttempted > 0 && stat.itemsCorrect == stat.itemsAttempted
            }

        BadgeCriteriaType.TOTAL_POINTS -> totalPoints >= badge.criteriaValue

        BadgeCriteriaType.MISSION_COMPLETE -> missionCompleted

        BadgeCriteriaType.ALL_MODULES ->
            moduleStats.count { it.isCompleted } >= CORE_MODULE_COUNT
    }
}
