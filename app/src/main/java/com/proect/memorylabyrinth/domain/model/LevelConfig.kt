package com.proect.memorylabyrinth.domain.model

data class LevelConfig(
    val levelNumber: Int,
    val gridSize: GridSize,
    val pathLength: Int,
    val showPathMillis: Long = 1500L,
    val rules: com.proect.memorylabyrinth.domain.engine.MazeRules = com.proect.memorylabyrinth.domain.engine.MazeRules(),
    val scoringEnabled: Boolean = true,
    val hintsEnabled: Boolean = false
) {
    init {
        require(levelNumber >= 1)
        require(pathLength >= 2) { "pathLength should be >= 2" }
        require(showPathMillis in 200L..10_000L)
    }
}