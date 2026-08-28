package pe.edu.ciberadventure.ui.screens.news

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
fun NewsPlayScreen(userId: Long, container: AppContainer, onBack: () -> Unit) {
    val viewModel: NewsPlayViewModel = viewModel(
        factory = GenericViewModelFactory { NewsPlayViewModel(userId, container.newsRepository) }
    )
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Noticias falsas") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Volver") } }
            )
        }
    ) { padding ->
        ModuleBackdrop(moduleKey = ModuleKeys.NEWS, modifier = Modifier.padding(padding)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
        ) {
            when {
                state.loading -> LoadingState()
                state.moduleFinished -> EmptyState(
                    emoji = "📰",
                    title = "¡Revisaste todas las noticias!",
                    description = "Clasificaste correctamente ${state.correct} de ${state.attempted}."
                )
                else -> {
                    val news = state.news!!
                    Text("Titular ${state.attempted + 1}: ¿real o falsa?", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    AppCard {
                        Column {
                            Text(news.headline, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(news.bodyText, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))

                    if (state.userJudgment == null) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Button(
                                onClick = { viewModel.submitJudgment(true) },
                                colors = ButtonDefaults.buttonColors(containerColor = RedAlert),
                                modifier = Modifier.weight(1f).padding(end = 8.dp)
                            ) { Text("❌ Falsa") }
                            Button(
                                onClick = { viewModel.submitJudgment(false) },
                                colors = ButtonDefaults.buttonColors(containerColor = GreenSuccess),
                                modifier = Modifier.weight(1f).padding(start = 8.dp)
                            ) { Text("✅ Real") }
                        }
                    } else {
                        FeedbackBanner(
                            isCorrect = state.isCorrect!!,
                            explanation = news.redFlags.joinToString(", ")
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        PrimaryButton(text = "Siguiente titular ➡️") { viewModel.continueNext() }
                    }
                }
            }
        }
        }
    }
}
