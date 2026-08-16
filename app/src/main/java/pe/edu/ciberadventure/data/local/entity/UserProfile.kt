package pe.edu.ciberadventure.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Perfil local del jugador. No se solicitan datos identificables reales:
 * solo un alias elegido libremente y un avatar (emoji/ícono).
 * Varios perfiles pueden convivir en el mismo dispositivo (por ejemplo,
 * hermanos que comparten la tablet), cada uno con su propio progreso.
 */
@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey(autoGenerate = true)
    val userId: Long = 0L,
    val alias: String,
    val avatarEmoji: String = "🦊",
    val createdAt: Long = System.currentTimeMillis(),
    val totalPoints: Int = 0,
    val currentLevel: Int = 1,
    val missionCompleted: Boolean = false,
    val missionScore: Int = 0,
    val missionCompletedAt: Long? = null,
    val certificateIssued: Boolean = false,
    val certificateIssuedAt: Long? = null
)
