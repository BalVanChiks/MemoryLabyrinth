package com.proect.memorylabyrinth.feature.stats.model


import com.proect.memorylabyrinth.domain.model.GameResult
import com.proect.memorylabyrinth.domain.repository.StatsRepository

data class StatsUiModel(
    val stats: StatsRepository.GameStats = StatsRepository.GameStats(
        totalGames = 0,
        totalWins = 0,
        bestScore = 0,
        bestLevelClassic = 0,
        bestLevelTraining = 0
    ),
    val lastResults: List<GameResult> = emptyList()
)