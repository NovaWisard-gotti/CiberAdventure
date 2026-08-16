package pe.edu.ciberadventure.ui.screens.mission

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.components.AppCard
import pe.edu.ciberadventure.ui.components.LoadingState
import pe.edu.ciberadventure.ui.components.PrimaryButton

@Composable
fun MissionResultScreen(
    userId: Long,
    sessionId: Long,
    container: AppContainer,
    onGoHome: () -> Unit,
    onOpenCertificate: () -> Unit
) {
    var loading by remember { mutableStateOf(true) }
    var correct by remember { mutableStateOf(0) }
    var total by remember { mutableStateOf(0) }
    var canIssueCertificate by remember { mutableStateOf(false) }

    LaunchedEffect(userId, sessionId) {
        val summary = container.missionRepository.sessionSummary(userId, sessionId)
        correct = summary.first
        total = summary.second
        canIssueCertificate = container.academyRepository.completedModuleCount(userId) >= 6
        loading = false
    }

    if (loading) {
        Scaffold { padding -> LoadingState(modifier = Modifier.padding(padding)) }
        return
    }

    val safeTotal = if (total <= 0) 1 else total
    val percent = ((correct.toDouble() / safeTotal.toDouble()) * 100).toInt()

    Scaffold { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(if (percent >= 70) "🎉" else "💪", fontSize = 64.sp)
            Text(
                "¡Misión completada!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 12.dp)
            )
            AppCard(modifier = Modifier.padding(top = 20.dp)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Respondiste correctamente $correct de $total preguntas", style = MaterialTheme.typography.titleMedium)
                    Text("$percent% de acierto", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(top = 4.dp))
                }
            }

            if (canIssueCertificate) {
                PrimaryButton(text = "🎓 Ver mi certificado", modifier = Modifier.padding(top = 24.dp)) {
                    onOpenCertificate()
                }
            } else {
                Text(
                    "Completa los 6 módulos de la Academia para poder generar tu certificado.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 20.dp)
                )
            }
            PrimaryButton(text = "Volver al inicio", modifier = Modifier.padding(top = 12.dp)) {
                onGoHome()
            }
        }
    }
}
