package pe.edu.ciberadventure.ui.screens.privacy

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.PrivacyScenario
import pe.edu.ciberadventure.data.repository.PrivacyRepository

data class PrivacyPlayUiState(
    val loading: Boolean = true,
    val scenario: PrivacyScenario? = null,
    val selectedOption: Int? = null,
    val isCorrect: Boolean? = null,
    val moduleFinished: Boolean = false,
    val newBadges: List<Badge> = emptyList(),
    val attempted: Int = 0,
    val correct: Int = 0
)

class PrivacyPlayViewModel(private val userId: Long, private val repository: PrivacyRepository) : ViewModel() {

    private val _state = MutableStateFlow(PrivacyPlayUiState())
    val state: StateFlow<PrivacyPlayUiState> = _state.asStateFlow()

    init { loadNext() }

    private fun loadNext() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, selectedOption = null, isCorrect = null, newBadges = emptyList())
            val next = repository.getNextScenario(userId)
            val (attempted, correct) = repository.stats(userId)
            _state.value = _state.value.copy(
                loading = false,
                scenario = next,
                moduleFinished = next == null,
                attempted = attempted,
                correct = correct
            )
        }
    }

    fun submitAnswer(optionIndex: Int) {
        val scenario = _state.value.scenario ?: return
        if (_state.value.selectedOption != null) return // evita doble toque rápido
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
