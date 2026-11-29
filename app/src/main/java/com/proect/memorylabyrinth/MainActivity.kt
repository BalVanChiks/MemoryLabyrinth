package com.proect.memorylabyrinth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.proect.memorylabyrinth.navigation.AppNavGraph
import com.proect.memorylabyrinth.ui.theme.MemoryMazeTheme
import com.proect.memorylabyrinth.domain.repository.SettingsRepository
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var settingsRepository: SettingsRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val settings by settingsRepository
                .observe()
                .collectAsState(initial = SettingsRepository.Settings())

            val darkTheme = settings.darkTheme ?: isSystemInDarkTheme()

            MemoryMazeTheme(
                darkTheme = darkTheme,
                dynamicColor = true
            ) {
                Surface {
                    AppNavGraph()
                }
            }
        }
    }
}