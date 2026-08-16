package pe.edu.ciberadventure.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Reto del "constructor de contraseñas". El jugador escribe una contraseña
 * en un campo de texto real y un medidor (ver domain/logic/PasswordStrengthEvaluator)
 * calcula su fortaleza en vivo, comprobando además que no contenga los datos
 * personales listados en [forbiddenHints] (nombre, mascota, fecha, etc.).
 */
@Entity(tableName = "password_challenge")
data class PasswordChallenge(
    @PrimaryKey(autoGenerate = true)
    val challengeId: Long = 0L,
    val promptText: String,
    val characterContext: String,
    val forbiddenHints: List<String>,
    val minLength: Int = 8,
    val difficulty: Int = 1
)

/**
 * Por privacidad, NO se persiste el texto de la contraseña introducida:
 * solo métricas derivadas (longitud, puntuación, si aprobó). Esto es a la
 * vez una buena práctica real y una coherencia pedagógica con el propio
 * contenido de la app.
 */
@Entity(
    tableName = "password_attempt",
    foreignKeys = [
        ForeignKey(entity = UserProfile::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = PasswordChallenge::class, parentColumns = ["challengeId"], childColumns = ["challengeId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId"), Index("challengeId")]
)
data class PasswordAttempt(
    @PrimaryKey(autoGenerate = true)
    val attemptId: Long = 0L,
    val userId: Long,
    val challengeId: Long,
    val passwordLength: Int,
    val strengthScore: Int,
    val containedForbiddenData: Boolean,
    val passed: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
