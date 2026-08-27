package pe.edu.ciberadventure.data

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.junit.Assert.assertEquals
import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.DatabaseSeeder
import pe.edu.ciberadventure.data.local.seed.BadgeSeed
import pe.edu.ciberadventure.data.local.seed.CyberSeed
import pe.edu.ciberadventure.data.local.seed.MessageSeed
import pe.edu.ciberadventure.data.local.seed.MissionSeed
import pe.edu.ciberadventure.data.local.seed.NewsSeed
import pe.edu.ciberadventure.data.local.seed.PasswordSeed
import pe.edu.ciberadventure.data.local.seed.PermissionSeed
import pe.edu.ciberadventure.data.local.seed.PrivacySeed

/**
 * Pruebas REALES de Room sobre una base de datos en memoria (sin necesidad
 * de emulador), usando Robolectric para simular el entorno Android.
 */
/**
 * Usa una Application genérica (no CiberAdventureApp) para que estas pruebas
 * queden aisladas de la base de datos real en disco y del seeder en segundo
 * plano que dispara Application.onCreate() en un dispositivo real: ambos
 * corriendo a la vez contra Robolectric hacían colisionar el pool de
 * conexiones simulado de SQLite ("Illegal connection pointer").
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class)
class DatabaseSeederTest {

    private lateinit var db: AppDatabase

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = AppDatabase.buildInMemory(context)
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun `el seeder inserta el numero exacto de escenarios de privacidad`() = runTest {
        DatabaseSeeder(db).seedIfNeeded()
        assertEquals(PrivacySeed.list().size, db.privacyDao().countScenarios())
    }

    @Test
    fun `el seeder inserta el numero exacto de mensajes, noticias y contraseñas`() = runTest {
        DatabaseSeeder(db).seedIfNeeded()
        assertEquals(MessageSeed.list().size, db.messageDao().countMessages())
        assertEquals(NewsSeed.list().size, db.newsDao().countNews())
        assertEquals(PasswordSeed.list().size, db.passwordDao().countChallenges())
    }

    @Test
    fun `el seeder inserta el numero exacto de permisos, convivencia, mision e insignias`() = runTest {
        DatabaseSeeder(db).seedIfNeeded()
        assertEquals(PermissionSeed.list().size, db.permissionDao().countScenarios())
        assertEquals(CyberSeed.list().size, db.cyberDao().countScenarios())
        assertEquals(MissionSeed.list().size, db.missionDao().countQuestions())
        assertEquals(BadgeSeed.list().size, db.badgeDao().countBadges())
    }

    @Test
    fun `ejecutar el seeder dos veces no duplica el contenido (idempotencia)`() = runTest {
        val seeder = DatabaseSeeder(db)
        seeder.seedIfNeeded()
        seeder.seedIfNeeded()
        assertEquals(PrivacySeed.list().size, db.privacyDao().countScenarios())
        assertEquals(BadgeSeed.list().size, db.badgeDao().countBadges())
    }

    @Test
    fun `las lecciones se crean para cada modulo con contenido`() = runTest {
        DatabaseSeeder(db).seedIfNeeded()
        val modules = db.academyDao().getModuleByKey(pe.edu.ciberadventure.data.local.seed.ModuleKeys.PRIVACY)
        assert(modules != null)
        val lessonCount = db.academyDao().countLessons(modules!!.moduleId)
        assertEquals(2, lessonCount)
    }
}
