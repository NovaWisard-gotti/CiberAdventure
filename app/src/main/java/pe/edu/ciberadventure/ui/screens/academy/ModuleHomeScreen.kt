package pe.edu.ciberadventure.ui.screens.academy

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.edu.ciberadventure.data.local.entity.Lesson
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.components.AppCard
import pe.edu.ciberadventure.ui.components.LoadingState
import pe.edu.ciberadventure.ui.components.PrimaryButton
import pe.edu.ciberadventure.ui.components.ProgressCard
import pe.edu.ciberadventure.util.GenericViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModuleHomeScreen(
    userId: Long,
    moduleKey: String,
    container: AppContainer,
    onBack: () -> Unit,
    onStartChallenges: () -> Unit
) {
    val viewModel: ModuleHomeViewModel = viewModel(
        factory = GenericViewModelFactory { ModuleHomeViewModel(userId, moduleKey, container.academyRepository) }
    )
    val state by viewModel.state.collectAsState()
    var openLesson by remember { mutableStateOf<Lesson?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.module?.title ?: "") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        if (state.loading || state.module == null) {
            LoadingState(modifier = Modifier.padding(padding))
            return@Scaffold
        }

        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(state.module!!.description, style = MaterialTheme.typography.bodyLarge)
                }
                item {
                    val progress = state.progress
                    ProgressCard(
                        title = "Retos practicados",
                        current = progress?.itemsAttempted ?: 0,
                        total = progress?.totalItems ?: 0,
                        subtitle = if ((progress?.itemsAttempted ?: 0) > 0) {
                            "${progress?.itemsCorrect ?: 0} acertados"
                        } else null
                    )
                }
                item {
                    Text("Lecciones", style = MaterialTheme.typography.titleLarge)
                }
                items(state.lessons) { lesson ->
                    val isRead = (state.progress?.lessonsCompleted ?: 0) >= lesson.orderIndex
                    AppCard(onClick = { openLesson = lesson }, contentDescriptionLabel = "Lección: ${lesson.title}") {
                        Column {
                            Text((if (isRead) "✅ " else "📘 ") + lesson.title, style = MaterialTheme.typography.titleMedium)
                            Text(lesson.content, style = MaterialTheme.typography.bodyMedium, maxLines = 2)
                        }
                    }
                }
            }
            PrimaryButton(text = "🎮 Practicar retos", modifier = Modifier.padding(16.dp)) {
                onStartChallenges()
            }
        }
    }

    val lesson = openLesson
    if (lesson != null) {
        LessonDialog(lesson = lesson, onDismiss = {
            viewModel.markLessonRead()
            openLesson = null
        })
    }
}

@Composable
private fun LessonDialog(lesson: Lesson, onDismiss: () -> Unit) {
    androidx.compose.material3.AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(lesson.title) },
        text = { Text(lesson.content, style = MaterialTheme.typography.bodyLarge) },
        confirmButton = {
            androidx.compose.material3.TextButton(onClick = onDismiss) { Text("Entendido") }
        }
    )
}
