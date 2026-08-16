package pe.edu.ciberadventure.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Tipos de permiso simulados dentro del juego. IMPORTANTE: esto NO dispara
 * ningún permiso real de Android; es un diálogo propio de Compose que imita
 * la idea de una app pidiendo acceso a cámara/micrófono/ubicación/contactos.
 */
enum class SimulatedPermissionType {
    CAMARA, MICROFONO, UBICACION, CONTACTOS
}

@Entity(tableName = "permission_scenario")
data class PermissionScenario(
    @PrimaryKey(autoGenerate = true)
    val scenarioId: Long = 0L,
    val fakeAppName: String,
    val fakeAppDescription: String,
    val permissionRequested: SimulatedPermissionType,
    val isJustified: Boolean,
    val explanation: String,
    val difficulty: Int = 1
)

@Entity(
    tableName = "permission_attempt",
    foreignKeys = [
        ForeignKey(entity = UserProfile::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = PermissionScenario::class, parentColumns = ["scenarioId"], childColumns = ["scenarioId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId"), Index("scenarioId")]
)
data class PermissionAttempt(
    @PrimaryKey(autoGenerate = true)
    val attemptId: Long = 0L,
    val userId: Long,
    val scenarioId: Long,
    val userJudgedJustified: Boolean,
    val isCorrect: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
