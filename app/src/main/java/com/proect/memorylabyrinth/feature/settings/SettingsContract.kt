package com.proect.memorylabyrinth.feature.settings


import com.proect.memorylabyrinth.domain.repository.SettingsRepository

data class SettingsState(
    val settings: SettingsRepository.Settings = SettingsRepository.Settings()
)

sealed interface SettingsEvent {
    data class SetSound(val enabled: Boolean) : SettingsEvent
    data class SetVibration(val enabled: Boolean) : SettingsEvent
    data class SetShowPathMillis(val value: Long) : SettingsEvent
    data class SetDarkTheme(val value: Boolean?) : SettingsEvent
}