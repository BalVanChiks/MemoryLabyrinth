package com.proect.memorylabyrinth.feature.game.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.proect.memorylabyrinth.feature.game.model.CellUi

@Composable
fun CellView(
    cell: CellUi,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showMarkers: Boolean = true
) {
    val fillColor = when {
        cell.error -> MaterialTheme.colorScheme.error
        cell.revealed -> MaterialTheme.colorScheme.tertiary
        cell.selected -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.surface
    }

    val isStartVisible = showMarkers && cell.isStart
    val isEndVisible = showMarkers && cell.isEnd

    val borderColor = when {
        isStartVisible -> MaterialTheme.colorScheme.secondary
        isEndVisible -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.outline
    }
    val borderWidth = if (isStartVisible || isEndVisible) 2.dp else 1.dp

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .aspectRatio(1f)
            .border(borderWidth, borderColor, RoundedCornerShape(6.dp))
            .background(fillColor, RoundedCornerShape(6.dp))
            .clickable(enabled = enabled) { onClick() }
    ) {
        val label = when {
            isStartVisible -> "S"
            isEndVisible -> "E"
            else -> null
        }
        if (label != null) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}