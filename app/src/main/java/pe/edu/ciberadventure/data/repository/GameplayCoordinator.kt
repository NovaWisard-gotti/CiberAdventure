package pe.edu.ciberadventure.data.repository

import androidx.room.withTransaction
import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.ModuleProgress
import pe.edu.ciberadventure.data.local.entity.UserBadge
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.domain.logic.BadgeEvaluator
import pe.edu.ciberadventure.domain.logic.ModuleCompletionStat
import pe.edu.ciberadventure.domain.logic.ScoringEngine

/**
 * Coordina lo que ocurre cada vez que el usuario responde un reto de
 * cualquiera de los 6 módulos de contenido: actualizar el progreso del
 * módulo, sumar puntos, recalcular el nivel y otorgar insignias nuevas si
 * corresponde. Todo ocurre dentro de una única transacción de Room para que
 * el estado nunca quede a medio actualizar (por ejemplo, ante un doble toque
 * rápido o un cierre inesperado de la app).
 */
class GameplayCoordinator(private val db: AppDatabase) {

    private val coreModuleKeys = listOf(
        ModuleKeys.PRIVACY, ModuleKeys.PASSWORD, ModuleKeys.MESSAGES,
        ModuleKeys.NEWS, ModuleKeys.PERMISSIONS, ModuleKeys.CYBER
    )

    /** Resultado de registrar un intento: puntos ganados e insignias nuevas otorgadas. */
    data class AttemptResult(val pointsAwarded: Int, val newBadges: List<Badge>)

    suspend fun registerContentAttempt(
        userId: Long,
        moduleKey: String,
        isCorrect: Boolean,
        pointsOverride: Int? = null
    ): AttemptResult = db.withTransaction {
        val academyDao = db.academyDao()
        val userDao = db.userDao()

        val module = academyDao.getModuleByKey(moduleKey)
            ?: return@withTransaction AttemptResult(0, emptyList())

        var progress = academyDao.getProgress(userId, module.moduleId)
        if (progress == null) {
            val totalItems = totalItemsFor(moduleKey)
            val totalLessons = academyDao.countLessons(module.moduleId)
            val newId = academyDao.insertProgress(
                ModuleProgress(userId = userId, moduleId = module.moduleId, totalItems = totalItems, totalLessons = totalLessons)
            )
            progress = academyDao.getProgress(userId, module.moduleId)
                ?: ModuleProgress(progressId = newId, userId = userId, moduleId = module.moduleId, totalItems = totalItems, totalLessons = totalLessons)
        }

        val newAttempted = progress.itemsAttempted + 1
        val newCorrect = progress.itemsCorrect + if (isCorrect) 1 else 0
        val nowCompleted = progress.totalItems > 0 &&
            newAttempted >= progress.totalItems &&
            progress.lessonsCompleted >= progress.totalLessons

        academyDao.updateProgress(
            progress.copy(
                itemsAttempted = newAttempted,
                itemsCorrect = newCorrect,
                isCompleted = nowCompleted,
                lastAccessed = System.currentTimeMillis()
            )
        )

        val points = pointsOverride ?: ScoringEngine.pointsForAttempt(isCorrect)
        if (points > 0) {
            userDao.addPoints(userId, points)
        }
        val refreshedUser = userDao.getUser(userId)
        if (refreshedUser != null) {
            userDao.setLevel(userId, ScoringEngine.levelForPoints(refreshedUser.totalPoints))
        }

        val newBadges = evaluateAndAwardBadges(userId)
        AttemptResult(points, newBadges)
    }

