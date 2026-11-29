package com.proect.memorylabyrinth.feature.menu

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class MenuViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(MenuState())
    val state: StateFlow<MenuState> = _state

    fun onEvent(event: MenuEvent) {
        when (event) {
            MenuEvent.Load -> {
                // здесь можно подтянуть версию/прогресс и т.п.
            }
        }
    }
}