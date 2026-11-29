package com.proect.memorylabyrinth.feature.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val s = state.settings

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Настройки") },
                navigationIcon = { TextButton(onClick = onBack) { Text("Назад") } }
            )
        }
    ) { padding: PaddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            SettingSwitchRow(
                title = "Звук",
                checked = s.soundEnabled,
                onCheckedChange = { viewModel.onEvent(SettingsEvent.SetSound(it)) }
            )

            SettingSwitchRow(
                title = "Вибрация",
                checked = s.vibrationEnabled,
                onCheckedChange = { viewModel.onEvent(SettingsEvent.SetVibration(it)) }
            )

            Text(
                text = "Показ пути: ${s.showPathMillis} мс",
                style = MaterialTheme.typography.bodyLarge
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TextButton(onClick = { viewModel.onEvent(SettingsEvent.SetShowPathMillis(900L)) }) { Text("900") }
                TextButton(onClick = { viewModel.onEvent(SettingsEvent.SetShowPathMillis(1500L)) }) { Text("1500") }
                TextButton(onClick = { viewModel.onEvent(SettingsEvent.SetShowPathMillis(2000L)) }) { Text("2000") }
            }

            Text(
                text = "Тема (darkTheme=null → как в системе)",
                style = MaterialTheme.typography.bodyMedium
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TextButton(onClick = { viewModel.onEvent(SettingsEvent.SetDarkTheme(null)) }) { Text("Система") }
                TextButton(onClick = { viewModel.onEvent(SettingsEvent.SetDarkTheme(false)) }) { Text("Светлая") }
                TextButton(onClick = { viewModel.onEvent(SettingsEvent.SetDarkTheme(true)) }) { Text("Тёмная") }
            }
        }
    }
}

@Composable
private fun SettingSwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}