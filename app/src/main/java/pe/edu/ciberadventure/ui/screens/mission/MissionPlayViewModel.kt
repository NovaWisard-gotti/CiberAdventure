package pe.edu.ciberadventure.ui.screens.mission

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.FinalMission
import pe.edu.ciberadventure.data.repository.MissionRepository

data class MissionPlayUiState(
    val loading: Boolean = true,
    val questions: List<FinalMission> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOption: Int? = null,
    val isCorrect: Boolean? = null,
    val correctSoFar: Int = 0,
    val finished: Boolean = false,
    val newBadges: List<Badge> = emptyList()
)

class MissionPlayViewModel(
    private val userId: Long,
    private val sessionId: Long,
    private val repository: MissionRepository
) : ViewModel() {

    private val _state = MutableStateFlow(MissionPlayUiState())
    val state: StateFlow<MissionPlayUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val questions = repository.getAllQuestions()
            _state.value = _state.value.copy(loading = false, questions = questions)
        }
    }

    fun submitAnswer(optionIndex: Int) {
        val current = _state.value
        if (current.selectedOption != null) return
        val question = current.questions.getOrNull(current.currentIndex) ?: return
        viewModelScope.launch {
            val result = repository.submitAnswer(userId, sessionId, question, optionIndex)
            val isCorrect = optionIndex == question.correctOptionIndex
            _state.value = current.copy(
                selectedOption = optionIndex,
                isCorrect = isCorrect,
                correctSoFar = current.correctSoFar + if (isCorrect) 1 else 0,
                newBadges = result.newBadges
            )
        }
    }

    fun nextQuestion() {
        val current = _state.value
        val nextIndex = current.currentIndex + 1
        if (nextIndex >= current.questions.size) {
            viewModelScope.launch {
                val finishResult = repository.finishSession(userId, sessionId)
                _state.value = current.copy(
                    finished = true,
                    newBadges = current.newBadges + finishResult.newBadges
                )
            }
        } else {
            _state.value = current.copy(currentIndex = nextIndex, selectedOption = null, isCorrect = null)
        }
    }
}
