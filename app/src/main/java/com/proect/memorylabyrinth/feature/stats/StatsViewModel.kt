package com.proect.memorylabyrinth.feature.stats


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.proect.memorylabyrinth.domain.repository.StatsRepository
import com.proect.memorylabyrinth.feature.stats.model.StatsUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StatsViewModel @Inject constructor(
    private val statsRepository: StatsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(StatsState())
    val state: StateFlow<StatsState> = _state

    init {
        viewModelScope.launch {
            combine(
                statsRepository.observeStats(),
                statsRepository.observeLastResults(limit = 30)
            ) { stats, last ->
                StatsUiModel(stats = stats, lastResults = last)
            }.collect { ui ->
                _state.update { it.copy(ui = ui) }
            }
        }
    }

    fun onEvent(event: StatsEvent) {
        when (event) {
            StatsEvent.ClearAll -> viewModelScope.launch { statsRepository.clearAll() }
        }
    }
}