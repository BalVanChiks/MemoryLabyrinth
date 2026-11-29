package com.proect.memorylabyrinth.data.repository


import com.proect.memorylabyrinth.data.local.datastore.SettingsDataStore
import com.proect.memorylabyrinth.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val ds: SettingsDataStore
) : SettingsRepository {

    override fun observe(): Flow<SettingsRepository.Settings> = ds.flow

    override suspend fun setSoundEnabled(enabled: Boolean) = ds.setSoundEnabled(enabled)

    override suspend fun setVibrationEnabled(enabled: Boolean) = ds.setVibrationEnabled(enabled)

    override suspend fun setShowPathMillis(value: Long) = ds.setShowPathMillis(value)

    override suspend fun setDarkTheme(value: Boolean?) = ds.setDarkTheme(value)
}