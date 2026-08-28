package pe.edu.ciberadventure.ui.screens.privacy

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.components.AppCard
import pe.edu.ciberadventure.ui.components.EmptyState
import pe.edu.ciberadventure.ui.components.FeedbackBanner
import pe.edu.ciberadventure.ui.components.LoadingState
import pe.edu.ciberadventure.ui.components.ModuleBackdrop
import pe.edu.ciberadventure.ui.components.PrimaryButton
import pe.edu.ciberadventure.util.GenericViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPlayScreen(userId: Long, container: AppContainer, onBack: () -> Unit) {
    val viewModel: PrivacyPlayViewModel = viewModel(
        factory = GenericViewModelFactory { PrivacyPlayViewModel(userId, container.privacyRepository) }
    )
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Privacidad") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Volver") } }
            )
        }
    ) { padding ->
        ModuleBackdrop(moduleKey = ModuleKeys.PRIVACY, modifier = Modifier.padding(padding)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            when {
                state.loading -> LoadingState()
                state.moduleFinished -> EmptyState(
                    emoji = "🎉",
                    title = "¡Completaste todos los retos de Privacidad!",
                    description = "Acertaste ${state.correct} de ${state.attempted} retos. Puedes repasar las lecciones cuando quieras."
                )
                else -> {
                    val scenario = state.scenario!!
                    Text("Reto ${state.attempted + 1}", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    AppCard {
                        Text(scenario.situationText, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    state.displayOptions.forEachIndexed { index, optionText ->
                        val selected = state.selectedOption
                        val originalIndex = state.displayOrder.getOrNull(index)
                        val isThisCorrect = originalIndex == scenario.correctOptionIndex
                        val colors = when {
                            selected == null -> ButtonDefaults.outlinedButtonColors()
                            index == selected && isThisCorrect -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                            index == selected && !isThisCorrect -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                            isThisCorrect -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                            else -> ButtonDefaults.outlinedButtonColors()
                        }
                        if (selected == null) {
                            OutlinedButton(
                                onClick = { viewModel.submitAnswer(index) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) { Text(optionText) }
                        } else {
                            Button(
                                onClick = {},
                                enabled = false,
                                colors = colors,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) { Text(optionText) }
                        }
                    }

                    if (state.selectedOption != null && state.isCorrect != null) {
                        Spacer(modifier = Modifier.height(16.dp))
                        FeedbackBanner(isCorrect = state.isCorrect!!, explanation = scenario.explanation)
                        Spacer(modifier = Modifier.height(16.dp))
                        PrimaryButton(text = "Siguiente reto ➡️") { viewModel.continueNext() }
                    }
                }
            }
        }
        }
    }
}
