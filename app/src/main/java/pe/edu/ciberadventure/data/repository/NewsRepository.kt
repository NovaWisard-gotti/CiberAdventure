package pe.edu.ciberadventure.data.repository

import pe.edu.ciberadventure.data.local.AppDatabase
import pe.edu.ciberadventure.data.local.entity.FakeNews
import pe.edu.ciberadventure.data.local.entity.NewsAttempt
import pe.edu.ciberadventure.data.local.seed.ModuleKeys

class NewsRepository(private val db: AppDatabase, private val coordinator: GameplayCoordinator) {

    private val dao = db.newsDao()

    suspend fun getAllNews(): List<FakeNews> = dao.getAllNews()

    suspend fun getNextNews(userId: Long): FakeNews? {
        val attempted = dao.getAttemptedNewsIds(userId).toSet()
        return dao.getAllNews().firstOrNull { it.newsId !in attempted }
    }

    suspend fun submitAttempt(userId: Long, newsId: Long, userJudgedFake: Boolean): GameplayCoordinator.AttemptResult {
        val news = dao.getNewsItem(newsId) ?: return GameplayCoordinator.AttemptResult(0, emptyList())
        val isCorrect = userJudgedFake == news.isFake
        dao.insertAttempt(NewsAttempt(userId = userId, newsId = newsId, userJudgedFake = userJudgedFake, isCorrect = isCorrect))
        return coordinator.registerContentAttempt(userId, ModuleKeys.NEWS, isCorrect)
    }

    suspend fun stats(userId: Long): Pair<Int, Int> = dao.countAttempts(userId) to dao.countCorrect(userId)
}
