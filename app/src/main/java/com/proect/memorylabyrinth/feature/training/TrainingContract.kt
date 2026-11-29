package com.proect.memorylabyrinth.feature.training


import com.proect.memorylabyrinth.feature.training.model.TrainingPreset

data class TrainingState(
    val presets: List<TrainingPreset> = emptyList(),
    val selectedIndex: Int = 0
)

sealed interface TrainingEvent {
    data class SelectPreset(val index: Int) : TrainingEvent
}