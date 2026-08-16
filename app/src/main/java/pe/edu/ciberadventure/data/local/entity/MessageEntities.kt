package pe.edu.ciberadventure.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Mensaje ficticio (chat/SMS simulado) que el jugador debe clasificar como
 * "seguro" o "sospechoso". [redFlags] explica, tras responder, qué detalles
 * delatan al mensaje sospechoso (o por qué el mensaje legítimo lo es).
 */
@Entity(tableName = "fake_message")
data class FakeMessage(
    @PrimaryKey(autoGenerate = true)
    val messageId: Long = 0L,
    val senderName: String,
    val messageText: String,
    val isRisky: Boolean,
    val redFlags: List<String>,
    val category: String,
    val difficulty: Int = 1
)

@Entity(
    tableName = "message_attempt",
    foreignKeys = [
        ForeignKey(entity = UserProfile::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = FakeMessage::class, parentColumns = ["messageId"], childColumns = ["messageId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId"), Index("messageId")]
)
data class MessageAttempt(
    @PrimaryKey(autoGenerate = true)
    val attemptId: Long = 0L,
    val userId: Long,
    val messageId: Long,
    val userJudgedRisky: Boolean,
    val isCorrect: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
