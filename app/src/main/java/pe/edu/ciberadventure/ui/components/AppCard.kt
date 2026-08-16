package pe.edu.ciberadventure.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

/** Tarjeta contenedora reutilizable, con esquinas redondeadas y elevación suave. */
@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    contentDescriptionLabel: String? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val base = modifier
        .fillMaxWidth()
        .let { m -> if (contentDescriptionLabel != null) m.semantics { contentDescription = contentDescriptionLabel } else m }
        .let { m -> if (onClick != null) m.clickable(onClick = onClick) else m }

    Card(
        modifier = base,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        androidx.compose.foundation.layout.Box(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}
