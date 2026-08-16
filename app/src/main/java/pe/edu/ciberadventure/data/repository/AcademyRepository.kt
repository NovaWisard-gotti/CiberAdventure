package pe.edu.ciberadventure.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.AcademyModule
import pe.edu.ciberadventure.data.local.entity.Lesson
import pe.edu.ciberadventure.data.local.entity.ModuleProgress
import pe.edu.ciberadventure.domain.logic.ModuleUnlockLogic

/** Un módulo de la Academia junto con su progreso y estado de desbloqueo, listo para la UI. */
data class ModuleWithProgress(
    val module: AcademyModule,
    val progress: ModuleProgress?,
    val isUnlocked: Boolean
)

class AcademyRepository(private val db: AppDatabase, private val coordinator: GameplayCoordinator) {

    private val academyDao = db.academyDao()
    private val userDao = db.userDao()

    fun observeModulesWithProgress(userId: Long): Flow<List<ModuleWithProgress>> =
        combine(academyDao.observeModules(), academyDao.observeProgressForUser(userId), userDao.observeUser(userId)) { modules, progressList, user ->
            val progressByModuleId = progressList.associateBy { it.moduleId }
            val completedCount = progressList.count { it.isCompleted }
            modules.map { module ->
                val progress = progressByModuleId[module.moduleId]
                val unlocked = ModuleUnlockLogic.isUnlocked(
                    moduleKey = module.key,
                    minPointsToUnlock = module.minPointsToUnlock,
                    totalPoints = user?.totalPoints ?: 0,
                    completedModuleCount = completedCount
                )
                ModuleWithProgress(module, progress, unlocked)
            }
        }

    fun observeLessons(moduleId: Long): Flow<List<Lesson>> = academyDao.observeLessons(moduleId)

    suspend fun getModuleByKey(key: String): AcademyModule? = academyDao.getModuleByKey(key)

    suspend fun markLessonCompleted(userId: Long, moduleKey: String) {
        coordinator.registerLessonCompleted(userId, moduleKey)
    }

    suspend fun completedModuleCount(userId: Long): Int = academyDao.countCompletedModules(userId)
}
