package pe.edu.ciberadventure.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import pe.edu.ciberadventure.data.local.entity.FakeNews
import pe.edu.ciberadventure.data.local.entity.NewsAttempt

@Dao
interface NewsDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertNews(news: List<FakeNews>)

    @Query("SELECT COUNT(*) FROM fake_news")
    suspend fun countNews(): Int

    @Query("SELECT * FROM fake_news ORDER BY difficulty ASC, newsId ASC")
    suspend fun getAllNews(): List<FakeNews>

    @Query("SELECT * FROM fake_news WHERE newsId = :id")
    suspend fun getNewsItem(id: Long): FakeNews?

    @Insert
    suspend fun insertAttempt(attempt: NewsAttempt): Long

    @Query("SELECT * FROM news_attempt WHERE userId = :userId ORDER BY timestamp DESC")
    fun observeAttempts(userId: Long): Flow<List<NewsAttempt>>

    @Query("SELECT newsId FROM news_attempt WHERE userId = :userId")
    suspend fun getAttemptedNewsIds(userId: Long): List<Long>

    @Query("SELECT COUNT(*) FROM news_attempt WHERE userId = :userId")
    suspend fun countAttempts(userId: Long): Int

    @Query("SELECT COUNT(*) FROM news_attempt WHERE userId = :userId AND isCorrect = 1")
    suspend fun countCorrect(userId: Long): Int
}
