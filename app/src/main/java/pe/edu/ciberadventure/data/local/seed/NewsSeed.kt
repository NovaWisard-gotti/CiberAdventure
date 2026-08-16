package pe.edu.ciberadventure.data.local.seed

import pe.edu.ciberadventure.data.local.entity.FakeNews

/**
 * 20 titulares ficticios (10 falsos, 10 verosímiles) sobre temas neutros
 * (animales, ciencia, tecnología, escuela) para practicar alfabetización
 * mediática sin usar personas, marcas o hechos reales.
 */
object NewsSeed {

    private fun n(
        headline: String,
        body: String,
        fake: Boolean,
        flags: List<String>,
        topic: String,
        difficulty: Int = 1
    ) = FakeNews(
        headline = headline,
        bodyText = body,
        isFake = fake,
        redFlags = flags,
        topicCategory = topic,
        difficulty = difficulty
    )

    fun list(): List<FakeNews> = listOf(
        // Falsas (10)
        n("¡INCREÍBLE! Un perro aprendió a hablar español perfectamente en un día",
            "Según 'testigos', un perro de un pueblo comenzó a hablar de la nada. No hay video, ni nombre del pueblo, ni fuente científica.",
            true, listOf("Afirmación imposible", "Sin fuente verificable", "Uso de mayúsculas para exagerar"), "animales", 1),
        n("Descubren que comer chocolate todos los días te hace invisible",
            "Una publicación asegura este 'descubrimiento' sin mencionar ningún estudio, universidad o científico responsable.",
            true, listOf("Afirmación imposible", "No cita ningún estudio real", "Suena a broma"), "ciencia", 1),
        n("Un colegio anuncia que las tareas quedan prohibidas para siempre a partir de mañana",
            "El texto no menciona qué colegio, ni autoridad educativa alguna, y se comparte solo por cadenas de mensajes.",
            true, listOf("No identifica la fuente", "Anuncio demasiado bueno para ser cierto", "Se difunde solo por cadenas"), "escuela", 1),
        n("Encuentran una isla flotante hecha completamente de caramelo en el océano",
            "La nota no incluye coordenadas, fotos reales ni ninguna institución que respalde el hallazgo.",
            true, listOf("Afirmación fantástica", "Sin evidencia ni fuente", "No hay institución responsable"), "ciencia", 1),
        n("Un videojuego nuevo te da vida real ilimitada si juegas 3 horas seguidas",
            "El texto promete un efecto imposible en la vida real y pide compartir el enlace con 10 amigos para 'activarlo'.",
            true, listOf("Promesa imposible", "Pide reenviar en cadena"), "tecnología", 1),
        n("Científicos anuncian que la Tierra dejará de girar el próximo viernes por la tarde",
            "No se menciona ninguna agencia espacial ni fuente científica; el texto solo busca generar miedo y que se comparta rápido.",
            true, listOf("Afirmación físicamente imposible", "No cita ninguna fuente científica", "Busca generar alarma"), "ciencia", 2),
        n("Un gato se convierte en alcalde de su ciudad tras ganar una elección secreta",
            "La nota no indica ciudad, fecha ni ninguna autoridad electoral, y las imágenes son dibujos, no fotografías.",
            true, listOf("No hay ciudad ni fecha concretas", "No hay fuente oficial", "Imágenes que no son reales"), "curiosidades", 1),
        n("Bebiendo solo jugo de naranja puedes crecer 10 centímetros en una semana",
            "No cita ningún médico, estudio ni institución de salud; solo repite la afirmación con signos de exclamación.",
            true, listOf("Afirmación exagerada e imposible", "Sin respaldo médico", "Uso excesivo de exclamaciones"), "salud", 2),
        n("Aparece un mensaje que dice que si no lo compartes con 20 personas, tu consola dejará de funcionar",
            "Es una cadena típica sin relación real entre compartir un mensaje y el funcionamiento de un aparato electrónico.",
            true, listOf("Amenaza sin lógica", "Pide reenviar en cadena", "Sin fuente alguna"), "tecnología", 1),
        n("Un río comenzó a fluir hacia arriba tras un 'fenómeno misterioso' que nadie puede explicar",
            "El texto no menciona ubicación exacta, institución geográfica ni evidencia visual verificable.",
            true, listOf("Contradice leyes físicas conocidas", "Sin ubicación verificable", "Sin fuente científica"), "ciencia", 2),

        // Verosímiles / reales dentro de la ficción del juego (10)
        n("Investigadores documentan una nueva especie de rana en un bosque tropical",
            "Un equipo de biólogos publicó fotografías, medidas y una descripción detallada del hallazgo en una revista científica.",
            false, listOf("Cita a un equipo de investigación", "Incluye datos verificables", "Fuente con revisión científica"), "animales", 2),
        n("Un colegio instala paneles solares para reducir el consumo de electricidad",
            "La institución explicó el proyecto, su costo aproximado y el tiempo estimado para recuperar la inversión.",
            false, listOf("Explica el proyecto con detalles concretos", "Menciona a la institución responsable"), "escuela", 1),
        n("Una app educativa gratuita ayuda a estudiantes a practicar matemáticas con ejercicios interactivos",
            "El artículo describe las funciones de la app, quién la desarrolló y en qué tiendas está disponible.",
            false, listOf("Describe funciones concretas y verificables", "Identifica al desarrollador"), "tecnología", 1),
        n("Un grupo de estudiantes gana un concurso de robótica escolar con un robot reciclador",
            "La nota incluye el nombre del colegio, la categoría del concurso y una foto del equipo con su proyecto.",
            false, listOf("Incluye nombre de institución y categoría", "Detalles verificables"), "escuela", 1),
        n("Astrónomos observan una lluvia de meteoros visible sin telescopio la próxima semana",
            "El artículo indica el nombre del fenómeno astronómico, la mejor hora para observarlo y recomendaciones de seguridad.",
            false, listOf("Cita el nombre del fenómeno", "Da recomendaciones prácticas y verificables"), "ciencia", 2),
        n("Una biblioteca municipal lanza un club de lectura gratuito para niños los sábados",
            "La nota detalla el horario, la edad recomendada y cómo inscribirse en la biblioteca.",
            false, listOf("Detalles concretos de horario e inscripción", "Fuente identificable: la biblioteca"), "escuela", 1),
        n("Un estudio muestra que dormir suficientes horas mejora la concentración en clase",
            "El artículo resume los resultados de una investigación y recomienda horas de sueño según la edad.",
            false, listOf("Basado en una investigación con datos", "Recomendaciones específicas y razonables"), "salud", 2),
        n("Una empresa de videojuegos lanza una actualización con nuevos niveles y corrección de errores",
            "El comunicado detalla qué cambia en la actualización y cómo descargarla desde la tienda oficial.",
            false, listOf("Explica cambios concretos", "Indica un canal oficial de descarga"), "tecnología", 1),
        n("Voluntarios plantan 200 árboles en un parque como parte de una campaña ambiental",
            "La nota incluye el nombre del parque, la cantidad de árboles y la organización que coordinó la actividad.",
            false, listOf("Cifras y ubicación concretas", "Organización identificable"), "medio ambiente", 1),
        n("Un museo de ciencias abre una nueva sala interactiva sobre el espacio",
            "El artículo describe las actividades de la sala, el horario del museo y el costo de la entrada para estudiantes.",
            false, listOf("Detalles verificables de horario y costo", "Fuente identificable: el museo"), "ciencia", 1)
    )
}
