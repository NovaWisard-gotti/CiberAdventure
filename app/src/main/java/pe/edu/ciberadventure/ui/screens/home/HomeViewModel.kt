package pe.edu.ciberadventure.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import pe.edu.ciberadventure.data.local.entity.UserProfile
import pe.edu.ciberadventure.data.repository.AcademyRepository
import pe.edu.ciberadventure.data.repository.ModuleWithProgress
import pe.edu.ciberadventure.data.repository.UserRepository
import pe.edu.ciberadventure.domain.logic.ScoringEngine

data class HomeUiState(
    val user: UserProfile? = null,
    val modules: List<ModuleWithProgress> = emptyList(),
    val pointsToNextLevel: Int = 0
)

class HomeViewModel(
    userId: Long,
    userRepository: UserRepository,
    academyRepository: AcademyRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        userRepository.observeUser(userId),
        academyRepository.observeModulesWithProgress(userId)
    ) { user, modules ->
        HomeUiState(
            user = user,
            modules = modules,
            pointsToNextLevel = ScoringEngine.pointsToNextLevel(user?.totalPoints ?: 0)
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeUiState())
}
