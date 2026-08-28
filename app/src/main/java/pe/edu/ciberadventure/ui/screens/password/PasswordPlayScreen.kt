package pe.edu.ciberadventure.ui.screens.password

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.domain.logic.PasswordStrengthEvaluator
import pe.edu.ciberadventure.ui.components.AppCard
import pe.edu.ciberadventure.ui.components.EmptyState
import pe.edu.ciberadventure.ui.components.FeedbackBanner
import pe.edu.ciberadventure.ui.components.LoadingState
import pe.edu.ciberadventure.ui.components.ModuleBackdrop
import pe.edu.ciberadventure.ui.components.PrimaryButton
import pe.edu.ciberadventure.ui.theme.GreenSuccess
import pe.edu.ciberadventure.ui.theme.OrangeAccent
import pe.edu.ciberadventure.ui.theme.RedAlert
import pe.edu.ciberadventure.util.GenericViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasswordPlayScreen(userId: Long, container: AppContainer, onBack: () -> Unit) {
    val viewModel: PasswordPlayViewModel = viewModel(
        factory = GenericViewModelFactory { PasswordPlayViewModel(userId, container.passwordRepository) }
    )
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Constructor de contraseñas") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Volver") } }
            )
        }
    ) { padding ->
        ModuleBackdrop(moduleKey = ModuleKeys.PASSWORD, modifier = Modifier.padding(padding)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
        ) {
            when {
                state.loading -> LoadingState()
                state.moduleFinished -> EmptyState(
                    emoji = "🔐",
                    title = "¡Completaste todos los retos de contraseñas!",
                    description = "Lograste ${state.passedCount} de ${state.attempted} contraseñas seguras."
                )
                else -> {
                    val challenge = state.challenge!!
                    Text("Reto ${state.attempted + 1}", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    AppCard {
                        Column {
                            Text(challenge.promptText, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
                            Text(challenge.characterContext, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = state.passwordInput,
                        onValueChange = viewModel::onPasswordChanged,
                        label = { Text("Escribe la contraseña") },
                        enabled = !state.submitted,
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    val result = state.liveResult
                    if (result != null) {
                        Spacer(modifier = Modifier.height(12.dp))
                        val barColor = when {
                            result.score >= 80 -> GreenSuccess
                            result.score >= 40 -> OrangeAccent
                            else -> RedAlert
                        }
                        Text(
                            "Fortaleza: ${PasswordStrengthEvaluator.label(result.score)} (${result.score}/100)",
                            style = MaterialTheme.typography.titleMedium
                        )
                        LinearProgressIndicator(
                            progress = { (result.score / 100f).coerceIn(0f, 1f) },
                            color = barColor,
                            modifier = Modifier.fillMaxWidth().padding(top = 6.dp).height(10.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        CriteriaRow("Al menos ${challenge.minLength} caracteres", result.meetsMinLength)
                        CriteriaRow("Tiene mayúsculas", result.hasUpper)
                        CriteriaRow("Tiene minúsculas", result.hasLower)
                        CriteriaRow("Tiene números", result.hasDigit)
                        CriteriaRow("Tiene símbolos", result.hasSymbol)
                        CriteriaRow("No usa tus datos personales", !result.containsForbiddenData)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (!state.submitted) {
                        PrimaryButton(text = "Confirmar contraseña", enabled = state.passwordInput.isNotBlank()) {
                            viewModel.submit()
                        }
                    } else {
                        FeedbackBanner(
                            isCorrect = result?.passed == true,
                            explanation = if (result?.passed == true) {
                                "¡Excelente! Esa contraseña es fuerte y no usa datos personales."
                            } else {
                                "Todavía se puede mejorar: combina mayúsculas, minúsculas, números y símbolos, y evita datos personales."
                            }
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        PrimaryButton(text = "Siguiente reto ➡️") { viewModel.continueNext() }
                    }
                }
            }
        }
        }
    }
}

@Composable
private fun CriteriaRow(label: String, met: Boolean) {
    Text(
        (if (met) "✅ " else "⬜ ") + label,
        style = MaterialTheme.typography.bodyMedium,
        color = if (met) GreenSuccess else Color.Unspecified,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}
