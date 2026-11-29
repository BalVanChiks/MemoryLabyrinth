package com.proect.memorylabyrinth.data.mapper

import com.proect.memorylabyrinth.data.local.db.entity.StatsEntity
import com.proect.memorylabyrinth.domain.model.GameMode
import com.proect.memorylabyrinth.domain.model.GameResult
import com.proect.memorylabyrinth.domain.model.GridSize

object StatsMapper {

    fun toEntity(result: GameResult): StatsEntity =
        StatsEntity(
            mode = result.mode.name,
            levelNumber = result.levelNumber,
            success = result.success,
            gridWidth = result.gridSize.width,
            gridHeight = result.gridSize.height,
            pathLength = result.pathLength,
            mistakes = result.mistakes,
            durationMillis = result.durationMillis,
            score = result.score,
            usedHints = result.usedHints,
            timestampMillis = result.timestampMillis
        )

    fun fromEntity(entity: StatsEntity): GameResult =
        GameResult(
            mode = runCatching { GameMode.valueOf(entity.mode) }.getOrElse { GameMode.CLASSIC },
            levelNumber = entity.levelNumber,
            success = entity.success,
            gridSize = GridSize(entity.gridWidth, entity.gridHeight),
            pathLength = entity.pathLength,
            mistakes = entity.mistakes,
            durationMillis = entity.durationMillis,
            score = entity.score,
            usedHints = entity.usedHints,
            timestampMillis = entity.timestampMillis
        )
}