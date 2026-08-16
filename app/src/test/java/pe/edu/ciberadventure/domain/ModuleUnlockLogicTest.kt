package pe.edu.ciberadventure.domain

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.domain.logic.ModuleUnlockLogic

class ModuleUnlockLogicTest {

    @Test
    fun `modulo normal se desbloquea al alcanzar el puntaje minimo`() {
        val unlocked = ModuleUnlockLogic.isUnlocked(
            moduleKey = ModuleKeys.PASSWORD,
            minPointsToUnlock = 30,
            totalPoints = 30,
            completedModuleCount = 0
        )
        assertTrue(unlocked)
    }

    @Test
    fun `modulo normal permanece bloqueado si faltan puntos`() {
        val unlocked = ModuleUnlockLogic.isUnlocked(
            moduleKey = ModuleKeys.PASSWORD,
            minPointsToUnlock = 30,
            totalPoints = 29,
            completedModuleCount = 0
        )
        assertFalse(unlocked)
    }

    @Test
    fun `mision permanece bloqueada aunque haya puntos suficientes si faltan modulos por completar`() {
        val unlocked = ModuleUnlockLogic.isUnlocked(
            moduleKey = ModuleKeys.MISSION,
            minPointsToUnlock = 200,
            totalPoints = 500,
            completedModuleCount = 4
        )
        assertFalse(unlocked)
    }

    @Test
    fun `mision se desbloquea solo con los 6 modulos completos y puntaje suficiente`() {
        val unlocked = ModuleUnlockLogic.isUnlocked(
            moduleKey = ModuleKeys.MISSION,
            minPointsToUnlock = 200,
            totalPoints = 200,
            completedModuleCount = 6
        )
        assertTrue(unlocked)
    }

    @Test
    fun `primer modulo con minimo cero siempre esta desbloqueado`() {
        val unlocked = ModuleUnlockLogic.isUnlocked(
            moduleKey = ModuleKeys.PRIVACY,
            minPointsToUnlock = 0,
            totalPoints = 0,
            completedModuleCount = 0
        )
        assertTrue(unlocked)
    }
}
