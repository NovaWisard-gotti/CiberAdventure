package pe.edu.ciberadventure.ui.screens.profile

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.components.AppCard
import pe.edu.ciberadventure.ui.components.LoadingState
import pe.edu.ciberadventure.ui.theme.BluePrimary
import pe.edu.ciberadventure.ui.theme.GreenSuccess
import pe.edu.ciberadventure.util.GenericViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileStatsScreen(userId: Long, container: AppContainer, onBack: () -> Unit) {
    val viewModel: ProfileStatsViewModel = viewModel(
        factory = GenericViewModelFactory { ProfileStatsViewModel(userId, container) }
    )
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis estadísticas") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Volver") } }
            )
        }
    ) { padding ->
        if (state.loading) {
            LoadingState(modifier = Modifier.padding(padding))
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                AppCard {
                    Column {
                        Text("Nivel ${state.user?.currentLevel ?: 1}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("${state.user?.totalPoints ?: 0} puntos totales", style = MaterialTheme.typography.bodyMedium)
                        Text(
                            "${state.totalCorrect} aciertos de ${state.totalAttempted} retos respondidos",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text("${state.badgeCount}/${state.totalBadges} insignias obtenidas", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            item {
                AppCard {
                    Column {
                        Text("Precisión por módulo", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        AccuracyBarChart(data = state.perModule, modifier = Modifier.fillMaxWidth().height(180.dp).padding(top = 12.dp))
                    }
                }
            }
            items(state.perModule) { module ->
                AppCard {
                    Column {
                        Text(module.label, style = MaterialTheme.typography.titleMedium)
                        Text(
                            "${module.correct} aciertos de ${module.attempted} intentos (${module.percent}%)",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

/**
 * Gráfico de barras simple dibujado con Compose Canvas (sin dependencias
 * externas de gráficos), como pide la especificación para estadísticas
 * sencillas.
 */
@Composable
private fun AccuracyBarChart(data: List<ModuleAccuracy>, modifier: Modifier = Modifier) {
    val barColor = BluePrimary
    val goodColor = GreenSuccess
    Canvas(modifier = modifier) {
        if (data.isEmpty()) return@Canvas
        val barSpacing = size.width / data.size
        val barWidth = barSpacing * 0.5f
        val maxHeight = size.height - 24f

        data.forEachIndexed { index, module ->
            val heightRatio = (module.percent / 100f).coerceIn(0f, 1f)
            val barHeight = maxHeight * heightRatio
            val left = index * barSpacing + (barSpacing - barWidth) / 2f
            val top = maxHeight - barHeight
            val color = if (module.percent >= 70) goodColor else barColor

            drawRect(
                color = color,
                topLeft = Offset(left, top),
                size = androidx.compose.ui.geometry.Size(barWidth, barHeight)
            )
        }
        // Línea base
        drawLine(
            color = Color.Gray,
            start = Offset(0f, maxHeight),
            end = Offset(size.width, maxHeight),
            strokeWidth = 2f
        )
    }
}
