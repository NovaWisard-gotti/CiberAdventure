package pe.edu.ciberadventure.domain.logic

/** Resultado del análisis de una contraseña. */
data class PasswordStrengthResult(
    val score: Int,               // 0..100
    val hasUpper: Boolean,
    val hasLower: Boolean,
    val hasDigit: Boolean,
    val hasSymbol: Boolean,
    val meetsMinLength: Boolean,
    val containsForbiddenData: Boolean,
    val passed: Boolean
)

/**
 * Motor real (no cosmético) del medidor de contraseñas. Es una clase de
 * dominio pura, sin dependencias de Android, para poder testearla en JVM.
 *
 * Reglas:
 * - +20 puntos por cada criterio cumplido (mayúscula, minúscula, número,
 *   símbolo, longitud mínima) = hasta 100.
 * - Si la contraseña contiene alguno de los datos prohibidos (nombre,
 *   mascota, fecha, etc.), el puntaje se penaliza fuertemente y NUNCA se
 *   considera aprobada, sin importar cuán "compleja" parezca.
 * - "passed" exige score >= 60 Y no contener datos prohibidos Y cumplir la
 *   longitud mínima.
 */
object PasswordStrengthEvaluator {

    private val symbolRegex = Regex("[^A-Za-z0-9]")

    fun evaluate(password: String, minLength: Int, forbiddenHints: List<String>): PasswordStrengthResult {
        val hasUpper = password.any { it.isUpperCase() }
        val hasLower = password.any { it.isLowerCase() }
        val hasDigit = password.any { it.isDigit() }
        val hasSymbol = symbolRegex.containsMatchIn(password)
        val meetsMinLength = password.length >= minLength

        val lowerPassword = password.lowercase()
        val containsForbidden = forbiddenHints.any { hint ->
            hint.isNotBlank() && lowerPassword.contains(hint.lowercase())
        }

        var score = 0
        if (hasUpper) score += 20
        if (hasLower) score += 20
        if (hasDigit) score += 20
        if (hasSymbol) score += 20
        if (meetsMinLength) score += 20

        if (containsForbidden) {
            score = (score - 40).coerceAtLeast(0)
        }
        if (password.isBlank()) {
            score = 0
        }

        val passed = score >= 60 && meetsMinLength && !containsForbidden

        return PasswordStrengthResult(
            score = score,
            hasUpper = hasUpper,
            hasLower = hasLower,
            hasDigit = hasDigit,
            hasSymbol = hasSymbol,
            meetsMinLength = meetsMinLength,
            containsForbiddenData = containsForbidden,
            passed = passed
        )
    }

    /** Etiqueta legible en español para mostrar en la UI, derivada del puntaje. */
    fun label(score: Int): String = when {
        score >= 80 -> "Muy fuerte"
        score >= 60 -> "Fuerte"
        score >= 40 -> "Regular"
        score >= 20 -> "Débil"
        else -> "Muy débil"
    }
}
