package com.proect.memorylabyrinth.domain.repository

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {

    data class Settings(
        val soundEnabled: Boolean = true,
        val vibrationEnabled: Boolean = true,
        val showPathMillis: Long = 1500L,
        val darkTheme: Boolean? = null // null = system
    )

    fun observe(): Flow<Settings>

    suspend fun setSoundEnabled(enabled: Boolean)
    suspend fun setVibrationEnabled(enabled: Boolean)
    suspend fun setShowPathMillis(value: Long)
    suspend fun setDarkTheme(value: Boolean?) // null=system
}