package pe.edu.ciberadventure.ui.screens.mission

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.components.AppCard
import pe.edu.ciberadventure.ui.components.PrimaryButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MissionIntroScreen(
    userId: Long,
    container: AppContainer,
    onBack: () -> Unit,
    onStart: (Long) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Misión Digital") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Volver") } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("🚀", fontSize = 64.sp)
            Text(
                "¡Llegaste al desafío final!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 12.dp)
            )
            AppCard(modifier = Modifier.padding(top = 20.dp)) {
                Text(
                    "La Misión Digital combina 10 decisiones que juntan todo lo que aprendiste en " +
                        "Privacidad, Contraseñas, Mensajes, Noticias, Permisos y Convivencia digital. " +
                        "Al terminar, si completaste toda la Academia, podrás generar tu certificado.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            PrimaryButton(text = "Comenzar la misión", modifier = Modifier.padding(top = 24.dp)) {
                onStart(container.missionRepository.newSessionId())
            }
        }
    }
}
