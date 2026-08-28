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
    /** Orden de presentación de scenario.options (índices originales), para no repetir siempre el mismo patrón. */
    val displayOrder: List<Int> = emptyList(),
    val selectedOption: Int? = null,
    val isCorrect: Boolean? = null,
    val moduleFinished: Boolean = false,
    val newBadges: List<Badge> = emptyList(),
    val attempted: Int = 0,
    val correct: Int = 0
) {
    val displayOptions: List<String> get() = displayOrder.map { scenario?.options?.get(it).orEmpty() }
}

class CyberPlayViewModel(private val userId: Long, private val repository: CyberRepository) : ViewModel() {

    private val _state = MutableStateFlow(CyberPlayUiState())
    val state: StateFlow<CyberPlayUiState> = _state.asStateFlow()

    init { loadNext() }

    private fun loadNext() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, selectedOption = null, isCorrect = null, newBadges = emptyList())
            val next = repository.getNextScenario(userId)
            val (attempted, correct) = repository.stats(userId)
            _state.value = _state.value.copy(
                loading = false,
                scenario = next,
                displayOrder = next?.options?.indices?.toList()?.shuffled() ?: emptyList(),
                moduleFinished = next == null,
                attempted = attempted,
                correct = correct
            )
        }
    }

    fun submitAnswer(displayIndex: Int) {
        val current = _state.value
        val scenario = current.scenario ?: return
        if (current.selectedOption != null) return
        val originalIndex = current.displayOrder.getOrNull(displayIndex) ?: return
        viewModelScope.launch {
            val result = repository.submitAttempt(userId, scenario.scenarioId, originalIndex)
            _state.value = _state.value.copy(
                selectedOption = displayIndex,
                isCorrect = originalIndex == scenario.correctOptionIndex,
                newBadges = result.newBadges
            )
        }
    }

    fun continueNext() = loadNext()
}
