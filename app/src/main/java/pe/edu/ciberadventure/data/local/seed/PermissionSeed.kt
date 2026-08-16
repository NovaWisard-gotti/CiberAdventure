package pe.edu.ciberadventure.data.local.seed

import pe.edu.ciberadventure.data.local.entity.PermissionScenario
import pe.edu.ciberadventure.data.local.entity.SimulatedPermissionType

/**
 * 18 escenarios de apps FICTICIAS que piden un permiso simulado. El jugador
 * decide si el permiso "parece relacionado" con lo que la app dice hacer.
 * Ningún permiso real de Android se solicita en ningún momento.
 */
object PermissionSeed {

    private fun p(
        appName: String,
        appDescription: String,
        permission: SimulatedPermissionType,
        justified: Boolean,
        explanation: String,
        difficulty: Int = 1
    ) = PermissionScenario(
        fakeAppName = appName,
        fakeAppDescription = appDescription,
        permissionRequested = permission,
        isJustified = justified,
        explanation = explanation,
        difficulty = difficulty
    )

    fun list(): List<PermissionScenario> = listOf(
        // Cámara (5)
        p("FotoMágica", "una app para tomar fotos y aplicarles filtros divertidos", SimulatedPermissionType.CAMARA, true,
            "Una app de fotos necesita la cámara para poder tomar las fotos que edita.", 1),
        p("Videollama+", "una app para hacer videollamadas con la familia", SimulatedPermissionType.CAMARA, true,
            "Una app de videollamadas necesita la cámara para transmitir video.", 1),
        p("CalculaFácil", "una app para hacer cálculos matemáticos rápidos", SimulatedPermissionType.CAMARA, false,
            "Una calculadora no necesita la cámara para sumar o restar números.", 1),
        p("EscanerQR Junior", "una app para escanear códigos QR de la tarea del colegio", SimulatedPermissionType.CAMARA, true,
            "Escanear un código QR requiere usar la cámara para leerlo.", 1),
        p("ListaDeCanciones", "una app para organizar tu lista de canciones favoritas", SimulatedPermissionType.CAMARA, false,
            "Organizar una lista de canciones no requiere tomar fotos ni video.", 2),

        // Micrófono (4)
        p("GrabaVoz", "una app para grabar notas de voz para no olvidar tareas", SimulatedPermissionType.MICROFONO, true,
            "Grabar notas de voz necesita el micrófono para captar el sonido.", 1),
        p("KaraokeKids", "una app para cantar tus canciones favoritas con puntaje", SimulatedPermissionType.MICROFONO, true,
            "Un juego de karaoke necesita el micrófono para escuchar cómo cantas.", 1),
        p("GaleriaFotos+", "una app para organizar las fotos guardadas en tu galería", SimulatedPermissionType.MICROFONO, false,
            "Organizar fotos guardadas no requiere escuchar sonido con el micrófono.", 2),
        p("Calendario Escolar", "una app para anotar las fechas de tareas y exámenes", SimulatedPermissionType.MICROFONO, false,
            "Anotar fechas en un calendario no necesita acceso al micrófono.", 2),

        // Ubicación (4)
        p("Clima Ya", "una app que muestra el pronóstico del tiempo de tu ciudad", SimulatedPermissionType.UBICACION, true,
            "Para mostrar el clima de tu zona, la app necesita saber dónde estás.", 1),
        p("BuscaTesoro AR", "un juego de búsqueda del tesoro que usa el mapa de tu barrio", SimulatedPermissionType.UBICACION, true,
            "Un juego basado en mapas reales necesita la ubicación para funcionar.", 2),
        p("DibujaLibre", "una app para dibujar y colorear con distintos pinceles", SimulatedPermissionType.UBICACION, false,
            "Dibujar en una pantalla no tiene relación con saber dónde estás.", 1),
        p("Linterna Fácil", "una app que convierte el flash del teléfono en linterna", SimulatedPermissionType.UBICACION, false,
            "Encender una linterna no requiere saber tu ubicación.", 1),

        // Contactos (5)
        p("NotasRápidas", "una app para escribir notas y recordatorios personales", SimulatedPermissionType.CONTACTOS, false,
            "Escribir notas personales no requiere acceder a tu lista de contactos.", 1),
        p("PintaConAmigos", "un juego de dibujo donde invitas a un amigo a jugar contigo escribiendo su apodo", SimulatedPermissionType.CONTACTOS, false,
            "Se puede invitar a un amigo con su apodo del juego, sin necesidad de leer toda tu lista de contactos.", 2),
        p("Agenda Familiar", "una app creada por tu familia para compartir el horario de actividades entre ustedes", SimulatedPermissionType.CONTACTOS, true,
            "Una app pensada para coordinar horarios entre familiares puede necesitar acceder a esos contactos específicos.", 3),
        p("MúsicaMix", "una app para escuchar listas de canciones", SimulatedPermissionType.CONTACTOS, false,
            "Escuchar música no tiene relación con acceder a tu lista de contactos.", 1),
        p("JuegoPuzzle", "un juego de rompecabezas para jugar solo, sin conexión a internet", SimulatedPermissionType.CONTACTOS, false,
            "Un juego de rompecabezas para un solo jugador no necesita tus contactos.", 1)
    )
}
