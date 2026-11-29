package com.proect.memorylabyrinth.ui.util

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Content<T>(val data: T) : UiState<T>
    data class Error(
        val message: String,
        val throwable: Throwable? = null
    ) : UiState<Nothing>
}

inline fun <T> UiState<T>.dataOrNull(): T? = (this as? UiState.Content<T>)?.data