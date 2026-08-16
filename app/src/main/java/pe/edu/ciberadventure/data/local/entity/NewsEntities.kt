package pe.edu.ciberadventure.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Titular/noticia ficticia que el jugador clasifica como real o falsa,
 * practicando pensamiento crítico y alfabetización mediática.
 */
@Entity(tableName = "fake_news")
data class FakeNews(
    @PrimaryKey(autoGenerate = true)
    val newsId: Long = 0L,
    val headline: String,
    val bodyText: String,
    val isFake: Boolean,
    val redFlags: List<String>,
    val topicCategory: String,
    val difficulty: Int = 1
)

@Entity(
    tableName = "news_attempt",
    foreignKeys = [
        ForeignKey(entity = UserProfile::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = FakeNews::class, parentColumns = ["newsId"], childColumns = ["newsId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId"), Index("newsId")]
)
data class NewsAttempt(
    @PrimaryKey(autoGenerate = true)
    val attemptId: Long = 0L,
    val userId: Long,
    val newsId: Long,
    val userJudgedFake: Boolean,
    val isCorrect: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
