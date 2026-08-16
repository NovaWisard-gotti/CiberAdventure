package pe.edu.ciberadventure.ui.screens.certificate

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.components.EmptyState
import pe.edu.ciberadventure.ui.components.LoadingState
import pe.edu.ciberadventure.ui.theme.PurpleMission
import pe.edu.ciberadventure.util.GenericViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CertificateScreen(userId: Long, container: AppContainer, onBack: () -> Unit) {
    val viewModel: CertificateViewModel = viewModel(
        factory = GenericViewModelFactory { CertificateViewModel(userId, container) }
    )
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi certificado") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Volver") } }
            )
        }
    ) { padding ->
        when {
            state.loading -> LoadingState(modifier = Modifier.padding(padding))
            !state.eligible -> EmptyState(
                emoji = "🎓",
                title = "Todavía no está listo",
                description = "Completa los 6 módulos de la Academia para desbloquear tu certificado.",
                modifier = Modifier.padding(padding)
            )
            else -> CertificateCard(alias = state.user?.alias ?: "Explorador", modifier = Modifier.padding(padding))
        }
    }
}

@Composable
private fun CertificateCard(alias: String, modifier: Modifier = Modifier) {
    val dateText = remember(alias) {
        SimpleDateFormat("d 'de' MMMM 'de' yyyy", Locale("es", "ES")).format(Date())
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(3.dp, PurpleMission),
            colors = CardDefaults.cardColors(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("🎓", fontSize = 56.sp)
                Text(
                    "Certificado CiberAdventure",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )
                Text(
                    "Este certificado reconoce a",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(top = 20.dp)
                )
                Text(
                    alias,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = PurpleMission,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    "por completar los 6 módulos de la Academia CiberAdventure\n" +
                        "sobre privacidad, contraseñas seguras, mensajes sospechosos,\n" +
                        "noticias falsas, permisos de apps y convivencia digital.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 16.dp)
                )
                Text(dateText, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 20.dp))
                Text(
                    "Este es un certificado local del juego, no un título oficial.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }
    }
}
