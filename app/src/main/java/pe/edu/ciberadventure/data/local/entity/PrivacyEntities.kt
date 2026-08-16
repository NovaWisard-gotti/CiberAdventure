package pe.edu.ciberadventure.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Situación de privacidad: el jugador decide qué hacer ante una petición de
 * datos personales, fotos, ubicación, etc. [options] guarda entre 3 y 4
 * alternativas; [correctOptionIndex] apunta a la mejor práctica.
 */
@Entity(tableName = "privacy_scenario")
data class PrivacyScenario(
    @PrimaryKey(autoGenerate = true)
    val scenarioId: Long = 0L,
    val situationText: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String,
    val category: String,
    val difficulty: Int = 1
)

@Entity(
    tableName = "privacy_attempt",
    foreignKeys = [
        ForeignKey(entity = UserProfile::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = PrivacyScenario::class, parentColumns = ["scenarioId"], childColumns = ["scenarioId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId"), Index("scenarioId")]
)
data class PrivacyAttempt(
    @PrimaryKey(autoGenerate = true)
    val attemptId: Long = 0L,
    val userId: Long,
    val scenarioId: Long,
    val selectedOptionIndex: Int,
    val isCorrect: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
