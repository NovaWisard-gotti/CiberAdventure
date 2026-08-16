package pe.edu.ciberadventure

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import pe.edu.ciberadventure.ui.navigation.CiberAdventureNavGraph
import pe.edu.ciberadventure.ui.theme.CiberAdventureTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val container = (application as CiberAdventureApp).container

        setContent {
            CiberAdventureTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CiberAdventureNavGraph(container = container)
                }
            }
        }
    }
}
