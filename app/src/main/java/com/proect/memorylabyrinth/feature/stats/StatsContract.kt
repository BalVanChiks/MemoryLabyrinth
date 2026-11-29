package com.proect.memorylabyrinth.feature.stats


import com.proect.memorylabyrinth.feature.stats.model.StatsUiModel

data class StatsState(
    val ui: StatsUiModel = StatsUiModel()
)

sealed interface StatsEvent {
    data object ClearAll : StatsEvent
}