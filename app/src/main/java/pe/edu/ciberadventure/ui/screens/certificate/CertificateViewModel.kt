package pe.edu.ciberadventure.ui.screens.certificate

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.UserProfile
import pe.edu.ciberadventure.di.AppContainer

data class CertificateUiState(
    val loading: Boolean = true,
    val user: UserProfile? = null,
    val eligible: Boolean = false
)

class CertificateViewModel(private val userId: Long, private val container: AppContainer) : ViewModel() {

    private val _state = MutableStateFlow(CertificateUiState())
    val state: StateFlow<CertificateUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val completedModules = container.academyRepository.completedModuleCount(userId)
            val eligible = completedModules >= 6
            if (eligible) {
                container.database.userDao().let { dao ->
                    val current = dao.getUser(userId)
                    if (current != null && !current.certificateIssued) {
                        dao.markCertificateIssued(userId, System.currentTimeMillis())
                    }
                }
            }
            val user = container.userRepository.getUser(userId)
            _state.value = CertificateUiState(loading = false, user = user, eligible = eligible)
        }
    }
}
