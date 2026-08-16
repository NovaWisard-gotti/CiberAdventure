package pe.edu.ciberadventure.data.local.seed

import pe.edu.ciberadventure.data.local.entity.FakeMessage

/**
 * 25 mensajes ficticios (14 de riesgo, 11 legítimos) para practicar a
 * distinguir intentos de engaño de mensajes normales. Ningún mensaje
 * reproduce contenido real de ninguna persona ni marca.
 */
object MessageSeed {

    private fun m(
        sender: String,
        text: String,
        risky: Boolean,
        flags: List<String>,
        category: String,
        difficulty: Int = 1
    ) = FakeMessage(
        senderName = sender,
        messageText = text,
        isRisky = risky,
        redFlags = flags,
        category = category,
        difficulty = difficulty
    )

    fun list(): List<FakeMessage> = listOf(
        // Riesgosos (14)
        m("Premios_VIP", "¡GANASTE 1000 monedas gratis! Toca aquí y escribe tu usuario y contraseña para reclamarlas ANTES DE 10 MINUTOS.", true,
            listOf("Promete un premio enorme", "Pide contraseña", "Genera urgencia con un tiempo límite"), "premio falso", 1),
        m("Soporte_Oficial", "Detectamos un problema en tu cuenta. Envíanos tu usuario y contraseña para verificarla ahora mismo.", true,
            listOf("Un soporte real nunca pide tu contraseña", "Genera urgencia"), "suplantación", 2),
        m("Desconocido04", "Hola! Vi tu perfil, ¿me pasas tu dirección para enviarte un regalo sorpresa?", true,
            listOf("Pide dirección real", "Desconocido ofreciendo regalos"), "solicitud de datos", 2),
        m("SorteoMega", "Fuiste seleccionado para un sorteo especial. Haz clic en este enlace y completa tus datos personales.", true,
            listOf("Enlace no verificado", "Pide datos personales", "Selección 'al azar' sin explicación"), "enlace sospechoso", 1),
        m("NuevoAmigo22", "Si me das tu contraseña te ayudo a subir de nivel más rápido en el juego, lo prometo.", true,
            listOf("Pide contraseña", "Promesa poco creíble"), "solicitud de datos", 1),
        m("Regalos_Gamer", "Última oportunidad: comparte tu usuario y clave para activar tu skin gratis antes de que se acabe.", true,
            listOf("Urgencia", "Pide credenciales", "Oferta 'demasiado buena'"), "premio falso", 1),
        m("Encuesta_Rapida", "Responde esta encuesta y dinos el nombre completo de tus padres y su teléfono para ganar un premio.", true,
            listOf("Pide datos de adultos", "Premio a cambio de datos"), "solicitud de datos", 2),
        m("ClickAqui_Ya", "Mira este video increíble de ti: [enlace]. ¡No se lo digas a nadie, es solo para ti!", true,
            listOf("Pide secreto", "Enlace sospechoso", "Genera curiosidad para hacer clic"), "enlace sospechoso", 2),
        m("Admin_Juego", "Tu cuenta será eliminada en 1 hora si no confirmas tu contraseña aquí ahora.", true,
            listOf("Amenaza con plazo corto", "Pide contraseña"), "suplantación", 2),
        m("Fan_Secreto", "Eres muy especial, cuéntame algo que no le hayas contado a nadie más, será nuestro secreto.", true,
            listOf("Pide guardar secretos con un desconocido", "Busca cercanía inusual"), "solicitud de datos", 3),
        m("Trivia_Premios", "Contesta 3 preguntas sobre tu colegio y tu casa para ganar puntos extra en el juego.", true,
            listOf("Pide datos personales disfrazados de trivia", "Premio a cambio de información"), "solicitud de datos", 2),
        m("Oferta_Especial", "Descarga este archivo para desbloquear personajes gratis en el juego.", true,
            listOf("Pide descargar un archivo desconocido", "Oferta demasiado buena"), "enlace sospechoso", 2),
        m("Cuenta_Verificada", "Para verificar que eres tú, envía una foto tuya sosteniendo un papel con tu contraseña escrita.", true,
            listOf("Pide foto con contraseña visible", "Pretexto de verificación falso"), "suplantación", 3),
        m("Ganaste_Ya", "¡Eres el visitante número 1000! Reclama tu premio ingresando los datos de la tarjeta de tus padres.", true,
            listOf("Pide datos financieros", "Anuncio de premio poco creíble"), "premio falso", 2),

        // Legítimos (11)
        m("Mamá", "Hola, ¿ya llegaste a casa de la abuela? Avísame cuando estés ahí, por favor.", false,
            listOf("Mensaje de un familiar conocido", "No pide datos ni contraseñas"), "mensaje familiar", 1),
        m("Profe_Andrea", "Recuerden que mañana entregamos el proyecto de ciencias. ¡Nos vemos en clase!", false,
            listOf("Mensaje de contexto escolar conocido", "No pide información sensible"), "mensaje escolar", 1),
        m("AmigoDelCole_Luis", "Oye, ¿jugamos el sábado al mismo juego de siempre? Avísame a qué hora.", false,
            listOf("Mensaje de un amigo conocido", "No pide datos personales"), "mensaje entre amigos", 1),
        m("Juego_Notificaciones", "Se lanzó una nueva temporada del juego con nuevos niveles. ¡Entra a jugar cuando quieras!", false,
            listOf("Anuncio general sin pedir datos", "No genera urgencia con premios"), "notificación de app", 1),
        m("Tía Rosa", "Feliz cumpleaños, que la pases increíble hoy. Te quiero mucho.", false,
            listOf("Mensaje afectivo de familiar", "No pide ninguna acción riesgosa"), "mensaje familiar", 1),
        m("Compañera_Ana", "¿Me prestas tus apuntes de matemáticas mañana? Se me perdió mi cuaderno.", false,
            listOf("Petición cotidiana y razonable", "No involucra datos sensibles"), "mensaje escolar", 1),
        m("Club_Lectura", "Este mes leeremos un libro de aventuras. La reunión será el viernes en la biblioteca del colegio.", false,
            listOf("Información de una actividad conocida", "No pide datos personales"), "mensaje escolar", 1),
        m("Papá", "Voy a llegar un poco tarde hoy. Empiecen a cenar sin mí, los quiero.", false,
            listOf("Mensaje familiar habitual", "No solicita ninguna acción riesgosa"), "mensaje familiar", 1),
        m("Equipo_Fútbol", "El entrenamiento de este sábado se cambia para las 10 de la mañana por lluvia.", false,
            listOf("Aviso de actividad conocida", "No pide datos ni dinero"), "mensaje de actividad", 1),
        m("Juego_ActualizaciónOficial", "Ya está disponible la actualización del juego con corrección de errores. Puedes actualizarla desde la tienda de apps.", false,
            listOf("Actualización a través de la tienda oficial", "No pide contraseñas por chat"), "notificación de app", 1),
        m("Prima_Sofía", "¿Vienes a mi cumpleaños el domingo? Va a haber torta de chocolate.", false,
            listOf("Invitación de familiar conocido", "No pide información sensible"), "mensaje familiar", 1)
    )
}
