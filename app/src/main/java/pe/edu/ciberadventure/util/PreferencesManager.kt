package pe.edu.ciberadventure.util

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "ciberadventure_prefs")

/**
 * Preferencias simples y locales: solo guarda cuál es el perfil activo en
 * este dispositivo. No se usa para ningún dato identificable de la persona.
 */
class PreferencesManager(private val context: Context) {

    private val activeUserIdKey = longPreferencesKey("active_user_id")

    val activeUserId: Flow<Long?> = context.dataStore.data.map { prefs ->
        prefs[activeUserIdKey]?.takeIf { it > 0L }
    }

    suspend fun setActiveUserId(userId: Long) {
        context.dataStore.edit { prefs -> prefs[activeUserIdKey] = userId }
    }

    suspend fun clearActiveUser() {
        context.dataStore.edit { prefs -> prefs.remove(activeUserIdKey) }
    }
}
