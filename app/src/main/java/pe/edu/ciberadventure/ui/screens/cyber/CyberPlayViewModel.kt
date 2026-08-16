package pe.edu.ciberadventure.ui.screens.cyber

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.CyberScenario
import pe.edu.ciberadventure.data.repository.CyberRepository

data class CyberPlayUiState(
    val loading: Boolean = true,
    val scenario: CyberScenario? = null,
    val selectedOption: Int? = null,
    val isCorrect: Boolean? = null,
    val moduleFinished: Boolean = false,
    val newBadges: List<Badge> = emptyList(),
    val attempted: Int = 0,
    val correct: Int = 0
)

class CyberPlayViewModel(private val userId: Long, private val repository: CyberRepository) : ViewModel() {

    private val _state = MutableStateFlow(CyberPlayUiState())
    val state: StateFlow<CyberPlayUiState> = _state.asStateFlow()

    init { loadNext() }

    private fun loadNext() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, selectedOption = null, isCorrect = null, newBadges = emptyList())
            val next = repository.getNextScenario(userId)
            val (attempted, correct) = repository.stats(userId)
            _state.value = _state.value.copy(loading = false, scenario = next, moduleFinished = next == null, attempted = attempted, correct = correct)
        }
    }

    fun submitAnswer(optionIndex: Int) {
        val scenario = _state.value.scenario ?: return
        if (_state.value.selectedOption != null) return
        viewModelScope.launch {
            val result = repository.submitAttempt(userId, scenario.scenarioId, optionIndex)
            _state.value = _state.value.copy(
                selectedOption = optionIndex,
                isCorrect = optionIndex == scenario.correctOptionIndex,
                newBadges = result.newBadges
            )
        }
    }

    fun continueNext() = loadNext()
}
