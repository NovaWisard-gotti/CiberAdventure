package pe.edu.ciberadventure.di

import android.content.Context
import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.DatabaseSeeder
import pe.edu.ciberadventure.data.repository.AcademyRepository
import pe.edu.ciberadventure.data.repository.BadgeRepository
import pe.edu.ciberadventure.data.repository.CyberRepository
import pe.edu.ciberadventure.data.repository.GameplayCoordinator
import pe.edu.ciberadventure.data.repository.MessageRepository
import pe.edu.ciberadventure.data.repository.MissionRepository
import pe.edu.ciberadventure.data.repository.NewsRepository
import pe.edu.ciberadventure.data.repository.PasswordRepository
import pe.edu.ciberadventure.data.repository.PermissionRepository
import pe.edu.ciberadventure.data.repository.PrivacyRepository
import pe.edu.ciberadventure.data.repository.UserRepository
import pe.edu.ciberadventure.util.PreferencesManager

/**
 * Contenedor manual de dependencias (sin Hilt, por simplicidad y
 * estabilidad de compilación). Se instancia una única vez en
 * [pe.edu.ciberadventure.CiberAdventureApp] y se comparte con toda la app.
 */
class AppContainer(context: Context) {

    val database: AppDatabase = AppDatabase.getInstance(context)
    val preferencesManager = PreferencesManager(context)
    val seeder = DatabaseSeeder(database)

    private val gameplayCoordinator = GameplayCoordinator(database)

    val userRepository = UserRepository(database)
    val academyRepository = AcademyRepository(database, gameplayCoordinator)
    val privacyRepository = PrivacyRepository(database, gameplayCoordinator)
    val passwordRepository = PasswordRepository(database, gameplayCoordinator)
    val messageRepository = MessageRepository(database, gameplayCoordinator)
    val newsRepository = NewsRepository(database, gameplayCoordinator)
    val permissionRepository = PermissionRepository(database, gameplayCoordinator)
    val cyberRepository = CyberRepository(database, gameplayCoordinator)
    val missionRepository = MissionRepository(database, gameplayCoordinator)
    val badgeRepository = BadgeRepository(database)
}
