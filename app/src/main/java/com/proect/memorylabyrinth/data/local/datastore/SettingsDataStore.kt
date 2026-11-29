package com.proect.memorylabyrinth.data.local.datastore


import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.proect.memorylabyrinth.domain.repository.SettingsRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val SOUND = booleanPreferencesKey("sound_enabled")
        val VIBRATION = booleanPreferencesKey("vibration_enabled")
        val SHOW_PATH_MS = longPreferencesKey("show_path_millis")
        // null = system, иначе "true"/"false"
        val DARK_THEME = stringPreferencesKey("dark_theme")
    }

    val flow: Flow<SettingsRepository.Settings> =
        context.dataStore.data.map { prefs ->
            val darkThemeStr = prefs[Keys.DARK_THEME]
            val darkTheme = when (darkThemeStr) {
                null -> null
                "true" -> true
                "false" -> false
                else -> null
            }

            SettingsRepository.Settings(
                soundEnabled = prefs[Keys.SOUND] ?: true,
                vibrationEnabled = prefs[Keys.VIBRATION] ?: true,
                showPathMillis = prefs[Keys.SHOW_PATH_MS] ?: 1500L,
                darkTheme = darkTheme
            )
        }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.SOUND] = enabled }
    }

    suspend fun setVibrationEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.VIBRATION] = enabled }
    }

    suspend fun setShowPathMillis(value: Long) {
        context.dataStore.edit { it[Keys.SHOW_PATH_MS] = value }
    }

    suspend fun setDarkTheme(value: Boolean?) {
        context.dataStore.edit { prefs ->
            if (value == null) prefs.remove(Keys.DARK_THEME)
            else prefs[Keys.DARK_THEME] = value.toString()
        }
    }
}