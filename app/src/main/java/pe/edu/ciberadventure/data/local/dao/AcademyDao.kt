package pe.edu.ciberadventure.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.entity.AcademyModule
import pe.edu.ciberadventure.data.local.entity.Lesson
import pe.edu.ciberadventure.data.local.entity.ModuleProgress

@Dao
interface AcademyDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertModules(modules: List<AcademyModule>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertLessons(lessons: List<Lesson>)

    @Query("SELECT COUNT(*) FROM academy_module")
    suspend fun countModules(): Int

    @Query("SELECT * FROM academy_module ORDER BY orderIndex ASC")
    fun observeModules(): Flow<List<AcademyModule>>

    @Query("SELECT * FROM academy_module WHERE key = :key LIMIT 1")
    suspend fun getModuleByKey(key: String): AcademyModule?

    @Query("SELECT * FROM academy_module WHERE moduleId = :moduleId LIMIT 1")
    suspend fun getModuleById(moduleId: Long): AcademyModule?

    @Query("SELECT * FROM lesson WHERE moduleId = :moduleId ORDER BY orderIndex ASC")
    fun observeLessons(moduleId: Long): Flow<List<Lesson>>

    @Query("SELECT * FROM lesson WHERE moduleId = :moduleId ORDER BY orderIndex ASC")
    suspend fun getLessons(moduleId: Long): List<Lesson>

    @Query("SELECT COUNT(*) FROM lesson WHERE moduleId = :moduleId")
    suspend fun countLessons(moduleId: Long): Int

    // --- Progreso ---
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertProgress(progress: ModuleProgress): Long

    @Update
    suspend fun updateProgress(progress: ModuleProgress)

    @Query("SELECT * FROM module_progress WHERE userId = :userId AND moduleId = :moduleId LIMIT 1")
    suspend fun getProgress(userId: Long, moduleId: Long): ModuleProgress?

    @Query("SELECT * FROM module_progress WHERE userId = :userId")
    fun observeProgressForUser(userId: Long): Flow<List<ModuleProgress>>

    @Query("SELECT * FROM module_progress WHERE userId = :userId")
    suspend fun getProgressForUser(userId: Long): List<ModuleProgress>

    @Query("SELECT COUNT(*) FROM module_progress WHERE userId = :userId AND isCompleted = 1")
    suspend fun countCompletedModules(userId: Long): Int
}
