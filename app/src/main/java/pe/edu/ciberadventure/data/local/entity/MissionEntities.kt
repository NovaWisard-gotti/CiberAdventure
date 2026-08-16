package pe.edu.ciberadventure.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Pregunta de la Misión Digital final. Cada una está temáticamente asociada
 * a uno de los seis módulos ([moduleRefKey]) para que el desafío final
 * combine decisiones de todas las áreas aprendidas.
 */
@Entity(tableName = "final_mission")
data class FinalMission(
    @PrimaryKey(autoGenerate = true)
    val missionQuestionId: Long = 0L,
    val orderIndex: Int,
    val moduleRefKey: String,
    val situationText: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String
)

/**
 * Un intento de una pregunta de la misión, agrupado por [sessionId] (un
 * mismo recorrido completo de las 10 preguntas comparte el mismo valor,
 * generado con la hora de inicio de la partida).
 */
@Entity(
    tableName = "final_mission_attempt",
    foreignKeys = [
        ForeignKey(entity = UserProfile::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = FinalMission::class, parentColumns = ["missionQuestionId"], childColumns = ["missionQuestionId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId"), Index("missionQuestionId"), Index("sessionId")]
)
data class FinalMissionAttempt(
    @PrimaryKey(autoGenerate = true)
    val attemptId: Long = 0L,
    val userId: Long,
    val missionQuestionId: Long,
    val sessionId: Long,
    val selectedOptionIndex: Int,
    val isCorrect: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
