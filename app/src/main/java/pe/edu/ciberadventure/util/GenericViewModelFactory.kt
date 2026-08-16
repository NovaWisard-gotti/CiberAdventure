package pe.edu.ciberadventure.util

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

/**
 * Factory genérica para crear ViewModels con constructor manual (sin Hilt).
 * Se usa así: `viewModel(factory = GenericViewModelFactory { MiViewModel(container) })`.
 */
class GenericViewModelFactory<T : ViewModel>(private val creator: () -> T) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <U : ViewModel> create(modelClass: Class<U>): U = creator() as U
}
