package pe.edu.ciberadventure.ui.theme

import androidx.compose.ui.graphics.Color
import pe.edu.ciberadventure.data.local.seed.ModuleKeys

/** Color e ícono estables por módulo, compartidos entre la Academia y las pantallas de juego. */
object ModuleVisuals {

    fun colorFor(moduleKey: String): Color = when (moduleKey) {
        ModuleKeys.PRIVACY -> BluePrimary
        ModuleKeys.PASSWORD -> IndigoAccent
        ModuleKeys.MESSAGES -> TealSecondary
        ModuleKeys.NEWS -> OrangeAccent
        ModuleKeys.PERMISSIONS -> PermissionsGreen
        ModuleKeys.CYBER -> PinkAccent
        ModuleKeys.MISSION -> PurpleMission
        else -> BluePrimary
    }

    fun iconFor(moduleKey: String): String = when (moduleKey) {
        ModuleKeys.PRIVACY -> "🛡️"
        ModuleKeys.PASSWORD -> "🔐"
        ModuleKeys.MESSAGES -> "💬"
        ModuleKeys.NEWS -> "📰"
        ModuleKeys.PERMISSIONS -> "🔓"
        ModuleKeys.CYBER -> "🤝"
        ModuleKeys.MISSION -> "🚀"
        else -> "⭐"
    }
}
