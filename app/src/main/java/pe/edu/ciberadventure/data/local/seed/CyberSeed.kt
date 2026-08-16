package pe.edu.ciberadventure.data.local.seed

import pe.edu.ciberadventure.data.local.entity.CyberScenario

/**
 * 15 situaciones de convivencia digital, redactadas en tono neutro y breve,
 * sin detalles intensos. La respuesta correcta siempre combina: guardar
 * evidencia, bloquear si hace falta, pedir ayuda a un adulto y no responder
 * con agresividad.
 */
object CyberSeed {

    private fun cy(
        situation: String,
        options: List<String>,
        correct: Int,
        explanation: String,
        difficulty: Int = 1
    ) = CyberScenario(
        situationText = situation,
        options = options,
        correctOptionIndex = correct,
        explanation = explanation,
        difficulty = difficulty
    )

    fun list(): List<CyberScenario> = listOf(
        cy("En el chat de un juego, otro jugador se burla de ti repetidamente por cómo juegas.",
            listOf("Guardar una captura, bloquear al jugador y contárselo a un adulto", "Burlarte de él también", "No decir nada y seguir jugando como si nada"),
            0, "Guardar evidencia, bloquear y pedir ayuda es la forma más segura de manejarlo, sin responder con agresividad.", 1),
        cy("Alguien crea un grupo de chat para excluirte a propósito de las conversaciones del salón.",
            listOf("Intentar entrar al grupo con otra cuenta a escondidas", "Contárselo a un adulto de confianza o a un profesor", "Crear otro grupo para excluir a esa persona también"),
            1, "Contarlo a un adulto ayuda a resolver la situación sin escalar el conflicto.", 1),
        cy("Recibes varios mensajes seguidos de un compañero con comentarios desagradables sobre ti.",
            listOf("Responder con más comentarios desagradables", "Guardar los mensajes, bloquear si continúa y avisar a un adulto", "Borrar los mensajes y no contarle a nadie"),
            1, "Guardar la evidencia permite que un adulto entienda bien la situación y pueda ayudarte.", 1),
        cy("Ves que están compartiendo un rumor falso sobre un compañero en un chat grupal.",
            listOf("Reenviar el rumor a otros grupos", "No participar en reenviarlo y contárselo a un adulto", "Sumarte a la conversación agregando más comentarios"),
            1, "No participar en difundir rumores, y avisar a un adulto, ayuda a frenar la situación.", 2),
        cy("Un jugador desconocido te escribe mensajes ofensivos de forma repetida durante varias partidas.",
            listOf("Bloquearlo y contárselo a un adulto de confianza", "Responder con insultos para 'defenderte'", "Seguir jugando con él sin decir nada"),
            0, "Bloquear corta la comunicación, y contarlo a un adulto ayuda a decidir los siguientes pasos.", 1),
        cy("Alguien publica un comentario burlón sobre un video que subiste para un trabajo del colegio.",
            listOf("Responder con un comentario igual de burlón", "Guardar una captura y contárselo a un adulto o profesor", "Borrar el video sin decir nada"),
            1, "Guardar evidencia y avisar a un adulto es más útil que borrar todo en silencio.", 1),
        cy("Un compañero de un juego en equipo te culpa constantemente y te grita por el chat de voz cuando pierden.",
            listOf("Gritarle también por el chat de voz", "Silenciarlo o bloquearlo y contarle a un adulto si continúa", "Dejar de jugar para siempre sin contarle a nadie por qué"),
            1, "Silenciar o bloquear, y avisar si continúa, es una forma segura de manejarlo.", 1),
        cy("Recibes un mensaje pidiendo que reenvíes una foto vergonzosa de otro compañero.",
            listOf("Reenviarla porque todos la están compartiendo", "No reenviarla y contárselo a un adulto", "Guardarla en tu teléfono sin reenviarla"),
            1, "No participar en compartir algo así, y avisar a un adulto, protege a todos los involucrados.", 2),
        cy("En un chat grupal, varios compañeros empiezan a poner apodos ofensivos a otro estudiante.",
            listOf("Sumarte poniendo un apodo también", "No participar y contárselo a un adulto o profesor", "Salir del grupo sin decir nada a nadie más"),
            1, "No sumarte y avisar a un adulto ayuda a frenar la situación para la persona afectada.", 2),
        cy("Un desconocido en un juego te insiste en que le muestres capturas de pantalla de conversaciones privadas tuyas.",
            listOf("Enviarle las capturas para que deje de insistir", "No enviarlas y contárselo a un adulto de confianza", "Enviarle capturas de otra persona en su lugar"),
            1, "No compartir conversaciones privadas, y avisar a un adulto ante la insistencia, es lo más seguro.", 2),
        cy("Alguien comenta repetidamente cosas negativas sobre tu apariencia en un video que compartiste.",
            listOf("Responder defendiéndote con insultos", "Guardar una captura, bloquear si sigue y contarlo a un adulto", "Dejar de compartir videos para siempre sin decir nada"),
            1, "Guardar evidencia y pedir ayuda es más efectivo que responder con agresividad.", 1),
        cy("Un jugador amenaza con 'reportarte falsamente' si no le das tu cuenta del juego.",
            listOf("Darle la cuenta para evitar problemas", "No dársela y contárselo a un adulto de confianza", "Amenazarlo de vuelta con lo mismo"),
            1, "Nunca hay que ceder ante amenazas; contarlo a un adulto es el camino seguro.", 2),
        cy("Ves que un compañero está siendo excluido y molestado en un chat grupal del salón.",
            listOf("Sumarte a molestarlo para no quedar 'fuera del grupo'", "Apoyar al compañero y avisar a un adulto o profesor", "No hacer nada porque no es tu problema"),
            1, "Apoyar a quien está siendo molestado y avisar a un adulto puede marcar una gran diferencia.", 2),
        cy("Recibes un mensaje de un compañero pidiéndote perdón después de haberte molestado varias veces.",
            listOf("Aceptar sin contarle a nadie lo que pasó antes", "Aceptar la disculpa y de todas formas contárselo a un adulto de confianza", "No perdonarlo nunca y molestarlo tú también"),
            1, "Aceptar una disculpa está bien, pero igual es bueno que un adulto sepa lo que ocurrió por si vuelve a pasar.", 2),
        cy("Un grupo de jugadores empieza a mandarte mensajes negativos coordinados cada vez que entras a jugar.",
            listOf("Dejar de jugar ese juego para siempre sin decir nada", "Bloquear a los jugadores y contárselo a un adulto de confianza", "Responder al grupo con los mismos mensajes negativos"),
            1, "Bloquear y avisar a un adulto es más efectivo que quedarte callado o responder igual.", 2)
    )
}
