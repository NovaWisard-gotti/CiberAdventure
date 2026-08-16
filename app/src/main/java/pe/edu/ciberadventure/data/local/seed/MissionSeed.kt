package pe.edu.ciberadventure.data.local.seed

import pe.edu.ciberadventure.data.local.entity.FinalMission

/**
 * 10 preguntas de la Misión Digital final, combinando los 6 módulos de la
 * Academia (2 preguntas de Privacidad, Contraseñas, Mensajes y Noticias;
 * 1 de Permisos y 1 de Convivencia digital).
 */
object MissionSeed {

    private fun q(
        order: Int,
        moduleKey: String,
        situation: String,
        options: List<String>,
        correct: Int,
        explanation: String
    ) = FinalMission(
        orderIndex = order,
        moduleRefKey = moduleKey,
        situationText = situation,
        options = options,
        correctOptionIndex = correct,
        explanation = explanation
    )

    fun list(): List<FinalMission> = listOf(
        q(1, ModuleKeys.PRIVACY,
            "Un desconocido te pide tu dirección para 'mandarte un regalo'. ¿Qué haces?",
            listOf("Se la doy para recibir el regalo", "No la comparto y le aviso a un adulto", "Le doy una dirección inventada"),
            1, "Ningún regalo real necesita tu dirección de casa."),
        q(2, ModuleKeys.PRIVACY,
            "Vas a publicar una foto de tus vacaciones familiares con la ubicación exacta. ¿Qué es lo más seguro?",
            listOf("Publicarla con la ubicación", "Quitar la ubicación antes de publicarla, o publicarla luego del viaje", "No darle importancia"),
            1, "Evitar revelar ubicaciones exactas en tiempo real protege a tu familia."),
        q(3, ModuleKeys.PASSWORD,
            "Estás creando una contraseña nueva para tu cuenta del juego. ¿Cuál es más segura?",
            listOf("TuNombre2015", "Az7\$vLmQ2!", "12345678"),
            1, "Una contraseña fuerte combina mayúsculas, minúsculas, números y símbolos, sin datos personales."),
        q(4, ModuleKeys.PASSWORD,
            "Tu contraseña actual es el nombre de tu mascota. ¿Qué deberías hacer?",
            listOf("Dejarla así, es fácil de recordar", "Cambiarla por una que no tenga datos personales", "Compartirla con un amigo para que la recuerde por ti"),
            1, "Los datos personales son fáciles de adivinar por alguien que te conoce un poco."),
        q(5, ModuleKeys.MESSAGES,
            "Recibes un mensaje que dice: 'Ganaste un premio, envía tu contraseña para reclamarlo'. ¿Qué haces?",
            listOf("Envío la contraseña para no perder el premio", "No respondo y lo comento con un adulto", "Envío una contraseña falsa"),
            1, "Ningún premio real pide tu contraseña; es una señal clara de engaño."),
        q(6, ModuleKeys.MESSAGES,
            "Un mensaje de tu mamá te pide que llegues temprano a casa hoy. ¿Cómo actúas?",
            listOf("Respondo con desconfianza porque podría ser falso", "Es un mensaje normal de un familiar, no hay señales de riesgo", "Ignoro el mensaje por si acaso"),
            1, "No todos los mensajes son sospechosos: identificar señales de riesgo evita alarmarte sin motivo."),
        q(7, ModuleKeys.NEWS,
            "Ves un titular que dice 'INCREÍBLE: un gato aprendió a manejar un auto' sin ninguna fuente. ¿Qué piensas?",
            listOf("Lo comparto porque es muy llamativo", "Es probablemente falso: no tiene fuente ni evidencia", "Lo creo porque tiene muchas exclamaciones"),
            1, "Los titulares exagerados sin fuente verificable suelen ser falsos."),
        q(8, ModuleKeys.NEWS,
            "Una noticia sobre un descubrimiento científico cita a un equipo de investigadores y una revista científica. ¿Qué tan confiable parece?",
            listOf("Nada confiable", "Más confiable que un titular sin fuente, aunque siempre conviene verificar", "Imposible saberlo"),
            1, "Citar fuentes identificables aumenta la confiabilidad, aunque siempre es bueno verificar."),
        q(9, ModuleKeys.PERMISSIONS,
            "Una app de linterna te pide acceso a tus contactos y tu ubicación. ¿Tiene sentido?",
            listOf("Sí, todas las apps necesitan esos permisos", "No, una linterna no necesita contactos ni ubicación para funcionar", "Solo si la app es popular"),
            1, "Cada permiso debería relacionarse con la función real de la app."),
        q(10, ModuleKeys.CYBER,
            "Un compañero te molesta repetidamente en el chat de un juego. ¿Cuál es la mejor reacción?",
            listOf("Responder con más insultos", "Guardar evidencia, bloquear y contárselo a un adulto de confianza", "No decirle a nadie y aguantar en silencio"),
            1, "Guardar evidencia, bloquear y pedir ayuda es siempre la opción más segura.")
    )
}
