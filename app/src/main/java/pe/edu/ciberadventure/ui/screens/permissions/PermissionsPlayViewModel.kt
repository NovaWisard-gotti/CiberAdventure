package pe.edu.ciberadventure.ui.screens.permissions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.PermissionScenario
import pe.edu.ciberadventure.data.repository.PermissionRepository

data class PermissionsPlayUiState(
    val loading: Boolean = true,
    val scenario: PermissionScenario? = null,
    val userJudgment: Boolean? = null,
    val isCorrect: Boolean? = null,
    val moduleFinished: Boolean = false,
    val newBadges: List<Badge> = emptyList(),
    val attempted: Int = 0,
    val correct: Int = 0
)

class PermissionsPlayViewModel(private val userId: Long, private val repository: PermissionRepository) : ViewModel() {

    private val _state = MutableStateFlow(PermissionsPlayUiState())
    val state: StateFlow<PermissionsPlayUiState> = _state.asStateFlow()

    init { loadNext() }

    private fun loadNext() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, userJudgment = null, isCorrect = null, newBadges = emptyList())
            val next = repository.getNextScenario(userId)
            val (attempted, correct) = repository.stats(userId)
            _state.value = _state.value.copy(loading = false, scenario = next, moduleFinished = next == null, attempted = attempted, correct = correct)
        }
    }

    fun submitJudgment(judgedJustified: Boolean) {
        val scenario = _state.value.scenario ?: return
        if (_state.value.userJudgment != null) return
        viewModelScope.launch {
            val result = repository.submitAttempt(userId, scenario.scenarioId, judgedJustified)
            _state.value = _state.value.copy(
                userJudgment = judgedJustified,
                isCorrect = judgedJustified == scenario.isJustified,
                newBadges = result.newBadges
            )
        }
    }

    fun continueNext() = loadNext()
}
