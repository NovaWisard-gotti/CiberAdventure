package pe.edu.ciberadventure.data.local.seed

import pe.edu.ciberadventure.data.local.entity.AcademyModule
import pe.edu.ciberadventure.data.local.entity.Lesson

/** Claves estables de los módulos, usadas también por FinalMission.moduleRefKey y Badge.criteriaModuleKey. */
object ModuleKeys {
    const val PRIVACY = "PRIVACY"
    const val PASSWORD = "PASSWORD"
    const val MESSAGES = "MESSAGES"
    const val NEWS = "NEWS"
    const val PERMISSIONS = "PERMISSIONS"
    const val CYBER = "CYBER"
    const val MISSION = "MISSION"
}

object AcademySeed {

    fun modules(): List<AcademyModule> = listOf(
        AcademyModule(
            key = ModuleKeys.PRIVACY,
            title = "Privacidad",
            description = "Aprende qué datos personales conviene proteger y cuándo pedir ayuda a un adulto.",
            iconKey = "shield",
            orderIndex = 1,
            minPointsToUnlock = 0
        ),
        AcademyModule(
            key = ModuleKeys.PASSWORD,
            title = "Contraseñas",
            description = "Construye contraseñas fuertes y descubre por qué no deben incluir datos personales.",
            iconKey = "lock",
            orderIndex = 2,
            minPointsToUnlock = 30
        ),
        AcademyModule(
            key = ModuleKeys.MESSAGES,
            title = "Mensajes sospechosos",
            description = "Detecta mensajes que buscan engañarte para obtener datos o dinero.",
            iconKey = "chat",
            orderIndex = 3,
            minPointsToUnlock = 60
        ),
        AcademyModule(
            key = ModuleKeys.NEWS,
            title = "Noticias falsas",
            description = "Practica el pensamiento crítico ante titulares exagerados o inventados.",
            iconKey = "newspaper",
            orderIndex = 4,
            minPointsToUnlock = 90
        ),
        AcademyModule(
            key = ModuleKeys.PERMISSIONS,
            title = "Permisos de apps",
            description = "Decide si tiene sentido que una app pida cámara, micrófono, ubicación o contactos.",
            iconKey = "toggle",
            orderIndex = 5,
            minPointsToUnlock = 120
        ),
        AcademyModule(
            key = ModuleKeys.CYBER,
            title = "Convivencia digital",
            description = "Aprende a reaccionar de forma segura ante situaciones de ciberacoso.",
            iconKey = "heart",
            orderIndex = 6,
            minPointsToUnlock = 150
        ),
        AcademyModule(
            key = ModuleKeys.MISSION,
            title = "Misión Digital",
            description = "El desafío final: 10 decisiones que combinan todo lo aprendido en la Academia.",
            iconKey = "rocket",
            orderIndex = 7,
            minPointsToUnlock = 200
        )
    )

    /** Se resuelven a partir de la clave del módulo en el DatabaseSeeder (moduleId real generado por Room). */
    fun lessonsFor(moduleKey: String): List<Pair<Int, Pair<String, String>>> = when (moduleKey) {
        ModuleKeys.PRIVACY -> listOf(
            1 to ("¿Qué es un dato personal?" to "Tu nombre completo, tu dirección, tu colegio, tu teléfono o una foto tuya son datos personales. Compartirlos con desconocidos puede ser riesgoso, incluso si parecen simpáticos."),
            2 to ("Antes de compartir, pregunta" to "Si una app, un juego o una persona en internet te pide datos personales, lo mejor es no responder y contárselo a un adulto de confianza antes de decidir.")
        )
        ModuleKeys.PASSWORD -> listOf(
            1 to ("Ingredientes de una contraseña fuerte" to "Una buena contraseña combina letras mayúsculas, minúsculas, números y símbolos, y tiene al menos 8 caracteres. Cuanto más larga y variada, más difícil de adivinar."),
            2 to ("Lo que nunca debe llevar una contraseña" to "Evita tu nombre, tu fecha de nacimiento, el nombre de tu mascota o palabras como '12345' o 'contraseña': son las primeras que probaría alguien que quiera entrar a tu cuenta.")
        )
        ModuleKeys.MESSAGES -> listOf(
            1 to ("Señales de un mensaje sospechoso" to "Desconfía de mensajes que prometen premios increíbles, piden datos personales o contraseñas, o te apuran a hacer clic en un enlace 'antes de que sea tarde'."),
            2 to ("Qué hacer si dudas" to "Si un mensaje te genera dudas, no respondas ni hagas clic. Muéstraselo a un adulto de confianza: dos cabezas piensan mejor que una.")
        )
        ModuleKeys.NEWS -> listOf(
            1 to ("Titulares que exageran" to "Algunos titulares usan mayúsculas, signos de exclamación y palabras muy fuertes para llamar la atención, aunque la noticia sea falsa o esté inventada."),
            2 to ("Comprobar antes de creer" to "Antes de creer o compartir una noticia, pregúntate: ¿quién la publicó?, ¿hay otras fuentes que digan lo mismo?, ¿tiene fecha y datos comprobables?")
        )
        ModuleKeys.PERMISSIONS -> listOf(
            1 to ("¿Para qué sirve cada permiso?" to "La cámara, el micrófono, la ubicación y los contactos son herramientas del teléfono. Una app solo debería pedir el permiso que necesita para la función que ofrece."),
            2 to ("Permisos que no tienen sentido" to "Si un juego de dibujo pide acceso a tus contactos, o una app de notas pide tu ubicación, algo no encaja: ese permiso no es necesario para su función principal.")
        )
        ModuleKeys.CYBER -> listOf(
            1 to ("Si alguien te molesta en línea" to "No estás obligado a responder ni a quedarte callado. Puedes guardar evidencia (una captura de pantalla), bloquear a la persona y contarle a un adulto de confianza."),
            2 to ("Responder con calma" to "Responder con insultos casi nunca ayuda: puede empeorar la situación. Lo más seguro es no engancharte y pedir ayuda a alguien mayor.")
        )
        else -> emptyList()
    }
}
