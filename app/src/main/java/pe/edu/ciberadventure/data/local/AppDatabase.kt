package pe.edu.ciberadventure.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import pe.edu.ciberadventure.data.local.converters.Converters
import pe.edu.ciberadventure.data.local.dao.AcademyDao
import pe.edu.ciberadventure.data.local.dao.BadgeDao
import pe.edu.ciberadventure.data.local.dao.CyberDao
import pe.edu.ciberadventure.data.local.dao.MessageDao
import pe.edu.ciberadventure.data.local.dao.MissionDao
import pe.edu.ciberadventure.data.local.dao.NewsDao
import pe.edu.ciberadventure.data.local.dao.PasswordDao
import pe.edu.ciberadventure.data.local.dao.PermissionDao
import pe.edu.ciberadventure.data.local.dao.PrivacyDao
import pe.edu.ciberadventure.data.local.dao.UserDao
import pe.edu.ciberadventure.data.local.entity.AcademyModule
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.CyberAttempt
import pe.edu.ciberadventure.data.local.entity.CyberScenario
import pe.edu.ciberadventure.data.local.entity.FakeMessage
import pe.edu.ciberadventure.data.local.entity.FakeNews
import pe.edu.ciberadventure.data.local.entity.FinalMission
import pe.edu.ciberadventure.data.local.entity.FinalMissionAttempt
import pe.edu.ciberadventure.data.local.entity.Lesson
import pe.edu.ciberadventure.data.local.entity.MessageAttempt
import pe.edu.ciberadventure.data.local.entity.ModuleProgress
import pe.edu.ciberadventure.data.local.entity.NewsAttempt
import pe.edu.ciberadventure.data.local.entity.PasswordAttempt
import pe.edu.ciberadventure.data.local.entity.PasswordChallenge
import pe.edu.ciberadventure.data.local.entity.PermissionAttempt
import pe.edu.ciberadventure.data.local.entity.PermissionScenario
import pe.edu.ciberadventure.data.local.entity.PrivacyAttempt
import pe.edu.ciberadventure.data.local.entity.PrivacyScenario
import pe.edu.ciberadventure.data.local.entity.UserBadge
import pe.edu.ciberadventure.data.local.entity.UserProfile

/**
 * Base de datos Room de CiberAdventure. Todo el contenido educativo y el
 * progreso del jugador se guardan EXCLUSIVAMENTE en este archivo SQLite
 * local; la app no tiene backend ni sincronización en la nube.
 */
@Database(
    entities = [
        UserProfile::class,
        AcademyModule::class,
        Lesson::class,
        ModuleProgress::class,
        PrivacyScenario::class,
        PrivacyAttempt::class,
        PasswordChallenge::class,
        PasswordAttempt::class,
        FakeMessage::class,
        MessageAttempt::class,
        FakeNews::class,
        NewsAttempt::class,
        PermissionScenario::class,
        PermissionAttempt::class,
        CyberScenario::class,
        CyberAttempt::class,
        FinalMission::class,
        FinalMissionAttempt::class,
        Badge::class,
        UserBadge::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun academyDao(): AcademyDao
    abstract fun privacyDao(): PrivacyDao
    abstract fun passwordDao(): PasswordDao
    abstract fun messageDao(): MessageDao
    abstract fun newsDao(): NewsDao
    abstract fun permissionDao(): PermissionDao
    abstract fun cyberDao(): CyberDao
    abstract fun missionDao(): MissionDao
    abstract fun badgeDao(): BadgeDao

    companion object {
        private const val DATABASE_NAME = "ciberadventure.db"

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: build(context).also { INSTANCE = it }
            }
        }

        private fun build(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                DATABASE_NAME
            )
                // No hay migraciones previas todavía (versión 1). Se deja
                // fallback SOLO como salvaguarda de desarrollo temprano.
                .fallbackToDestructiveMigration()
                .build()
        }

        /** Variante en memoria, usada por pruebas unitarias/Robolectric. */
        fun buildInMemory(context: Context): AppDatabase {
            return Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
                .allowMainThreadQueries()
                .build()
        }
    }
}
