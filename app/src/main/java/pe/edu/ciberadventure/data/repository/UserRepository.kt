package pe.edu.ciberadventure.data.repository

import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.UserProfile

class UserRepository(private val db: AppDatabase) {

    private val userDao = db.userDao()

    fun observeAllUsers(): Flow<List<UserProfile>> = userDao.observeAllUsers()

    fun observeUser(userId: Long): Flow<UserProfile?> = userDao.observeUser(userId)

    suspend fun getUser(userId: Long): UserProfile? = userDao.getUser(userId)

    suspend fun createProfile(alias: String, avatarEmoji: String): Long {
        val cleanAlias = alias.trim().take(20).ifBlank { "Explorador" }
        return userDao.insert(UserProfile(alias = cleanAlias, avatarEmoji = avatarEmoji))
    }

    suspend fun hasAnyProfile(): Boolean = userDao.countUsers() > 0
}
