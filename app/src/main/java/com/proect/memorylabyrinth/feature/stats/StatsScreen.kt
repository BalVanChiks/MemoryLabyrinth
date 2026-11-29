package com.proect.memorylabyrinth.feature.stats


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.proect.memorylabyrinth.ui.components.PrimaryButton
import com.proect.memorylabyrinth.ui.util.Formatters

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(
    viewModel: StatsViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val ui = state.ui

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Статистика") },
                navigationIcon = { TextButton(onClick = onBack) { Text("Назад") } }
            )
        }
    ) { padding: PaddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Игр всего: ${ui.stats.totalGames}", style = MaterialTheme.typography.bodyLarge)
            Text("Побед: ${ui.stats.totalWins}", style = MaterialTheme.typography.bodyLarge)
            Text("Лучший счёт: ${ui.stats.bestScore}", style = MaterialTheme.typography.bodyLarge)
            Text("Лучший уровень (классика): ${ui.stats.bestLevelClassic}", style = MaterialTheme.typography.bodyLarge)
            Text("Лучший уровень (тренировка): ${ui.stats.bestLevelTraining}", style = MaterialTheme.typography.bodyLarge)

            PrimaryButton(text = "Очистить статистику", onClick = { viewModel.onEvent(StatsEvent.ClearAll) })

            Divider()

            Text("Последние попытки:", style = MaterialTheme.typography.titleMedium)
            ui.lastResults.forEach { r ->
                Text(
                    text = buildString {
                        append("${r.mode} • L${r.levelNumber} • path=${r.pathLength} • ")
                        append(if (r.success) "OK" else "FAIL")
                        append(" • mistakes=${r.mistakes} • score=${r.score} • ")
                        append(Formatters.formatMillisToMmSs(r.durationMillis))
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}