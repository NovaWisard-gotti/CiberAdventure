package pe.edu.ciberadventure.ui.screens.mission

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.components.AppCard
import pe.edu.ciberadventure.ui.components.FeedbackBanner
import pe.edu.ciberadventure.ui.components.LoadingState
import pe.edu.ciberadventure.ui.components.ModuleBackdrop
import pe.edu.ciberadventure.ui.components.PrimaryButton
import pe.edu.ciberadventure.util.GenericViewModelFactory

@Composable
fun MissionPlayScreen(
    userId: Long,
    sessionId: Long,
    container: AppContainer,
    onFinished: (correct: Int, total: Int) -> Unit
) {
    val viewModel: MissionPlayViewModel = viewModel(
        factory = GenericViewModelFactory { MissionPlayViewModel(userId, sessionId, container.missionRepository) }
    )
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state.finished) {
        if (state.finished) {
            onFinished(state.correctSoFar, state.questions.size)
        }
    }

    Scaffold { padding ->
        ModuleBackdrop(moduleKey = ModuleKeys.MISSION, modifier = Modifier.padding(padding)) {
            if (state.loading || state.questions.isEmpty() || state.finished) {
                LoadingState()
            } else {
                val question = state.questions[state.currentIndex]
                val displayOrder = state.displayOrders.getOrNull(state.currentIndex).orEmpty()

                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
                ) {
                    Text(
                        "Pregunta ${state.currentIndex + 1} de ${state.questions.size}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    LinearProgressIndicator(
                        progress = { (state.currentIndex).toFloat() / state.questions.size.toFloat() },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    AppCard {
                        Text(question.situationText, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    state.displayOptions.forEachIndexed { index, optionText ->
                        val selected = state.selectedOption
                        val originalIndex = displayOrder.getOrNull(index)
                        val isThisCorrect = originalIndex == question.correctOptionIndex
                        if (selected == null) {
                            OutlinedButton(
                                onClick = { viewModel.submitAnswer(index) },
                                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                            ) { Text(optionText) }
                        } else {
                            val colors = when {
                                index == selected && isThisCorrect -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                index == selected && !isThisCorrect -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                                isThisCorrect -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                else -> ButtonDefaults.outlinedButtonColors()
                            }
                            Button(
                                onClick = {}, enabled = false, colors = colors,
                                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                            ) { Text(optionText) }
                        }
                    }

                    if (state.selectedOption != null && state.isCorrect != null) {
                        Spacer(modifier = Modifier.height(16.dp))
                        FeedbackBanner(isCorrect = state.isCorrect!!, explanation = question.explanation)
                        Spacer(modifier = Modifier.height(16.dp))
                        val isLast = state.currentIndex == state.questions.size - 1
                        PrimaryButton(text = if (isLast) "Ver resultado 🏁" else "Siguiente pregunta ➡️") {
                            viewModel.nextQuestion()
                        }
                    }
                }
            }
        }
    }
}
