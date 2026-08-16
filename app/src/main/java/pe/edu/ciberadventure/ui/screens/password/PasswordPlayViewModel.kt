package pe.edu.ciberadventure.ui.screens.password

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.PasswordChallenge
import pe.edu.ciberadventure.data.repository.PasswordRepository
import pe.edu.ciberadventure.domain.logic.PasswordStrengthResult

data class PasswordPlayUiState(
    val loading: Boolean = true,
    val challenge: PasswordChallenge? = null,
    val passwordInput: String = "",
    val liveResult: PasswordStrengthResult? = null,
    val submitted: Boolean = false,
    val moduleFinished: Boolean = false,
    val newBadges: List<Badge> = emptyList(),
    val attempted: Int = 0,
    val passedCount: Int = 0
)

class PasswordPlayViewModel(private val userId: Long, private val repository: PasswordRepository) : ViewModel() {

    private val _state = MutableStateFlow(PasswordPlayUiState())
    val state: StateFlow<PasswordPlayUiState> = _state.asStateFlow()

    init { loadNext() }

    private fun loadNext() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, passwordInput = "", liveResult = null, submitted = false, newBadges = emptyList())
            val next = repository.getNextChallenge(userId)
            val (attempted, passedCount) = repository.stats(userId)
            _state.value = _state.value.copy(loading = false, challenge = next, moduleFinished = next == null, attempted = attempted, passedCount = passedCount)
        }
    }

    fun onPasswordChanged(newValue: String) {
        val challenge = _state.value.challenge ?: return
        if (_state.value.submitted) return
        val trimmed = newValue.take(40)
        val result = repository.evaluateLive(trimmed, challenge)
        _state.value = _state.value.copy(passwordInput = trimmed, liveResult = result)
    }

    fun submit() {
        val challenge = _state.value.challenge ?: return
        if (_state.value.submitted) return
        viewModelScope.launch {
            val result = repository.submitAttempt(userId, challenge.challengeId, _state.value.passwordInput)
            _state.value = _state.value.copy(submitted = true, newBadges = result.newBadges)
        }
    }

    fun continueNext() = loadNext()
}