    suspend fun registerLessonCompleted(userId: Long, moduleKey: String): AttemptResult = db.withTransaction {
        val academyDao = db.academyDao()
        val userDao = db.userDao()
        val module = academyDao.getModuleByKey(moduleKey) ?: return@withTransaction AttemptResult(0, emptyList())

        var progress = academyDao.getProgress(userId, module.moduleId)
        val totalLessons = academyDao.countLessons(module.moduleId)
        if (progress == null) {
            val totalItems = totalItemsFor(moduleKey)
            val newId = academyDao.insertProgress(
                ModuleProgress(userId = userId, moduleId = module.moduleId, totalItems = totalItems, totalLessons = totalLessons)
            )
            progress = academyDao.getProgress(userId, module.moduleId)
                ?: ModuleProgress(progressId = newId, userId = userId, moduleId = module.moduleId, totalItems = totalItems, totalLessons = totalLessons)
        }

        val newLessonsCompleted = (progress.lessonsCompleted + 1).coerceAtMost(totalLessons)
        val nowCompleted = progress.totalItems > 0 &&
            progress.itemsAttempted >= progress.totalItems &&
            newLessonsCompleted >= totalLessons

        academyDao.updateProgress(
            progress.copy(
                lessonsCompleted = newLessonsCompleted,
                totalLessons = totalLessons,
                isCompleted = nowCompleted,
                lastAccessed = System.currentTimeMillis()
            )
        )

        val points = ScoringEngine.pointsForLessonCompleted()
        userDao.addPoints(userId, points)
        val refreshedUser = userDao.getUser(userId)
        if (refreshedUser != null) {
            userDao.setLevel(userId, ScoringEngine.levelForPoints(refreshedUser.totalPoints))
        }
        val newBadges = evaluateAndAwardBadges(userId)
        AttemptResult(points, newBadges)
    }

    suspend fun registerMissionCompleted(userId: Long, sessionScore: Int, sessionTotal: Int): AttemptResult = db.withTransaction {
        val userDao = db.userDao()
        userDao.markMissionCompleted(userId, sessionScore, System.currentTimeMillis())
        val refreshedUser = userDao.getUser(userId)
        if (refreshedUser != null) {
            userDao.setLevel(userId, ScoringEngine.levelForPoints(refreshedUser.totalPoints))
        }
        val newBadges = evaluateAndAwardBadges(userId)
        AttemptResult(0, newBadges)
    }

    private suspend fun evaluateAndAwardBadges(userId: Long): List<Badge> {
        val badgeDao = db.badgeDao()
        val userDao = db.userDao()
        val user = userDao.getUser(userId) ?: return emptyList()

        val allBadges = badgeDao.getAllBadges()
        val earnedIds = badgeDao.getEarnedBadgeIds(userId).toSet()
        val stats = moduleStats(userId)

        val newlyEarned = BadgeEvaluator.evaluateNewlyEarned(
            allBadges = allBadges,
            alreadyEarnedBadgeIds = earnedIds,
            totalPoints = user.totalPoints,
            missionCompleted = user.missionCompleted,
            moduleStats = stats
        )

        newlyEarned.forEach { badge ->
            badgeDao.awardBadge(UserBadge(userId = userId, badgeId = badge.badgeId))
        }
        return newlyEarned
    }

    private suspend fun moduleStats(userId: Long): List<ModuleCompletionStat> {
        val academyDao = db.academyDao()
        return coreModuleKeys.mapNotNull { key ->
            val module = academyDao.getModuleByKey(key) ?: return@mapNotNull null
            val progress = academyDao.getProgress(userId, module.moduleId)
            ModuleCompletionStat(
                moduleKey = key,
                isCompleted = progress?.isCompleted ?: false,
                itemsAttempted = progress?.itemsAttempted ?: 0,
                itemsCorrect = progress?.itemsCorrect ?: 0
            )
        }
    }

    private suspend fun totalItemsFor(moduleKey: String): Int = when (moduleKey) {
        ModuleKeys.PRIVACY -> db.privacyDao().countScenarios()
        ModuleKeys.PASSWORD -> db.passwordDao().countChallenges()
        ModuleKeys.MESSAGES -> db.messageDao().countMessages()
        ModuleKeys.NEWS -> db.newsDao().countNews()
        ModuleKeys.PERMISSIONS -> db.permissionDao().countScenarios()
        ModuleKeys.CYBER -> db.cyberDao().countScenarios()
        ModuleKeys.MISSION -> db.missionDao().countQuestions()
        else -> 0
    }
}
