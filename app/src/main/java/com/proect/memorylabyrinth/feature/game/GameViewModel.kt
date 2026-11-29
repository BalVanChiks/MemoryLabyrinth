package com.proect.memorylabyrinth.feature.game


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.proect.memorylabyrinth.domain.engine.PathGenerator
import com.proect.memorylabyrinth.domain.engine.ScoringEngine
import com.proect.memorylabyrinth.domain.model.GameMode
import com.proect.memorylabyrinth.domain.model.GridSize
import com.proect.memorylabyrinth.domain.model.LevelConfig
import com.proect.memorylabyrinth.domain.usecase.FinishLevelUseCase
import com.proect.memorylabyrinth.domain.usecase.GenerateLevelUseCase
import com.proect.memorylabyrinth.domain.usecase.ValidateMoveUseCase
import com.proect.memorylabyrinth.domain.repository.SettingsRepository
import com.proect.memorylabyrinth.domain.repository.StatsRepository
import com.proect.memorylabyrinth.feature.game.logic.GameTimer
import com.proect.memorylabyrinth.feature.game.model.CellUi
import com.proect.memorylabyrinth.feature.game.model.GamePhase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    private val statsRepository: StatsRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    // локально создаём доменную логику (чтобы не расширять DI прямо сейчас)
    private val pathGenerator = PathGenerator()
    private val generateLevel = GenerateLevelUseCase(pathGenerator)
    private val validateMove = ValidateMoveUseCase()
    private val finishLevel = FinishLevelUseCase(statsRepository, ScoringEngine())
    private val timer = GameTimer()

    private var currentLevelNumber: Int = 1

    private val settingsFlow = settingsRepository.observe()
        .stateIn(viewModelScope, SharingStarted.Eagerly, SettingsRepository.Settings())

    private val _state = MutableStateFlow(GameState())
    val state: StateFlow<GameState> = _state

    private val _effects = MutableSharedFlow<GameEffect>()
    val effects = _effects.asSharedFlow()

    fun onEvent(event: GameEvent) {
        when (event) {
            is GameEvent.Start -> startNewRun(
                mode = event.mode,
                resetLevel = true,
                showPathMillisOverride = event.showPathMillisOverride,
                pathLengthOverride = event.pathLengthOverride
            )
            is GameEvent.CellTapped -> onCellTapped(event.cell)
            GameEvent.Restart -> startNewRun(_state.value.mode, resetLevel = true)
            GameEvent.Hint -> useHint()
            GameEvent.NextLevel -> startNewRun(_state.value.mode, resetLevel = false)
        }
    }

    private fun startNewRun(
        mode: GameMode,
        resetLevel: Boolean,
        showPathMillisOverride: Long? = null,
        pathLengthOverride: Int? = null
    ) {
        viewModelScope.launch {
            if (resetLevel) currentLevelNumber = 1

            val settings = settingsFlow.value
            val grid = GridSize(6, 6)

            val pathLength = when (mode) {
                GameMode.CLASSIC -> (3 + (currentLevelNumber - 1)).coerceAtMost(grid.width * grid.height)
                GameMode.TRAINING -> (pathLengthOverride ?: 7).coerceIn(2, grid.width * grid.height)
            }

            val showMs = showPathMillisOverride ?: settings.showPathMillis

            val config = LevelConfig(
                levelNumber = currentLevelNumber,
                gridSize = grid,
                pathLength = pathLength,
                showPathMillis = showMs,
                scoringEnabled = (mode == GameMode.CLASSIC),
                hintsEnabled = true
            )

            val generated = generateLevel(config)
            val startCell = generated.path.start
            val endCell = generated.path.end

            _state.value = GameState(
                mode = mode,
                phase = GamePhase.ShowingPath,
                config = generated.config,
                path = generated.path,
                gridSize = generated.config.gridSize,
                cells = generated.config.gridSize.allCells().map { c ->
                    CellUi(
                        cell = c,
                        isStart = (c == startCell),
                        isEnd = (c == endCell)
                    )
                },
                expectedIndex = 0,
                mistakes = 0,
                maxMistakes = if (mode == GameMode.CLASSIC) 3 else 999,
                usedHints = false,
                showingRemainingMillis = generated.config.showPathMillis,
                startedAtMillis = System.currentTimeMillis(),
                message = "Запоминай путь…"
            )

            revealPathTemporarily(generated.config.showPathMillis)
        }
    }

    private fun revealPathTemporarily(duration: Long) {
        viewModelScope.launch {
            val pathCells = _state.value.path?.cells.orEmpty().toSet()
            _state.update { s ->
                s.copy(
                    phase = GamePhase.ShowingPath,
                    cells = s.cells.map { c -> c.copy(revealed = c.cell in pathCells, error = false) },
                    showingRemainingMillis = duration,
                    message = "Запоминай путь…"
                )
            }

            // простой countdown (обновление раз в 100мс)
            var remaining = duration
            while (remaining > 0) {
                timer.wait(100L)
                remaining -= 100L
                _state.update { it.copy(showingRemainingMillis = remaining.coerceAtLeast(0L)) }
            }

            _state.update { s ->
                s.copy(
                    phase = GamePhase.PlayerTurn,
                    cells = s.cells.map { it.copy(revealed = false, error = false) },
                    message = "Повтори маршрут"
                )
            }
        }
    }

    private fun onCellTapped(cell: com.proect.memorylabyrinth.domain.model.Cell) {
        val s = _state.value
        val path = s.path ?: return
        if (s.phase != GamePhase.PlayerTurn) return

        val output = validateMove(
            ValidateMoveUseCase.Input(
                path = path,
                expectedIndex = s.expectedIndex,
                chosen = cell,
                mistakesSoFar = s.mistakes,
                strictOrder = true
            )
        )

        if (!output.isCorrect) {
            val newMistakes = output.mistakes
            _state.update { st ->
                st.copy(
                    mistakes = newMistakes,
                    cells = st.cells.map { cu ->
                        if (cu.cell == cell) cu.copy(error = true) else cu.copy(error = false)
                    },
                    message = "Ошибка! (${newMistakes}/${st.maxMistakes})"
                )
            }

            if (newMistakes >= s.maxMistakes) {
                endLevel(success = false)
            }
            return
        }

        // корректный ход
        val expectedCell = path[s.expectedIndex]
        _state.update { st ->
            st.copy(
                expectedIndex = output.newExpectedIndex,
                cells = st.cells.map { cu ->
                    when {
                        cu.cell == expectedCell -> cu.copy(selected = true, error = false)
                        else -> cu.copy(error = false)
                    }
                }
            )
        }

        if (output.isFinished) {
            endLevel(success = true)
        }
    }

    private fun useHint() {
        val s = _state.value
        if (s.phase != GamePhase.PlayerTurn) return
        if (!(s.config?.hintsEnabled ?: false)) return

        _state.update { it.copy(usedHints = true) }
        revealPathTemporarily(duration = 800L)
    }

    private fun endLevel(success: Boolean) {
        viewModelScope.launch {
            val s = _state.value
            val config = s.config ?: return@launch

            val endAt = System.currentTimeMillis()
            val duration = (endAt - s.startedAtMillis).coerceAtLeast(0L)

            _state.update {
                it.copy(
                    phase = if (success) GamePhase.Success else GamePhase.Fail,
                    endedAtMillis = endAt,
                    message = if (success) "Уровень пройден!" else "Провал"
                )
            }

            val result = finishLevel(
                FinishLevelUseCase.Input(
                    mode = s.mode,
                    config = config,
                    success = success,
                    mistakes = s.mistakes,
                    durationMillis = duration,
                    usedHints = s.usedHints
                )
            )

            _state.update { it.copy(lastResultScore = result.score) }

            if (success && s.mode == GameMode.CLASSIC) {
                currentLevelNumber += 1
            }
        }
    }
}