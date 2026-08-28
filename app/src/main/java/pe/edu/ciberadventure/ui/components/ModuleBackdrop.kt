package pe.edu.ciberadventure.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pe.edu.ciberadventure.ui.theme.ModuleVisuals

/**
 * Fondo decorativo con el emoji e color del módulo, apenas visible, para que
 * las pantallas de reto no se sientan vacías cuando el contenido es corto.
 */
@Composable
fun ModuleBackdrop(moduleKey: String, modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    val color = ModuleVisuals.colorFor(moduleKey)
    val emoji = ModuleVisuals.iconFor(moduleKey)
    Box(modifier = modifier.fillMaxSize()) {
        Text(
            emoji,
            fontSize = 260.sp,
            color = color.copy(alpha = 0.08f),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(y = 70.dp)
        )
        content()
    }
}
