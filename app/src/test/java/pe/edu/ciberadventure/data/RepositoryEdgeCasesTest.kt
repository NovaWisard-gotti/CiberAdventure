package pe.edu.ciberadventure.data

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.DatabaseSeeder
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.data.repository.AcademyRepository
import pe.edu.ciberadventure.data.repository.GameplayCoordinator
import pe.edu.ciberadventure.data.repository.PrivacyRepository
import pe.edu.ciberadventure.data.repository.UserRepository

/** Casos límite de los repositorios: listas vacías, usuarios nuevos, texto demasiado largo. */
/** Application genérica: aísla estas pruebas del seeder en segundo plano de CiberAdventureApp. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class)
class RepositoryEdgeCasesTest {

    private lateinit var db: AppDatabase
    private lateinit var coordinator: GameplayCoordinator
    private lateinit var userRepository: UserRepository
    private lateinit var academyRepository: AcademyRepository
    private lateinit var privacyRepository: PrivacyRepository

    @Before
    fun setUp() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = AppDatabase.buildInMemory(context)
        DatabaseSeeder(db).seedIfNeeded()
        coordinator = GameplayCoordinator(db)
        userRepository = UserRepository(db)
        academyRepository = AcademyRepository(db, coordinator)
        privacyRepository = PrivacyRepository(db, coordinator)
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun `un usuario nuevo sin intentos tiene estadisticas en cero (sin division entre cero)`() = runTest {
        val userId = userRepository.createProfile("Ana", "🦊")
        val stats = privacyRepository.stats(userId)
        assertEquals(0, stats.first)
        assertEquals(0, stats.second)
    }

    @Test
    fun `getNextScenario devuelve null cuando ya se respondieron todos los escenarios`() = runTest {
        val userId = userRepository.createProfile("Bruno", "🐼")
        val allScenarios = privacyRepository.getAllScenarios()
        allScenarios.forEach { scenario ->
            privacyRepository.submitAttempt(userId, scenario.scenarioId, 0)
        }
        assertNull(privacyRepository.getNextScenario(userId))
    }

    @Test
    fun `el alias del perfil se recorta a 20 caracteres (texto demasiado largo)`() = runTest {
        val longAlias = "EsteAliasEsMuchoMuchoMuchoMasLargoQueVeinte"
        val userId = userRepository.createProfile(longAlias, "🐯")
        val user = userRepository.getUser(userId)!!
        assertTrue(user.alias.length <= 20)
    }

    @Test
    fun `un alias en blanco se reemplaza por un valor por defecto (campo vacio)`() = runTest {
        val userId = userRepository.createProfile("   ", "🦁")
        val user = userRepository.getUser(userId)!!
        assertEquals("Explorador", user.alias)
    }

    @Test
    fun `el primer modulo esta desbloqueado y un modulo avanzado permanece bloqueado para un usuario nuevo`() = runTest {
        val userId = userRepository.createProfile("Carla", "🐧")
        val modules = academyRepository.observeModulesWithProgress(userId).first()

        val privacy = modules.first { it.module.key == ModuleKeys.PRIVACY }
        val cyber = modules.first { it.module.key == ModuleKeys.CYBER }

        assertTrue(privacy.isUnlocked)
        assertTrue(!cyber.isUnlocked)
    }

    @Test
    fun `sessionSummary de una mision nunca jugada devuelve cero sobre cero, no un error`() = runTest {
        val userId = userRepository.createProfile("Diego", "🐢")
        val missionRepository = pe.edu.ciberadventure.data.repository.MissionRepository(db, coordinator)
        val summary = missionRepository.sessionSummary(userId, sessionId = 999999L)
        assertEquals(0, summary.first)
        assertEquals(0, summary.second)
    }
}
