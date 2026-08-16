package pe.edu.ciberadventure.data.local.seed

import pe.edu.ciberadventure.data.local.entity.PasswordChallenge

/**
 * 20 retos del "constructor de contraseñas". Cada reto da un personaje
 * ficticio con datos personales que el jugador debe EVITAR al escribir la
 * contraseña (domain/logic/PasswordStrengthEvaluator revisa esto en vivo).
 */
object PasswordSeed {

    private fun ch(
        prompt: String,
        context: String,
        forbidden: List<String>,
        minLength: Int = 8,
        difficulty: Int = 1
    ) = PasswordChallenge(
        promptText = prompt,
        characterContext = context,
        forbiddenHints = forbidden,
        minLength = minLength,
        difficulty = difficulty
    )

    fun list(): List<PasswordChallenge> = listOf(
        ch("Crea una contraseña segura para la cuenta de juego de Mateo.", "Mateo tiene un perro llamado Rocky y nació en 2014.", listOf("mateo", "rocky", "2014"), 8, 1),
        ch("Ayuda a Valentina a crear una contraseña para su cuenta de dibujo.", "Valentina ama el fútbol y su equipo favorito es 'Los Cóndores'.", listOf("valentina", "condores", "futbol"), 8, 1),
        ch("Crea una contraseña para el correo escolar de Diego.", "Diego cumple años el 15 de marzo y su gato se llama Michi.", listOf("diego", "michi", "marzo"), 8, 1),
        ch("Ayuda a Camila con la contraseña de su cuenta de música.", "Camila vive en la calle Los Pinos y su color favorito es el morado.", listOf("camila", "pinos", "morado"), 8, 2),
        ch("Crea una contraseña para el juego favorito de Joaquín.", "Joaquín nació en el año 2013 y tiene un hámster llamado Nube.", listOf("joaquin", "nube", "2013"), 8, 2),
        ch("Ayuda a Sofía a asegurar su cuenta de dibujo digital.", "Sofía tiene 10 años y su mascota se llama Luna.", listOf("sofia", "luna", "10"), 8, 1),
        ch("Crea una contraseña para la cuenta de videojuegos de Lucas.", "Lucas es fanático de los dinosaurios y nació en 2012.", listOf("lucas", "dinosaurio", "2012"), 8, 2),
        ch("Ayuda a Renata a proteger su cuenta de lectura digital.", "Renata vive con su abuela Carmen y su conejo se llama Copito.", listOf("renata", "carmen", "copito"), 8, 2),
        ch("Crea una contraseña para el club de ciencias en línea de Emilio.", "Emilio ama el espacio y su perro se llama Cometa.", listOf("emilio", "cometa", "espacio"), 10, 3),
        ch("Ayuda a Antonella a crear una contraseña para su cuenta de arte.", "Antonella nació el 2011 y su color favorito es el turquesa.", listOf("antonella", "2011", "turquesa"), 8, 2),
        ch("Crea una contraseña para la cuenta de música de Benjamín.", "Benjamín toca la guitarra y su pez se llama Burbuja.", listOf("benjamin", "burbuja", "guitarra"), 8, 1),
        ch("Ayuda a Martina a asegurar su perfil del club de lectura.", "Martina vive en el edificio Los Álamos y le encanta el ajedrez.", listOf("martina", "alamos", "ajedrez"), 10, 3),
        ch("Crea una contraseña para la cuenta de robótica de Tomás.", "Tomás construyó un robot llamado Chispa y nació en 2013.", listOf("tomas", "chispa", "2013"), 10, 3),
        ch("Ayuda a Isabella a crear una contraseña para su cuenta de videos educativos.", "Isabella tiene un canario llamado Sol y ama la natación.", listOf("isabella", "sol", "natacion"), 8, 2),
        ch("Crea una contraseña para el foro de dibujo de Nicolás.", "Nicolás nació el 2012 y su tortuga se llama Trueno.", listOf("nicolas", "trueno", "2012"), 8, 2),
        ch("Ayuda a Fernanda a proteger su cuenta del club de matemáticas.", "Fernanda vive en la avenida Las Palmeras y su perro es Toby.", listOf("fernanda", "palmeras", "toby"), 10, 3),
        ch("Crea una contraseña para la cuenta de idiomas de Gabriel.", "Gabriel ama el básquetbol y nació en el año 2014.", listOf("gabriel", "basquetbol", "2014"), 8, 1),
        ch("Ayuda a Daniela a asegurar su cuenta del club de teatro.", "Daniela tiene un loro llamado Pepe y cumple años en julio.", listOf("daniela", "pepe", "julio"), 8, 2),
        ch("Crea una contraseña para la cuenta de programación de Álvaro.", "Álvaro construyó su primer juego a los 10 años y su gato es Byte.", listOf("alvaro", "byte", "10"), 10, 3),
        ch("Ayuda a Julieta a proteger su diario digital.", "Julieta vive en el barrio Miraflores y su pez dorado se llama Oro.", listOf("julieta", "miraflores", "oro"), 8, 2)
    )
}
