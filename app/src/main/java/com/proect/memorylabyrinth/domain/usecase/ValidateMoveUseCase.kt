package com.proect.memorylabyrinth.domain.usecase

import com.proect.memorylabyrinth.domain.model.Cell
import com.proect.memorylabyrinth.domain.model.Path

class ValidateMoveUseCase {

    data class Input(
        val path: Path,
        /** какой шаг игрок должен сделать сейчас (индекс в path.cells) */
        val expectedIndex: Int,
        /** клетка, которую выбрал игрок */
        val chosen: Cell,
        /** ошибки до этого хода */
        val mistakesSoFar: Int,
        /** требовать ли, чтобы ход был строго следующим по маршруту */
        val strictOrder: Boolean = true
    )

    data class Output(
        val isCorrect: Boolean,
        val newExpectedIndex: Int,
        val mistakes: Int,
        val isFinished: Boolean
    )

    operator fun invoke(input: Input): Output {
        val expectedIdx = input.expectedIndex.coerceIn(0, input.path.length - 1)
        val expectedCell = input.path[expectedIdx]

        val correct = if (input.strictOrder) {
            input.chosen == expectedCell
        } else {
            // если захотите "нестрогий" режим — можно допустить любой следующий корректный участок
            input.path.indexOf(input.chosen) == expectedIdx
        }

        val newIndex = if (correct) expectedIdx + 1 else expectedIdx
        val newMistakes = if (correct) input.mistakesSoFar else input.mistakesSoFar + 1
        val finished = newIndex >= input.path.length

        return Output(
            isCorrect = correct,
            newExpectedIndex = newIndex,
            mistakes = newMistakes,
            isFinished = finished
        )
    }
}