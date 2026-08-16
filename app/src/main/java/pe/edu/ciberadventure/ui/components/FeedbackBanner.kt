package pe.edu.ciberadventure.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import pe.edu.ciberadventure.ui.theme.GreenSuccess
import pe.edu.ciberadventure.ui.theme.RedAlert

/**
 * Banner de retroalimentación inmediata tras responder un reto. Usa color +
 * ícono/emoji + texto (nunca solo color) para indicar acierto/error.
 */
@Composable
fun FeedbackBanner(isCorrect: Boolean, explanation: String, modifier: Modifier = Modifier) {
    val color = if (isCorrect) GreenSuccess else RedAlert
    val emoji = if (isCorrect) "✅" else "💡"
    val label = if (isCorrect) "¡Muy bien!" else "Aprendamos de esto"

    androidx.compose.foundation.layout.Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(color.copy(alpha = 0.12f))
            .padding(16.dp)
    ) {
        Text("$emoji $label", style = MaterialTheme.typography.titleMedium, color = color)
        Text(explanation, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp), color = Color.Unspecified)
    }
}
