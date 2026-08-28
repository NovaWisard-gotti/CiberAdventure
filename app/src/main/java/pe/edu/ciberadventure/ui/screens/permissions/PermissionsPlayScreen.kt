package pe.edu.ciberadventure.ui.screens.permissions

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
import pe.edu.ciberadventure.data.local.entity.SimulatedPermissionType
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
fun PermissionsPlayScreen(userId: Long, container: AppContainer, onBack: () -> Unit) {
    val viewModel: PermissionsPlayViewModel = viewModel(
        factory = GenericViewModelFactory { PermissionsPlayViewModel(userId, container.permissionRepository) }
    )
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Permisos de apps") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Volver") } }
            )
        }
    ) { padding ->
        ModuleBackdrop(moduleKey = ModuleKeys.PERMISSIONS, modifier = Modifier.padding(padding)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
        ) {
            when {
                state.loading -> LoadingState()
                state.moduleFinished -> EmptyState(
                    emoji = "🔓",
                    title = "¡Revisaste todas las apps!",
                    description = "Acertaste ${state.correct} de ${state.attempted}."
                )
                else -> {
                    val scenario = state.scenario!!
                    Text("App ${state.attempted + 1}: ¿el permiso tiene sentido?", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(8.dp))

                    // Diálogo simulado de permiso: NO usa APIs reales de Android.
                    AppCard {
                        Column {
                            Text("📱 ${scenario.fakeAppName}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(
                                "Esta app dice ser: ${scenario.fakeAppDescription}.",
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            AppCard {
                                Text(
                                    "🔔 \"${scenario.fakeAppName}\" quiere acceder a: ${permissionLabel(scenario.permissionRequested)}",
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))

                    if (state.userJudgment == null) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Button(
                                onClick = { viewModel.submitJudgment(false) },
                                colors = ButtonDefaults.buttonColors(containerColor = RedAlert),
                                modifier = Modifier.weight(1f).padding(end = 8.dp)
                            ) { Text("🚫 No tiene sentido") }
                            Button(
                                onClick = { viewModel.submitJudgment(true) },
                                colors = ButtonDefaults.buttonColors(containerColor = GreenSuccess),
                                modifier = Modifier.weight(1f).padding(start = 8.dp)
                            ) { Text("✅ Sí tiene sentido") }
                        }
                    } else {
                        FeedbackBanner(isCorrect = state.isCorrect!!, explanation = scenario.explanation)
                        Spacer(modifier = Modifier.height(16.dp))
                        PrimaryButton(text = "Siguiente app ➡️") { viewModel.continueNext() }
                    }
                }
            }
        }
        }
    }
}

private fun permissionLabel(type: SimulatedPermissionType): String = when (type) {
    SimulatedPermissionType.CAMARA -> "📷 la Cámara"
    SimulatedPermissionType.MICROFONO -> "🎤 el Micrófono"
    SimulatedPermissionType.UBICACION -> "📍 tu Ubicación"
    SimulatedPermissionType.CONTACTOS -> "👥 tus Contactos"
}
