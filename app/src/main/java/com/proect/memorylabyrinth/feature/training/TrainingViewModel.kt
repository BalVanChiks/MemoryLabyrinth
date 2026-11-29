package com.proect.memorylabyrinth.feature.training

import androidx.lifecycle.ViewModel
import com.proect.memorylabyrinth.feature.training.model.TrainingPreset
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class TrainingViewModel @Inject constructor() : ViewModel() {

    private val presets = listOf(
        TrainingPreset("Лёгкий", showPathMillis = 2200L, pathLength = 5, description = "Длинный показ, короткий путь"),
        TrainingPreset("Нормальный", showPathMillis = 1500L, pathLength = 7, description = "Баланс"),
        TrainingPreset("Сложный", showPathMillis = 900L, pathLength = 9, description = "Быстрый показ, длинный путь")
    )

    private val _state = MutableStateFlow(
        TrainingState(presets = presets, selectedIndex = 1)
    )
    val state: StateFlow<TrainingState> = _state

    fun onEvent(event: TrainingEvent) {
        when (event) {
            is TrainingEvent.SelectPreset ->
                _state.update { it.copy(selectedIndex = event.index.coerceIn(presets.indices)) }
        }
    }
}