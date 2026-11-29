package com.proect.memorylabyrinth.feature.game


import com.proect.memorylabyrinth.domain.model.Cell
import com.proect.memorylabyrinth.domain.model.GameMode
import com.proect.memorylabyrinth.domain.model.GridSize
import com.proect.memorylabyrinth.domain.model.LevelConfig
import com.proect.memorylabyrinth.domain.model.Path
import com.proect.memorylabyrinth.feature.game.model.CellUi
import com.proect.memorylabyrinth.feature.game.model.GamePhase

data class GameState(
    val mode: GameMode = GameMode.CLASSIC,
    val phase: GamePhase = GamePhase.ShowingPath,

    val config: LevelConfig? = null,
    val path: Path? = null,

    val gridSize: GridSize = GridSize(6, 6),
    val cells: List<CellUi> = emptyList(),

    val expectedIndex: Int = 0,
    val mistakes: Int = 0,
    val maxMistakes: Int = 3,

    val usedHints: Boolean = false,

    val showingRemainingMillis: Long = 0L,

    val startedAtMillis: Long = 0L,
    val endedAtMillis: Long = 0L,

    val lastResultScore: Int? = null,
    val message: String? = null
)



sealed interface GameEffect {
    data object NavigateBack : GameEffect
    data object NavigateFinish : GameEffect
}

sealed interface GameEvent {
    data class Start(
        val mode: com.proect.memorylabyrinth.domain.model.GameMode,
        val showPathMillisOverride: Long? = null,
        val pathLengthOverride: Int? = null
    ) : GameEvent

    data class CellTapped(val cell: com.proect.memorylabyrinth.domain.model.Cell) : GameEvent
    data object Restart : GameEvent
    data object Hint : GameEvent
    data object NextLevel : GameEvent
}