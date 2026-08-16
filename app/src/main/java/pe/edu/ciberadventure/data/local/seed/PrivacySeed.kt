package pe.edu.ciberadventure.data.local.seed

import pe.edu.ciberadventure.data.local.entity.PrivacyScenario

/**
 * 35 situaciones de privacidad. En casi todos los casos, la opción correcta
 * es "no compartir y/o avisar a un adulto de confianza": se prioriza
 * consistentemente el mismo hábito seguro en vez de reglas distintas para
 * cada caso, para que sea fácil de recordar.
 */
object PrivacySeed {

    private fun sc(
        situation: String,
        options: List<String>,
        correct: Int,
        explanation: String,
        category: String,
        difficulty: Int = 1
    ) = PrivacyScenario(
        situationText = situation,
        options = options,
        correctOptionIndex = correct,
        explanation = explanation,
        category = category,
        difficulty = difficulty
    )

    fun list(): List<PrivacyScenario> = listOf(
        // --- Datos personales básicos (8) ---
        sc("Un juego online te pide tu nombre completo y tu dirección para 'enviarte un premio'.",
            listOf("Escribir tu nombre y dirección real", "No completarlo y contárselo a un adulto", "Poner una dirección inventada para el premio"),
            1, "Ningún premio real necesita tu dirección de casa. Ante la duda, consulta con un adulto.", "datos personales", 1),
        sc("En un chat de un videojuego, alguien te pregunta a qué colegio vas.",
            listOf("Decir el nombre del colegio", "No responder esa pregunta", "Preguntarle primero por qué quiere saberlo y luego responder"),
            1, "El colegio al que vas es un dato que ayuda a ubicarte en persona; mejor no compartirlo con desconocidos.", "datos personales", 1),
        sc("Una app nueva te pide tu número de teléfono para 'personalizar tu experiencia'.",
            listOf("Ingresar tu número real", "No ingresarlo y preguntar a un adulto si es necesario", "Ingresar el número de un amigo"),
            1, "Si una app no es esencial para comunicarte, no necesita tu teléfono real.", "datos personales", 1),
        sc("Un formulario para 'ver si ganaste un sorteo' pide tu nombre completo, edad y teléfono de tus padres.",
            listOf("Completarlo rápido para no perder el sorteo", "Cerrarlo y contárselo a un adulto", "Completar solo el nombre"),
            1, "Los formularios que meten prisa y piden muchos datos son una señal de alerta clásica.", "datos personales", 2),
        sc("Alguien en un foro de dibujo te pide tu edad exacta y tu ciudad para 'juntarse con gente de tu zona'.",
            listOf("Responder con tu edad y ciudad", "No compartir esos datos con una persona desconocida", "Compartir solo la ciudad"),
            1, "Juntar edad + ciudad con un desconocido puede usarse para ubicarte; mejor no darlo.", "datos personales", 2),
        sc("Tu perfil de un juego te permite completar un campo de 'apellido'. No es obligatorio.",
            listOf("Dejarlo vacío o usar solo tu apodo", "Poner tu apellido completo", "Poner el apellido de un amigo"),
            0, "Si un dato no es obligatorio y no lo necesitas para jugar, lo mejor es no completarlo.", "datos personales", 1),
        sc("Un desconocido en un chat te ofrece 'ser tu amigo' si le cuentas dónde vives.",
            listOf("Contarle la zona donde vives, sin la dirección exacta", "No compartir tu ubicación y contárselo a un adulto", "Contarle la dirección exacta"),
            1, "La amistad real no depende de compartir tu dirección; esto es una señal de alarma.", "datos personales", 2),
        sc("Una encuesta 'para ganar monedas del juego' pide el nombre completo de tus padres y su trabajo.",
            listOf("Completar los datos para ganar las monedas", "No completarla y avisar a un adulto", "Inventar nombres falsos y enviarla igual"),
            1, "Ninguna recompensa dentro de un juego justifica dar datos de tu familia.", "datos personales", 2),

        // --- Fotos y videos (6) ---
        sc("Quieres subir una foto tuya con el uniforme de tu colegio a tu perfil público de un juego.",
            listOf("Subirla igual, se ve bien", "No subirla porque muestra el nombre del colegio", "Subirla pero recortar la cara"),
            1, "El uniforme puede revelar a qué colegio vas, aunque no se vea tu cara.", "fotos", 2),
        sc("Un contacto del chat de un juego te pide que le envíes una foto tuya 'para saber cómo eres'.",
            listOf("Enviar una foto tuya", "No enviarla y contárselo a un adulto", "Enviar la foto de otra persona diciendo que eres tú"),
            1, "No es necesario enviar fotos personales a alguien que solo conoces por internet.", "fotos", 2),
        sc("Quieres compartir una foto familiar de tus vacaciones en un grupo público del colegio.",
            listOf("Compartirla en el grupo público", "Compartirla solo con familiares por un medio privado", "Compartirla y etiquetar el hotel"),
            1, "Los grupos públicos pueden ser vistos por personas que no conoces; mejor usar canales privados y de confianza.", "fotos", 2),
        sc("Una app de edición de fotos pide acceso a todas tus fotos guardadas, no solo a la que quieres editar.",
            listOf("Darle acceso a todas las fotos sin pensarlo", "Revisar si puede elegir solo una foto, o preguntar a un adulto", "Borrar todas las fotos antes de usarla"),
            1, "Muchas apps de edición solo necesitan la foto que vas a editar, no todo tu álbum.", "fotos", 2),
        sc("Recibiste un video gracioso de un desconocido que pide que se lo reenvíes a 5 amigos con tus datos.",
            listOf("Reenviarlo con tus datos como pide", "No reenviarlo y contarle a un adulto", "Reenviarlo sin tus datos"),
            1, "Las cadenas que piden reenviar con datos personales suelen ser una forma de recolectar información.", "fotos", 1),
        sc("Tu app de juego permite poner una foto de perfil. Quieres usar una selfie con el número de tu casa visible al fondo.",
            listOf("Usarla igual, nadie se fija en el fondo", "Elegir otra foto donde no se vea el número de tu casa", "Recortar solo la cara y usarla igual"),
            1, "Revisar el fondo de una foto es un buen hábito: a veces revela más de lo que parece.", "fotos", 2),

        // --- Ubicación / geoetiquetado (5) ---
        sc("Un juego pide activar la ubicación en todo momento para 'mejorar tu experiencia', aunque no es un juego de mapas.",
            listOf("Activarla porque lo pide la app", "No activarla si el juego no la necesita para funcionar", "Activarla solo un ratito"),
            1, "Si el juego no depende de mapas o ubicación en tiempo real, no necesita ese permiso.", "ubicación", 2),
        sc("Estás publicando una foto desde el parque cerca de tu casa y la app te sugiere etiquetar el lugar exacto.",
            listOf("Etiquetar el lugar exacto", "No etiquetar la ubicación exacta", "Etiquetar un lugar cercano pero falso"),
            1, "Etiquetar la ubicación exacta cerca de tu casa puede revelar dónde vives.", "ubicación", 2),
        sc("Un amigo del chat te pregunta en qué barrio vives 'para ver si somos vecinos'.",
            listOf("Decirle el barrio exacto", "No compartir esa información con alguien que solo conoces en línea", "Decirle una ciudad distinta a la real"),
            1, "Aunque parezca inocente, ir dando pistas de ubicación puede sumar información sensible.", "ubicación", 2),
        sc("Vas a publicar que 'mañana viajamos de vacaciones toda la familia' en un perfil público.",
            listOf("Publicarlo antes del viaje", "Contarlo después de haber vuelto, o solo en privado con familiares", "Publicarlo con la fecha exacta de regreso"),
            1, "Anunciar que la casa quedará vacía, y cuándo, es información que conviene no publicar en abierto.", "ubicación", 2),
        sc("Una app de fotos añade automáticamente el lugar donde tomaste la foto. Vas a compartirla en un grupo grande.",
            listOf("Compartirla con la ubicación incluida", "Revisar y quitar la ubicación antes de compartir", "No darle importancia, es solo una foto"),
            1, "Conviene revisar y quitar los datos de ubicación antes de compartir fotos con muchas personas.", "ubicación", 3),

        // --- Contraseñas y cuentas compartidas (5) ---
        sc("Tu mejor amigo te pide la contraseña de tu cuenta del juego 'para jugar juntos'.",
            listOf("Dársela porque es tu amigo", "No compartirla; cada uno debe tener su propia cuenta", "Cambiarla después de dársela"),
            1, "Una contraseña es solo tuya, incluso con amigos de confianza: es mejor jugar cada uno con su cuenta.", "contraseñas", 1),
        sc("Un mensaje dice ser 'del soporte del juego' y pide tu usuario y contraseña para 'verificar tu cuenta'.",
            listOf("Enviar los datos porque dice ser soporte oficial", "No enviarlos; el soporte real nunca pide tu contraseña por chat", "Enviar solo el usuario, no la contraseña"),
            1, "Ningún soporte legítimo pide tu contraseña por chat o mensaje.", "contraseñas", 2),
        sc("Quieres anotar tu contraseña en un papel pegado en la pantalla de la computadora familiar.",
            listOf("Pegarla ahí para no olvidarla", "Guardarla en un lugar privado que solo tú y un adulto conozcan", "Compartirla verbalmente con toda la familia"),
            1, "Una contraseña visible para cualquiera que pase por ahí deja de ser secreta.", "contraseñas", 1),
        sc("Usas la misma contraseña para tu correo, tu juego favorito y una app de dibujo.",
            listOf("Está bien, así es más fácil de recordar", "Es mejor usar contraseñas distintas para cuentas distintas", "Solo importa la contraseña del correo"),
            1, "Si una cuenta es vulnerada y usas la misma clave en todas, las demás también quedan en riesgo.", "contraseñas", 2),
        sc("Un sitio te ofrece 'recordar tu contraseña' en una computadora del colegio que usan varios estudiantes.",
            listOf("Aceptar para no escribirla cada vez", "No aceptar en una computadora compartida", "Aceptar y luego borrar el historial"),
            1, "En dispositivos compartidos, lo más seguro es no guardar contraseñas.", "contraseñas", 2),

        // --- Formularios y encuestas online (4) ---
        sc("Una encuesta 'anónima' del colegio en internet pide tu nombre y salón antes de empezar.",
            listOf("Completarla igual, dice que es anónima", "Preguntar a un adulto o profesor si es necesario completar esos campos", "Completar con datos falsos"),
            1, "Si algo dice ser anónimo pero pide tu nombre, conviene aclarar la duda con un adulto antes de continuar.", "formularios", 2),
        sc("Un test de personalidad en línea pide acceso a tu lista de contactos para 'mostrarte resultados de tus amigos'.",
            listOf("Darle acceso a los contactos", "No darle acceso; el test puede hacerse sin eso", "Darle acceso solo por esta vez"),
            1, "Un test de personalidad no necesita tus contactos reales para funcionar.", "formularios", 2),
        sc("Un formulario para 'inscribirte a un torneo del juego' pide tu contraseña del juego como parte del registro.",
            listOf("Poner la contraseña real", "No completarlo; ningún torneo legítimo pide tu contraseña", "Poner una contraseña distinta a la real"),
            1, "Pedir tu contraseña real en un formulario de inscripción es una señal de alerta grave.", "formularios", 3),
        sc("Una app pide muchísimos datos (nombre, dirección, escuela, teléfono) solo para 'crear tu avatar'.",
            listOf("Completar todo para tener el avatar", "Completar solo lo mínimo necesario, con ayuda de un adulto", "Cerrar la app y no volver a abrirla nunca"),
            1, "Cuando una función simple pide datos de más, conviene revisar con un adulto qué es realmente necesario.", "formularios", 2),

        // --- Videollamadas y juegos multijugador (4) ---
        sc("Estás en una videollamada grupal del juego y alguien te pide activar la cámara y mostrar tu cuarto.",
            listOf("Mostrar el cuarto completo", "Mantener la cámara enfocada solo en ti, o no activarla", "Mostrarlo solo un segundo"),
            1, "Mostrar el fondo de tu casa a desconocidos puede revelar más de lo que crees.", "videollamadas", 2),
        sc("Un compañero de equipo del juego pide agregarte a una app de videollamadas distinta 'solo entre nosotros'.",
            listOf("Aceptar de inmediato", "Consultarlo con un adulto antes de aceptar", "Aceptar pero sin cámara"),
            1, "Cambiar a otra app fuera del juego es una decisión que conviene consultar con un adulto de confianza.", "videollamadas", 2),
        sc("En un juego multijugador, otro jugador insiste en saber tu nombre real y tu edad exacta para 'ser tu amigo del equipo'.",
            listOf("Decírselo para poder jugar juntos", "Seguir usando tu apodo del juego, sin datos reales", "Decirle solo la edad"),
            1, "Puedes jugar en equipo perfectamente usando solo tu apodo, sin dar datos reales.", "videollamadas", 1),
        sc("Un desconocido en el chat de voz del juego te pide que actives el micrófono en todo momento, incluso fuera de la partida.",
            listOf("Dejarlo activado todo el tiempo", "Activarlo solo durante la partida", "Activarlo pero silenciarte a ti mismo"),
            1, "El micrófono debería usarse solo cuando realmente hace falta para jugar.", "videollamadas", 2),

        // --- Información familiar / rutinas (3) ---
        sc("Un contacto en línea te pregunta a qué hora suelen salir tus padres a trabajar y a qué hora regresan.",
            listOf("Contarle los horarios", "No compartir la rutina de tu familia con un desconocido", "Contarle solo el horario de tu papá"),
            1, "Conocer la rutina de una familia puede usarse para saber cuándo la casa está sola; mejor no compartirla.", "información familiar", 2),
        sc("Alguien del chat del juego pregunta si tienes hermanos, sus edades y a qué colegio van.",
            listOf("Responder con todos los datos", "No compartir información de otros miembros de tu familia", "Responder solo las edades"),
            1, "La privacidad de tu familia también depende de ti: no compartas datos de tus hermanos con desconocidos.", "información familiar", 2),
        sc("Un formulario de un club online pregunta el nombre de tus padres, su trabajo y su teléfono.",
            listOf("Completarlo tú mismo sin avisar", "Pedirle a un adulto que revise el formulario contigo antes de enviarlo", "Completarlo con datos inventados"),
            1, "Cuando un formulario pide datos de adultos de la familia, lo correcto es que ellos lo revisen y decidan.", "información familiar", 1)
    )
}
