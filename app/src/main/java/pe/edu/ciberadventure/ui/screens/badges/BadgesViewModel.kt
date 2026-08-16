package pe.edu.ciberadventure.ui.screens.badges

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import pe.edu.ciberadventure.data.repository.BadgeRepository
import pe.edu.ciberadventure.data.repository.BadgeWithStatus

class BadgesViewModel(userId: Long, repository: BadgeRepository) : ViewModel() {
    val badges: StateFlow<List<BadgeWithStatus>> = repository.observeBadgesWithStatus(userId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
