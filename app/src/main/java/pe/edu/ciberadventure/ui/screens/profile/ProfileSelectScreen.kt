package pe.edu.ciberadventure.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.edu.ciberadventure.data.local.entity.UserProfile
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.components.AppCard
import pe.edu.ciberadventure.ui.components.EmptyState
import pe.edu.ciberadventure.ui.components.PrimaryButton
import pe.edu.ciberadventure.ui.components.SectionHeader
import pe.edu.ciberadventure.util.GenericViewModelFactory

/**
 * Pantalla de selección/creación de perfil. No se pide nombre completo,
 * dirección ni ningún dato identificable: solo un alias libre y un avatar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSelectScreen(
    container: AppContainer,
    onProfileReady: (Long) -> Unit
) {
    val viewModel: ProfileSelectViewModel = viewModel(
        factory = GenericViewModelFactory { ProfileSelectViewModel(container.userRepository, container.preferencesManager) }
    )
    val profiles by viewModel.profiles.collectAsState()
    var showCreateSheet by remember { mutableStateOf(false) }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
        ) {
            SectionHeader(title = "CiberAdventure 🛡️", subtitle = "¿Quién va a explorar hoy?")

            if (profiles.isEmpty()) {
                Box(modifier = Modifier.weight(1f)) {
                    EmptyState(
                        emoji = "🚀",
                        title = "¡Empecemos la aventura!",
                        description = "Crea tu primer perfil para guardar tu progreso en este dispositivo."
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(profiles) { profile ->
                        ProfileRow(profile = profile, onClick = {
                            viewModel.selectProfile(profile.userId, onProfileReady)
                        })
                    }
                }
            }

            PrimaryButton(text = "➕ Crear nuevo perfil", modifier = Modifier.padding(top = 16.dp)) {
                showCreateSheet = true
            }
        }
    }

    if (showCreateSheet) {
        CreateProfileSheet(
            onDismiss = { showCreateSheet = false },
            onCreate = { alias, avatar ->
                viewModel.createProfile(alias, avatar) { newId ->
                    showCreateSheet = false
                    onProfileReady(newId)
                }
            }
        )
    }
}

@Composable
private fun ProfileRow(profile: UserProfile, onClick: () -> Unit) {
    AppCard(onClick = onClick, contentDescriptionLabel = "Perfil de ${profile.alias}") {
        Column {
            Text("${profile.avatarEmoji}  ${profile.alias}", style = MaterialTheme.typography.titleLarge)
            Text("Nivel ${profile.currentLevel} · ${profile.totalPoints} puntos", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CreateProfileSheet(onDismiss: () -> Unit, onCreate: (String, String) -> Unit) {
    var alias by remember { mutableStateOf("") }
    var selectedAvatar by remember { mutableStateOf(AVAILABLE_AVATARS.first()) }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .padding(20.dp)
                .padding(bottom = 24.dp)
        ) {
            Text("Crea tu perfil", style = MaterialTheme.typography.titleLarge)
            Text(
                "Usa solo un alias o apodo, no tu nombre completo.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
            )
            OutlinedTextField(
                value = alias,
                onValueChange = { if (it.length <= 20) alias = it },
                label = { Text("Tu alias") },
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                "Elige tu avatar",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 20.dp, bottom = 8.dp)
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(AVAILABLE_AVATARS) { avatar ->
                    AvatarChip(avatar = avatar, selected = avatar == selectedAvatar) { selectedAvatar = avatar }
                }
            }
            PrimaryButton(
                text = "Comenzar aventura",
                enabled = alias.isNotBlank(),
                modifier = Modifier.padding(top = 24.dp)
            ) {
                onCreate(alias, selectedAvatar)
            }
        }
    }
}

@Composable
private fun AvatarChip(avatar: String, selected: Boolean, onClick: () -> Unit) {
    val bg = if (selected) {
        MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    Box(
        modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(bg)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(avatar, fontSize = 26.sp)
    }
}
