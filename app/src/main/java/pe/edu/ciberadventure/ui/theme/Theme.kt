package pe.edu.ciberadventure.ui.theme

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = BluePrimary,
    onPrimary = SurfaceLight,
    secondary = TealSecondary,
    tertiary = OrangeAccent,
    background = BackgroundLight,
    surface = SurfaceLight,
    onBackground = OnSurfaceLight,
    onSurface = OnSurfaceLight,
    error = RedAlert
)

private val DarkColors = darkColorScheme(
    primary = BluePrimaryDark,
    onPrimary = OnSurfaceDark,
    secondary = TealSecondary,
    tertiary = OrangeAccent,
    background = BackgroundDark,
    surface = SurfaceDark,
    onBackground = OnSurfaceDark,
    onSurface = OnSurfaceDark,
    error = RedAlert
)

@Composable
fun CiberAdventureTheme(
    // Fijo en claro a propósito: la identidad visual de la app (colores por
    // módulo, insignias, etc.) no debe cambiar según el modo oscuro/claro
    // del sistema del dispositivo.
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false, // se prioriza la identidad visual propia sobre Material You
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = CiberAdventureTypography,
        content = content
    )
}
