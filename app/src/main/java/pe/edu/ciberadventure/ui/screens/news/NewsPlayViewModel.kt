package pe.edu.ciberadventure.ui.screens.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.FakeNews
import pe.edu.ciberadventure.data.repository.NewsRepository

data class NewsPlayUiState(
    val loading: Boolean = true,
    val news: FakeNews? = null,
    val userJudgment: Boolean? = null,
    val isCorrect: Boolean? = null,
    val moduleFinished: Boolean = false,
    val newBadges: List<Badge> = emptyList(),
    val attempted: Int = 0,
    val correct: Int = 0
)

class NewsPlayViewModel(private val userId: Long, private val repository: NewsRepository) : ViewModel() {

    private val _state = MutableStateFlow(NewsPlayUiState())
    val state: StateFlow<NewsPlayUiState> = _state.asStateFlow()

    init { loadNext() }

    private fun loadNext() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, userJudgment = null, isCorrect = null, newBadges = emptyList())
            val next = repository.getNextNews(userId)
            val (attempted, correct) = repository.stats(userId)
            _state.value = _state.value.copy(loading = false, news = next, moduleFinished = next == null, attempted = attempted, correct = correct)
        }
    }

    fun submitJudgment(judgedFake: Boolean) {
        val news = _state.value.news ?: return
        if (_state.value.userJudgment != null) return
        viewModelScope.launch {
            val result = repository.submitAttempt(userId, news.newsId, judgedFake)
            _state.value = _state.value.copy(
                userJudgment = judgedFake,
                isCorrect = judgedFake == news.isFake,
                newBadges = result.newBadges
            )
        }
    }

    fun continueNext() = loadNext()
}
