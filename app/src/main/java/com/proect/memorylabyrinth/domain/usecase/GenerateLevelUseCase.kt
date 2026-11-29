package com.proect.memorylabyrinth.domain.usecase


import com.proect.memorylabyrinth.domain.engine.PathGenerator
import com.proect.memorylabyrinth.domain.model.LevelConfig
import com.proect.memorylabyrinth.domain.model.Path

class GenerateLevelUseCase(
    private val pathGenerator: PathGenerator
) {
    data class GeneratedLevel(
        val config: LevelConfig,
        val path: Path
    )

    operator fun invoke(config: LevelConfig): GeneratedLevel {
        val path = pathGenerator.generate(
            grid = config.gridSize,
            length = config.pathLength,
            rules = config.rules
        )
        return GeneratedLevel(config = config, path = path)
    }
}