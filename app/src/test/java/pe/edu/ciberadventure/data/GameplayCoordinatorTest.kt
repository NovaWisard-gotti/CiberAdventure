package pe.edu.ciberadventure.data

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.DatabaseSeeder
import pe.edu.ciberadventure.data.local.entity.UserBadge
import pe.edu.ciberadventure.data.local.entity.UserProfile
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.data.repository.GameplayCoordinator

/**
 * Pruebas de integración REALES (Room en memoria + Robolectric) del
 * coordinador transaccional que actualiza progreso, puntos, nivel e
 * insignias. Cubre casos límite como el doble toque rápido y la unicidad
 * de las insignias.
 */
/** Application genérica: aísla estas pruebas del seeder en segundo plano de CiberAdventureApp. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class)
class GameplayCoordinatorTest {

    private lateinit var db: AppDatabase
    private lateinit var coordinator: GameplayCoordinator
    private var userId: Long = 0L

    @Before
    fun setUp() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = AppDatabase.buildInMemory(context)
        DatabaseSeeder(db).seedIfNeeded()
        coordinator = GameplayCoordinator(db)
        userId = db.userDao().insert(UserProfile(alias = "Prueba", avatarEmoji = "🦊"))
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun `registrar un intento correcto suma puntos al usuario`() = runTest {
        coordinator.registerContentAttempt(userId, ModuleKeys.PRIVACY, isCorrect = true)
        val user = db.userDao().getUser(userId)!!
        assertEquals(10, user.totalPoints)
    }

    @Test
    fun `registrar un intento incorrecto no suma puntos`() = runTest {
        coordinator.registerContentAttempt(userId, ModuleKeys.PRIVACY, isCorrect = false)
        val user = db.userDao().getUser(userId)!!
        assertEquals(0, user.totalPoints)
    }

    @Test
    fun `el progreso del modulo aumenta en cada intento, correcto o no`() = runTest {
        coordinator.registerContentAttempt(userId, ModuleKeys.PRIVACY, isCorrect = true)
        coordinator.registerContentAttempt(userId, ModuleKeys.PRIVACY, isCorrect = false)
        val module = db.academyDao().getModuleByKey(ModuleKeys.PRIVACY)!!
        val progress = db.academyDao().getProgress(userId, module.moduleId)!!
        assertEquals(2, progress.itemsAttempted)
        assertEquals(1, progress.itemsCorrect)
    }

    @Test
    fun `el nivel del usuario sube automaticamente al cruzar el umbral de puntos`() = runTest {
        repeat(5) { coordinator.registerContentAttempt(userId, ModuleKeys.PRIVACY, isCorrect = true) }
        val user = db.userDao().getUser(userId)!!
        assertEquals(50, user.totalPoints)
        assertEquals(2, user.currentLevel)
    }

    @Test
    fun `una insignia otorgada dos veces no genera filas duplicadas (premio unico)`() = runTest {
        val badge = db.badgeDao().getAllBadges().first()
        db.badgeDao().awardBadge(UserBadge(userId = userId, badgeId = badge.badgeId))
        db.badgeDao().awardBadge(UserBadge(userId = userId, badgeId = badge.badgeId)) // segundo intento, debe ignorarse
        val earned = db.badgeDao().getEarnedBadgeIds(userId)
        assertEquals(1, earned.count { it == badge.badgeId })
    }

    @Test
    fun `completar todos los items de un modulo lo marca como completado`() = runTest {
        val totalPrivacyItems = db.privacyDao().countScenarios()
        val scenarios = db.privacyDao().getAllScenarios()
        scenarios.forEach { scenario ->
            coordinator.registerContentAttempt(userId, ModuleKeys.PRIVACY, isCorrect = true)
        }
        // Las lecciones también deben completarse para marcar el módulo como terminado.
        val module = db.academyDao().getModuleByKey(ModuleKeys.PRIVACY)!!
        val totalLessons = db.academyDao().countLessons(module.moduleId)
        repeat(totalLessons) { coordinator.registerLessonCompleted(userId, ModuleKeys.PRIVACY) }

        val progress = db.academyDao().getProgress(userId, module.moduleId)!!
        assertEquals(totalPrivacyItems, progress.itemsAttempted)
        assertTrue(progress.isCompleted)
    }

    @Test
    fun `dos usuarios distintos mantienen progreso independiente`() = runTest {
        val secondUserId = db.userDao().insert(UserProfile(alias = "Otro", avatarEmoji = "🐼"))
        coordinator.registerContentAttempt(userId, ModuleKeys.PRIVACY, isCorrect = true)

        val firstUser = db.userDao().getUser(userId)!!
        val secondUser = db.userDao().getUser(secondUserId)!!
        assertEquals(10, firstUser.totalPoints)
        assertEquals(0, secondUser.totalPoints)
    }

    @Test
    fun `completar la mision marca al usuario como missionCompleted con su puntaje`() = runTest {
        coordinator.registerMissionCompleted(userId, sessionScore = 8, sessionTotal = 10)
        val user = db.userDao().getUser(userId)!!
        assertTrue(user.missionCompleted)
        assertEquals(8, user.missionScore)
    }
}
