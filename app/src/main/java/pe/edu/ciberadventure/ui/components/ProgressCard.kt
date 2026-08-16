package pe.edu.ciberadventure.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Tarjeta que muestra un título, una barra de progreso y una etiqueta ("3/10"). */
@Composable
fun ProgressCard(
    title: String,
    current: Int,
    total: Int,
    modifier: Modifier = Modifier,
    subtitle: String? = null
) {
    val safeTotal = if (total <= 0) 1 else total
    val fraction = (current.toFloat() / safeTotal.toFloat()).coerceIn(0f, 1f)

    AppCard(modifier = modifier) {
        Column {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text("$current/$total", style = MaterialTheme.typography.bodyMedium)
            }
            if (subtitle != null) {
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 2.dp))
            }
            LinearProgressIndicator(
                progress = { fraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
                    .height(10.dp),
                shape = RoundedCornerShape(8.dp)
            )
        }
    }
}
