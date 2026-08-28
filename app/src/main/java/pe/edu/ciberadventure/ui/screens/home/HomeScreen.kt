package pe.edu.ciberadventure.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.SwitchAccount
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.data.repository.ModuleWithProgress
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.components.AppCard
import pe.edu.ciberadventure.ui.components.LoadingState
import pe.edu.ciberadventure.ui.theme.ModuleVisuals
import pe.edu.ciberadventure.util.GenericViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userId: Long,
    container: AppContainer,
    onOpenModule: (String) -> Unit,
    onOpenStats: () -> Unit,
    onOpenBadges: () -> Unit,
    onSwitchProfile: () -> Unit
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
                    IconButton(onClick = onSwitchProfile) {
                        Icon(Icons.Filled.SwitchAccount, contentDescription = "Cambiar o crear perfil")
                    }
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
                    ModuleGridCard(
                        moduleWithProgress = moduleWithProgress,
                        userTotalPoints = state.user?.totalPoints ?: 0,
                        onClick = {
                            if (moduleWithProgress.isUnlocked) onOpenModule(moduleWithProgress.module.key)
                        }
                    )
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
private fun ModuleGridCard(moduleWithProgress: ModuleWithProgress, userTotalPoints: Int, onClick: () -> Unit) {
    val module = moduleWithProgress.module
    val progress = moduleWithProgress.progress
    val moduleColor = ModuleVisuals.colorFor(module.key)
    val icon = ModuleVisuals.iconFor(module.key)
    val hasEnoughPoints = userTotalPoints >= module.minPointsToUnlock
    val statusText = when {
        !moduleWithProgress.isUnlocked && module.key == ModuleKeys.MISSION && hasEnoughPoints ->
            "🔒 Bloqueado · completa los 6 módulos de la Academia"
        !moduleWithProgress.isUnlocked -> "🔒 Bloqueado · necesitas ${module.minPointsToUnlock} puntos"
        progress?.isCompleted == true -> "✅ Completado"
        progress != null -> "En progreso: ${progress.itemsAttempted}/${progress.totalItems.coerceAtLeast(1)}"
        else -> "Sin empezar"
    }
    val progressFraction = if (progress != null && progress.totalItems > 0) {
        (progress.itemsAttempted.toFloat() / progress.totalItems.toFloat()).coerceIn(0f, 1f)
    } else 0f

    AppCard(
        onClick = onClick,
        contentDescriptionLabel = "Módulo ${module.title}. $statusText",
        borderColor = if (moduleWithProgress.isUnlocked) moduleColor.copy(alpha = 0.35f) else null
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(moduleColor.copy(alpha = if (moduleWithProgress.isUnlocked) 0.16f else 0.06f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(icon, style = MaterialTheme.typography.headlineMedium)
                }
                Column(modifier = Modifier.padding(start = 12.dp).weight(1f)) {
                    Text(module.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(module.description, style = MaterialTheme.typography.bodyMedium)
                    Text(
                        statusText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (progress?.isCompleted == true) moduleColor else MaterialTheme.colorScheme.onSurface,
                        fontWeight = if (progress?.isCompleted == true) FontWeight.Bold else FontWeight.Normal,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
            if (moduleWithProgress.isUnlocked && progress != null && progress.totalItems > 0) {
                LinearProgressIndicator(
                    progress = { progressFraction },
                    color = moduleColor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                )
            }
        }
    }
}
