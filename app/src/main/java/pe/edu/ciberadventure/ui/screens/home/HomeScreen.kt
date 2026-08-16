package pe.edu.ciberadventure.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.data.repository.ModuleWithProgress
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.components.AppCard
import pe.edu.ciberadventure.ui.components.LoadingState
import pe.edu.ciberadventure.util.GenericViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userId: Long,
    container: AppContainer,
    onOpenModule: (String) -> Unit,
    onOpenStats: () -> Unit,
    onOpenBadges: () -> Unit
) {
    val viewModel: HomeViewModel = viewModel(
        factory = GenericViewModelFactory { HomeViewModel(userId, container.userRepository, container.academyRepository) }
    )
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hola, ${state.user?.avatarEmoji ?: ""} ${state.user?.alias ?: ""}") },
                actions = {
                    IconButton(onClick = onOpenStats) {
                        Icon(Icons.Filled.Insights, contentDescription = "Ver mis estadísticas")
                    }
                    IconButton(onClick = onOpenBadges) {
                        Icon(Icons.Filled.EmojiEvents, contentDescription = "Ver mis insignias")
                    }
                }
            )
        }
    ) { padding ->
        if (state.user == null) {
            LoadingState(modifier = Modifier.padding(padding))
            return@Scaffold
        }

        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            HeaderCard(state)
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.modules) { moduleWithProgress ->
                    ModuleGridCard(moduleWithProgress = moduleWithProgress, onClick = {
                        if (moduleWithProgress.isUnlocked) onOpenModule(moduleWithProgress.module.key)
                    })
                }
            }
        }
    }
}

@Composable
private fun HeaderCard(state: HomeUiState) {
    val user = state.user ?: return
    AppCard(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Column {
            Text("Nivel ${user.currentLevel}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(
                "${user.totalPoints} puntos totales · ${state.pointsToNextLevel} para el siguiente nivel",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun ModuleGridCard(moduleWithProgress: ModuleWithProgress, onClick: () -> Unit) {
    val module = moduleWithProgress.module
    val progress = moduleWithProgress.progress
    val icon = iconFor(module.key)
    val statusText = when {
        !moduleWithProgress.isUnlocked -> "🔒 Bloqueado · necesitas ${module.minPointsToUnlock} puntos"
        progress?.isCompleted == true -> "✅ Completado"
        progress != null -> "En progreso: ${progress.itemsAttempted}/${progress.totalItems.coerceAtLeast(1)}"
        else -> "Sin empezar"
    }

    AppCard(onClick = onClick, contentDescriptionLabel = "Módulo ${module.title}. $statusText") {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Text(icon, style = MaterialTheme.typography.headlineLarge)
            Column(modifier = Modifier.padding(start = 12.dp).weight(1f)) {
                Text(module.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(module.description, style = MaterialTheme.typography.bodyMedium)
                Text(statusText, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 4.dp))
            }
        }
    }
}

private fun iconFor(moduleKey: String): String = when (moduleKey) {
    ModuleKeys.PRIVACY -> "🛡️"
    ModuleKeys.PASSWORD -> "🔐"
    ModuleKeys.MESSAGES -> "💬"
    ModuleKeys.NEWS -> "📰"
    ModuleKeys.PERMISSIONS -> "🔓"
    ModuleKeys.CYBER -> "🤝"
    ModuleKeys.MISSION -> "🚀"
    else -> "⭐"
}
