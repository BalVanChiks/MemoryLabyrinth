package com.proect.memorylabyrinth.feature.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.proect.memorylabyrinth.ui.components.InfoDialog
import com.proect.memorylabyrinth.ui.components.PrimaryButton

@Composable
fun MenuScreen(
    viewModel: MenuViewModel,
    onStartClassic: () -> Unit,
    onStartTraining: () -> Unit,
    onOpenStats: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    var showRules by rememberSaveable { mutableStateOf(false) }

    if (showRules) {
        InfoDialog(
            title = "Правила",
            message = """
                1) Сначала показывается путь (подсветка) на 1–2 сек.
                2) Затем подсветка исчезает.
                3) Твоя задача — повторить путь по памяти, начиная с клетки S и заканчивая E.
                
                Подсказка: в тренировке можно снова показать путь.
            """.trimIndent(),
            onDismiss = { showRules = false }
        )
    }

    Scaffold { padding: PaddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Memory Labyrinth", style = MaterialTheme.typography.titleLarge)
            Text("Запомни путь и повтори его.", style = MaterialTheme.typography.bodyMedium)

            PrimaryButton(text = "Играть (Классика)", onClick = onStartClassic)
            PrimaryButton(text = "Тренировка памяти", onClick = onStartTraining)
            PrimaryButton(text = "Правила", onClick = { showRules = true })
            PrimaryButton(text = "Статистика", onClick = onOpenStats)
            //PrimaryButton(text = "Настройки", onClick = onOpenSettings)

            if (state.versionName.isNotBlank()) {
                Text("v${state.versionName}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}