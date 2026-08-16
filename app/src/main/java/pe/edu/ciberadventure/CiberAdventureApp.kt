package pe.edu.ciberadventure

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import pe.edu.ciberadventure.di.AppContainer

class CiberAdventureApp : Application() {

    lateinit var container: AppContainer
        private set

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        // Puebla el contenido inicial en segundo plano; es idempotente, así
        // que no hay problema si la app se abre varias veces rápidamente.
        applicationScope.launch {
            container.seeder.seedIfNeeded()
        }
    }
}
