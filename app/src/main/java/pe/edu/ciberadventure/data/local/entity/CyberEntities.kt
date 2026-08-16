package pe.edu.ciberadventure.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Situación de convivencia digital / ciberacoso, redactada en tono neutro y
 * sin detalles intensos, orientada a que el jugador identifique la respuesta
 * más segura (guardar evidencia, bloquear, pedir ayuda a un adulto, no
 * responder con agresividad).
 */
@Entity(tableName = "cyber_scenario")
data class CyberScenario(
    @PrimaryKey(autoGenerate = true)
    val scenarioId: Long = 0L,
    val situationText: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String,
    val difficulty: Int = 1
)

@Entity(
    tableName = "cyber_attempt",
    foreignKeys = [
        ForeignKey(entity = UserProfile::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = CyberScenario::class, parentColumns = ["scenarioId"], childColumns = ["scenarioId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId"), Index("scenarioId")]
)
data class CyberAttempt(
    @PrimaryKey(autoGenerate = true)
    val attemptId: Long = 0L,
    val userId: Long,
    val scenarioId: Long,
    val selectedOptionIndex: Int,
    val isCorrect: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
