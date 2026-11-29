package com.proect.memorylabyrinth.feature.game


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.proect.memorylabyrinth.domain.model.GameMode
import com.proect.memorylabyrinth.feature.game.model.GamePhase
import com.proect.memorylabyrinth.feature.game.ui.MazeGrid
import com.proect.memorylabyrinth.feature.game.ui.OverlayCountdown
import com.proect.memorylabyrinth.ui.components.PrimaryButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    viewModel: GameViewModel,
    mode: String,
    showPathMillisOverride: Long?,
    pathLengthOverride: Int?,
    onBack: () -> Unit,
    onFinish: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(mode, showPathMillisOverride, pathLengthOverride) {
        val m = if (mode.equals("training", ignoreCase = true))
            com.proect.memorylabyrinth.domain.model.GameMode.TRAINING
        else
            com.proect.memorylabyrinth.domain.model.GameMode.CLASSIC

        viewModel.onEvent(
            GameEvent.Start(
                mode = m,
                showPathMillisOverride = showPathMillisOverride,
                pathLengthOverride = pathLengthOverride
            )
        )
    }

    LaunchedEffect(mode) {
        val m = if (mode.equals("training", ignoreCase = true)) GameMode.TRAINING else GameMode.CLASSIC
        viewModel.onEvent(GameEvent.Start(m))
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Игра") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Назад") }
                }
            )
        }
    ) { padding: PaddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val cfg = state.config
            Text(
                text = buildString {
                    append(
                        when (state.mode) {
                            GameMode.CLASSIC -> "Классика"
                            GameMode.TRAINING -> "Тренировка"
                        }
                    )
                    if (cfg != null) append(" • Уровень ${cfg.levelNumber} • Путь ${cfg.pathLength}")
                },
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = state.message ?: "",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Ошибки: ${state.mistakes}/${state.maxMistakes}  " +
                        (state.lastResultScore?.let { "Очки: $it" } ?: ""),
                style = MaterialTheme.typography.bodyMedium
            )

            MazeGrid(
                gridSize = state.gridSize,
                cells = state.cells,
                enabled = state.phase == GamePhase.PlayerTurn,
                showMarkers = state.phase == GamePhase.ShowingPath, // <-- S/E видны только во время показа пути
                onCellTapped = { viewModel.onEvent(GameEvent.CellTapped(it)) }
            )

            when (state.phase) {
                GamePhase.PlayerTurn -> {
                    if (cfg?.hintsEnabled == true) {
                        PrimaryButton(
                            text = "Подсказка (показать путь)",
                            onClick = { viewModel.onEvent(GameEvent.Hint) }
                        )
                    }
                }
                GamePhase.Success -> {
                    if (state.mode == GameMode.CLASSIC) {
                        PrimaryButton(
                            text = "Следующий уровень",
                            onClick = { viewModel.onEvent(GameEvent.NextLevel) }
                        )
                    } else {
                        PrimaryButton(text = "Готово", onClick = onFinish)
                    }
                    TextButton(onClick = { viewModel.onEvent(GameEvent.Restart) }) { Text("Заново") }
                }
                GamePhase.Fail -> {
                    PrimaryButton(text = "Попробовать снова", onClick = { viewModel.onEvent(GameEvent.Restart) })
                    TextButton(onClick = onFinish) { Text("К статистике") }
                }
                GamePhase.ShowingPath -> {
                    // кнопки не нужны
                }
            }
        }

        if (state.phase == GamePhase.ShowingPath) {
            val sec = (state.showingRemainingMillis / 1000.0).coerceAtLeast(0.0)
            OverlayCountdown(text = "Запоминай…  ${"%.1f".format(sec)}с")
        }
    }
}