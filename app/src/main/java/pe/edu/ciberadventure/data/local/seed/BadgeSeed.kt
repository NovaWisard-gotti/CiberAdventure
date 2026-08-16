package pe.edu.ciberadventure.data.local.seed

import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.BadgeCriteriaType

/** 10 insignias. domain/logic/BadgeEvaluator decide cuándo se otorgan, a partir de datos ya persistidos. */
object BadgeSeed {

    fun list(): List<Badge> = listOf(
        Badge(key = "PRIVACY_DONE", title = "Guardián de la Privacidad", description = "Completaste el módulo de Privacidad.",
            iconEmoji = "🛡️", criteriaType = BadgeCriteriaType.MODULE_COMPLETE, criteriaModuleKey = ModuleKeys.PRIVACY),
        Badge(key = "PASSWORD_DONE", title = "Maestro de Contraseñas", description = "Completaste el módulo de Contraseñas.",
            iconEmoji = "🔐", criteriaType = BadgeCriteriaType.MODULE_COMPLETE, criteriaModuleKey = ModuleKeys.PASSWORD),
        Badge(key = "MESSAGES_DONE", title = "Detector de Engaños", description = "Completaste el módulo de Mensajes sospechosos.",
            iconEmoji = "🕵️", criteriaType = BadgeCriteriaType.MODULE_COMPLETE, criteriaModuleKey = ModuleKeys.MESSAGES),
        Badge(key = "NEWS_DONE", title = "Cazador de Noticias Falsas", description = "Completaste el módulo de Noticias falsas.",
            iconEmoji = "📰", criteriaType = BadgeCriteriaType.MODULE_COMPLETE, criteriaModuleKey = ModuleKeys.NEWS),
        Badge(key = "PERMISSIONS_DONE", title = "Experto en Permisos", description = "Completaste el módulo de Permisos de apps.",
            iconEmoji = "🔓", criteriaType = BadgeCriteriaType.MODULE_COMPLETE, criteriaModuleKey = ModuleKeys.PERMISSIONS),
        Badge(key = "CYBER_DONE", title = "Compañero Seguro", description = "Completaste el módulo de Convivencia digital.",
            iconEmoji = "🤝", criteriaType = BadgeCriteriaType.MODULE_COMPLETE, criteriaModuleKey = ModuleKeys.CYBER),
        Badge(key = "PERFECT_STREAK", title = "Racha Perfecta", description = "Acertaste al menos 5 retos seguidos sin errores en un módulo.",
            iconEmoji = "⭐", criteriaType = BadgeCriteriaType.PERFECT_MODULE, criteriaValue = 5, criteriaModuleKey = null),
        Badge(key = "EXPLORER_100", title = "Explorador Digital", description = "Alcanzaste 100 puntos en tu aventura.",
            iconEmoji = "🧭", criteriaType = BadgeCriteriaType.TOTAL_POINTS, criteriaValue = 100),
        Badge(key = "MISSION_HERO", title = "Ciber Héroe", description = "Completaste la Misión Digital final.",
            iconEmoji = "🚀", criteriaType = BadgeCriteriaType.MISSION_COMPLETE),
        Badge(key = "GRADUATE", title = "Graduado CiberAdventure", description = "Completaste los 6 módulos de la Academia.",
            iconEmoji = "🎓", criteriaType = BadgeCriteriaType.ALL_MODULES)
    )
}
