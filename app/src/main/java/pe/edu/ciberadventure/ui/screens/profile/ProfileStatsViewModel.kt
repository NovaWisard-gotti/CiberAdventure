package pe.edu.ciberadventure.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.UserProfile
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.domain.logic.ScoringEngine

data class ModuleAccuracy(val label: String, val attempted: Int, val correct: Int) {
    val percent: Int get() = ScoringEngine.accuracyPercent(correct, attempted)
}

data class ProfileStatsUiState(
    val loading: Boolean = true,
    val user: UserProfile? = null,
    val perModule: List<ModuleAccuracy> = emptyList(),
    val totalAttempted: Int = 0,
    val totalCorrect: Int = 0,
    val badgeCount: Int = 0,
    val totalBadges: Int = 0
)

class ProfileStatsViewModel(private val userId: Long, private val container: AppContainer) : ViewModel() {

    private val _state = MutableStateFlow(ProfileStatsUiState())
    val state: StateFlow<ProfileStatsUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val user = container.userRepository.getUser(userId)
            val privacy = container.privacyRepository.stats(userId)
            val password = container.passwordRepository.stats(userId)
            val messages = container.messageRepository.stats(userId)
            val news = container.newsRepository.stats(userId)
            val permissions = container.permissionRepository.stats(userId)
            val cyber = container.cyberRepository.stats(userId)

            val perModule = listOf(
                ModuleAccuracy("Privacidad", privacy.first, privacy.second),
                ModuleAccuracy("Contraseñas", password.first, password.second),
                ModuleAccuracy("Mensajes", messages.first, messages.second),
                ModuleAccuracy("Noticias", news.first, news.second),
                ModuleAccuracy("Permisos", permissions.first, permissions.second),
                ModuleAccuracy("Convivencia", cyber.first, cyber.second)
            )

            val allBadges = container.database.badgeDao().getAllBadges()
            val earnedBadges = container.database.badgeDao().getEarnedBadgeIds(userId)

            _state.value = ProfileStatsUiState(
                loading = false,
                user = user,
                perModule = perModule,
                totalAttempted = perModule.sumOf { it.attempted },
                totalCorrect = perModule.sumOf { it.correct },
                badgeCount = earnedBadges.size,
                totalBadges = allBadges.size
            )
        }
    }
}
