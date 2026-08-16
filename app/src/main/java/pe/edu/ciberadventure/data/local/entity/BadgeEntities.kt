package pe.edu.ciberadventure.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Tipo de criterio que desbloquea una insignia. La evaluación real ocurre en
 * domain/logic/BadgeEvaluator, en base a datos ya persistidos (no se otorgan
 * insignias "porque sí").
 */
enum class BadgeCriteriaType {
    MODULE_COMPLETE,   // completar el 100% de un módulo (criteriaModuleKey)
    PERFECT_MODULE,    // acertar todos los intentos de un módulo, min. N intentos
    TOTAL_POINTS,      // alcanzar X puntos totales
    MISSION_COMPLETE,  // completar la Misión Digital final
    ALL_MODULES        // completar los 6 módulos de la Academia
}

@Entity(tableName = "badge", indices = [Index(value = ["key"], unique = true)])
data class Badge(
    @PrimaryKey(autoGenerate = true)
    val badgeId: Long = 0L,
    val key: String,
    val title: String,
    val description: String,
    val iconEmoji: String,
    val criteriaType: BadgeCriteriaType,
    val criteriaValue: Int = 0,
    val criteriaModuleKey: String? = null
)

/**
 * Relación usuario-insignia. El índice único (userId, badgeId) garantiza que
 * cada insignia se pueda otorgar UNA sola vez por usuario ("premios únicos").
 */
@Entity(
    tableName = "user_badge",
    foreignKeys = [
        ForeignKey(entity = UserProfile::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = Badge::class, parentColumns = ["badgeId"], childColumns = ["badgeId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index(value = ["userId", "badgeId"], unique = true)]
)
data class UserBadge(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val userId: Long,
    val badgeId: Long,
    val earnedAt: Long = System.currentTimeMillis()
)
