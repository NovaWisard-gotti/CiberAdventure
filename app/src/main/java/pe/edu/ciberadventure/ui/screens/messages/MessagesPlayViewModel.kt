package pe.edu.ciberadventure.ui.screens.messages

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.FakeMessage
import pe.edu.ciberadventure.data.repository.MessageRepository

data class MessagesPlayUiState(
    val loading: Boolean = true,
    val message: FakeMessage? = null,
    val userJudgment: Boolean? = null,
    val isCorrect: Boolean? = null,
    val moduleFinished: Boolean = false,
    val newBadges: List<Badge> = emptyList(),
    val attempted: Int = 0,
    val correct: Int = 0
)

class MessagesPlayViewModel(private val userId: Long, private val repository: MessageRepository) : ViewModel() {

    private val _state = MutableStateFlow(MessagesPlayUiState())
    val state: StateFlow<MessagesPlayUiState> = _state.asStateFlow()

    init { loadNext() }

    private fun loadNext() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, userJudgment = null, isCorrect = null, newBadges = emptyList())
            val next = repository.getNextMessage(userId)
            val (attempted, correct) = repository.stats(userId)
            _state.value = _state.value.copy(loading = false, message = next, moduleFinished = next == null, attempted = attempted, correct = correct)
        }
    }

    fun submitJudgment(judgedRisky: Boolean) {
        val message = _state.value.message ?: return
        if (_state.value.userJudgment != null) return
        viewModelScope.launch {
            val result = repository.submitAttempt(userId, message.messageId, judgedRisky)
            _state.value = _state.value.copy(
                userJudgment = judgedRisky,
                isCorrect = judgedRisky == message.isRisky,
                newBadges = result.newBadges
            )
        }
    }

    fun continueNext() = loadNext()
}
