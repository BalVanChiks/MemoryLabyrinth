package com.proect.memorylabyrinth.domain.usecase


import com.proect.memorylabyrinth.domain.engine.ScoringEngine
import com.proect.memorylabyrinth.domain.model.GameMode
import com.proect.memorylabyrinth.domain.model.GameResult
import com.proect.memorylabyrinth.domain.model.LevelConfig
import com.proect.memorylabyrinth.domain.repository.StatsRepository

class FinishLevelUseCase(
    private val statsRepository: StatsRepository,
    private val scoringEngine: ScoringEngine
) {

    data class Input(
        val mode: GameMode,
        val config: LevelConfig,
        val success: Boolean,
        val mistakes: Int,
        val durationMillis: Long,
        val usedHints: Boolean
    )

    suspend operator fun invoke(input: Input): GameResult {
        val score = if (input.config.scoringEnabled) {
            scoringEngine.calculate(
                config = input.config,
                durationMillis = input.durationMillis,
                mistakes = input.mistakes,
                usedHints = input.usedHints
            ).total
        } else 0

        val result = GameResult(
            mode = input.mode,
            levelNumber = input.config.levelNumber,
            success = input.success,
            gridSize = input.config.gridSize,
            pathLength = input.config.pathLength,
            mistakes = input.mistakes,
            durationMillis = input.durationMillis,
            score = score,
            usedHints = input.usedHints
        )

        statsRepository.saveResult(result)
        return result
    }
}