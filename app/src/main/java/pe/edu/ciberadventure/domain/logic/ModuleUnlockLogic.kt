package pe.edu.ciberadventure.domain.logic

import pe.edu.ciberadventure.data.local.seed.ModuleKeys

/**
 * Decide si un módulo de la Academia está desbloqueado. Los módulos 1 a 6 se
 * desbloquean progresivamente por puntos totales; el módulo especial de
 * Misión Digital requiere haber completado los 6 módulos anteriores,
 * además del puntaje mínimo.
 */
object ModuleUnlockLogic {

    fun isUnlocked(
        moduleKey: String,
        minPointsToUnlock: Int,
        totalPoints: Int,
        completedModuleCount: Int,
        totalCoreModules: Int = 6
    ): Boolean {
        val pointsOk = totalPoints >= minPointsToUnlock
        return if (moduleKey == ModuleKeys.MISSION) {
            pointsOk && completedModuleCount >= totalCoreModules
        } else {
            pointsOk
        }
    }
}
