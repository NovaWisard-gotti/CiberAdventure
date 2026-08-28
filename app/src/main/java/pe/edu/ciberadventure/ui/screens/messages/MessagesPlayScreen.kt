package pe.edu.ciberadventure.ui.screens.messages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import pe.edu.ciberadventure.ui.theme.GreenSuccess
import pe.edu.ciberadventure.ui.theme.RedAlert
import pe.edu.ciberadventure.util.GenericViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessagesPlayScreen(userId: Long, container: AppContainer, onBack: () -> Unit) {
    val viewModel: MessagesPlayViewModel = viewModel(
        factory = GenericViewModelFactory { MessagesPlayViewModel(userId, container.messageRepository) }
    )
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mensajes sospechosos") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Volver") } }
            )
        }
    ) { padding ->
        ModuleBackdrop(moduleKey = ModuleKeys.MESSAGES, modifier = Modifier.padding(padding)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
        ) {
            when {
                state.loading -> LoadingState()
                state.moduleFinished -> EmptyState(
                    emoji = "💬",
                    title = "¡Revisaste todos los mensajes!",
                    description = "Identificaste correctamente ${state.correct} de ${state.attempted}."
                )
                else -> {
                    val message = state.message!!
                    Text("Mensaje ${state.attempted + 1}: ¿es seguro o sospechoso?", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    AppCard {
                        Column {
                            Text(message.senderName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(message.messageText, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(top = 6.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))

                    if (state.userJudgment == null) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Button(
                                onClick = { viewModel.submitJudgment(true) },
                                colors = ButtonDefaults.buttonColors(containerColor = RedAlert),
                                modifier = Modifier.weight(1f).padding(end = 8.dp)
                            ) { Text("⚠️ Sospechoso") }
                            Button(
                                onClick = { viewModel.submitJudgment(false) },
                                colors = ButtonDefaults.buttonColors(containerColor = GreenSuccess),
                                modifier = Modifier.weight(1f).padding(start = 8.dp)
                            ) { Text("✅ Seguro") }
                        }
                    } else {
                        FeedbackBanner(
                            isCorrect = state.isCorrect!!,
                            explanation = if (message.isRisky) {
                                "Señales de riesgo: " + message.redFlags.joinToString(", ")
                            } else {
                                "Es un mensaje seguro: " + message.redFlags.joinToString(", ")
                            }
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        PrimaryButton(text = "Siguiente mensaje ➡️") { viewModel.continueNext() }
                    }
                }
            }
        }
        }
    }
}
