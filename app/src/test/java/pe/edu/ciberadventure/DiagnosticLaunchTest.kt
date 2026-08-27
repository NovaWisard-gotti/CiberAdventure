package pe.edu.ciberadventure

import android.app.Application
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowLooper

/**
 * Arranca MainActivity igual que un dispositivo real (usando la Application
 * declarada en AndroidManifest.xml, NO una forzada por @Config), para
 * detectar crashes de arranque que las pruebas unitarias con base de datos
 * en memoria no cubren.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class DiagnosticLaunchTest {

    @Test
    fun `la Application declarada en el manifest es CiberAdventureApp`() {
        val app: Application = ApplicationProvider.getApplicationContext()
        assertTrue(app is CiberAdventureApp)
    }

    @Test
    fun `launch MainActivity like a real device`() {
        val controller = Robolectric.buildActivity(MainActivity::class.java)
        controller.create()
        controller.start()
        controller.resume()
        ShadowLooper.idleMainLooper()
        Thread.sleep(200)
        ShadowLooper.idleMainLooper()
        controller.pause()
        controller.stop()
        controller.destroy()
    }
}
