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
    /** Orden de presentación de las opciones de cada pregunta (uno por pregunta), para no repetir siempre el mismo patrón. */
    val displayOrders: List<List<Int>> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOption: Int? = null,
    val isCorrect: Boolean? = null,
    val correctSoFar: Int = 0,
    val finished: Boolean = false,
    val newBadges: List<Badge> = emptyList()
) {
    private val currentQuestion: FinalMission? get() = questions.getOrNull(currentIndex)
    private val currentDisplayOrder: List<Int> get() = displayOrders.getOrNull(currentIndex) ?: emptyList()
    val displayOptions: List<String> get() = currentDisplayOrder.map { currentQuestion?.options?.get(it).orEmpty() }
}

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
            _state.value = _state.value.copy(
                loading = false,
                questions = questions,
                displayOrders = questions.map { it.options.indices.toList().shuffled() }
            )
        }
    }

    fun submitAnswer(displayIndex: Int) {
        val current = _state.value
        if (current.selectedOption != null) return
        val question = current.questions.getOrNull(current.currentIndex) ?: return
        val originalIndex = current.displayOrders.getOrNull(current.currentIndex)?.getOrNull(displayIndex) ?: return
        viewModelScope.launch {
            val result = repository.submitAnswer(userId, sessionId, question, originalIndex)
            val isCorrect = originalIndex == question.correctOptionIndex
            _state.value = current.copy(
                selectedOption = displayIndex,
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
