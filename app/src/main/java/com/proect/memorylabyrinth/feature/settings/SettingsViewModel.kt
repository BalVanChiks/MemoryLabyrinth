package com.proect.memorylabyrinth.feature.settings


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.proect.memorylabyrinth.domain.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repo: SettingsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SettingsState())
    val state: StateFlow<SettingsState> = _state

    init {
        viewModelScope.launch {
            repo.observe().collectLatest { s ->
                _state.update { it.copy(settings = s) }
            }
        }
    }

    fun onEvent(event: SettingsEvent) {
        viewModelScope.launch {
            when (event) {
                is SettingsEvent.SetSound -> repo.setSoundEnabled(event.enabled)
                is SettingsEvent.SetVibration -> repo.setVibrationEnabled(event.enabled)
                is SettingsEvent.SetShowPathMillis -> repo.setShowPathMillis(event.value)
                is SettingsEvent.SetDarkTheme -> repo.setDarkTheme(event.value)
            }
        }
    }
}