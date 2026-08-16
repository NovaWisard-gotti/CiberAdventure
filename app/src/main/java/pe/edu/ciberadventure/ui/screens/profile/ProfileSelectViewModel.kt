package pe.edu.ciberadventure.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.UserProfile
import pe.edu.ciberadventure.data.repository.UserRepository
import pe.edu.ciberadventure.util.PreferencesManager

val AVAILABLE_AVATARS = listOf("🦊", "🐼", "🐯", "🦁", "🐧", "🐢", "🦉", "🐳", "🐸", "🦄")

class ProfileSelectViewModel(
    private val userRepository: UserRepository,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    val profiles: StateFlow<List<UserProfile>> = userRepository.observeAllUsers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _creating = MutableStateFlow(false)
    val creating: StateFlow<Boolean> = _creating

    fun createProfile(alias: String, avatar: String, onCreated: (Long) -> Unit) {
        viewModelScope.launch {
            _creating.value = true
            val id = userRepository.createProfile(alias, avatar)
            preferencesManager.setActiveUserId(id)
            _creating.value = false
            onCreated(id)
        }
    }

    fun selectProfile(userId: Long, onSelected: (Long) -> Unit) {
        viewModelScope.launch {
            preferencesManager.setActiveUserId(userId)
            onSelected(userId)
        }
    }
}
