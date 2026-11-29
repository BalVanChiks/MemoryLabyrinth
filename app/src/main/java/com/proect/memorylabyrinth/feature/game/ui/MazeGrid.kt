package com.proect.memorylabyrinth.feature.game.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.proect.memorylabyrinth.domain.model.Cell
import com.proect.memorylabyrinth.domain.model.GridSize
import com.proect.memorylabyrinth.feature.game.model.CellUi

@Composable
fun MazeGrid(
    gridSize: GridSize,
    cells: List<CellUi>,
    onCellTapped: (Cell) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showMarkers: Boolean = true
) {
    val map = remember(cells) { cells.associateBy { it.cell } }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        for (y in 0 until gridSize.height) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                for (x in 0 until gridSize.width) {
                    val c = Cell(x, y)
                    val cellUi = map[c] ?: CellUi(cell = c)

                    CellView(
                        cell = cellUi,
                        enabled = enabled,
                        showMarkers = showMarkers,
                        onClick = { onCellTapped(c) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}