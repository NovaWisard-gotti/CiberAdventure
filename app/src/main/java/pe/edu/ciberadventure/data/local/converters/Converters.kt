package pe.edu.ciberadventure.data.local.converters

import androidx.room.TypeConverter

/**
 * Convertidores de tipo para Room.
 * Se evita una dependencia externa de JSON (Gson/Moshi): las listas cortas de
 * cadenas (opciones de un reto, "banderas rojas", etc.) se serializan con un
 * delimitador reservado que no aparece en el contenido educativo real.
 */
class Converters {

    private val delimiter = "|~|"

    @TypeConverter
    fun fromStringList(value: List<String>?): String {
        if (value.isNullOrEmpty()) return ""
        return value.joinToString(separator = delimiter)
    }

    @TypeConverter
    fun toStringList(value: String?): List<String> {
        if (value.isNullOrBlank()) return emptyList()
        return value.split(delimiter)
    }
}
