package pe.edu.ciberadventure.ui.screens.academy

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.data.local.entity.AcademyModule
import pe.edu.ciberadventure.data.local.entity.Lesson
import pe.edu.ciberadventure.data.local.entity.ModuleProgress
import pe.edu.ciberadventure.data.repository.AcademyRepository

data class ModuleHomeUiState(
    val module: AcademyModule? = null,
    val lessons: List<Lesson> = emptyList(),
    val progress: ModuleProgress? = null,
    val loading: Boolean = true
)

class ModuleHomeViewModel(
    private val userId: Long,
    private val moduleKey: String,
    private val academyRepository: AcademyRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ModuleHomeUiState())
    val state: StateFlow<ModuleHomeUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val module = academyRepository.getModuleByKey(moduleKey)
            if (module == null) {
                _state.value = _state.value.copy(loading = false)
                return@launch
            }
            combine(
                academyRepository.observeLessons(module.moduleId),
                academyRepository.observeModulesWithProgress(userId)
            ) { lessons, modulesWithProgress ->
                val progress = modulesWithProgress.firstOrNull { it.module.moduleId == module.moduleId }?.progress
                ModuleHomeUiState(module = module, lessons = lessons, progress = progress, loading = false)
            }.collect { newState ->
                _state.value = newState
            }
        }
    }

    fun markLessonRead() {
        viewModelScope.launch {
            academyRepository.markLessonCompleted(userId, moduleKey)
        }
    }
}
