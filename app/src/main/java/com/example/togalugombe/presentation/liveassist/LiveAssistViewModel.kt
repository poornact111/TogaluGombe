package com.example.togalugombe.presentation.liveassist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.togalugombe.domain.model.Play
import com.example.togalugombe.domain.usecase.GetPlaysUseCase
import com.example.togalugombe.domain.usecase.SyncPlaysUseCase
import com.example.togalugombe.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LiveAssistState(
    val plays: List<Play> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSyncing: Boolean = false
)

@HiltViewModel
class LiveAssistViewModel @Inject constructor(
    private val getPlaysUseCase: GetPlaysUseCase,
    private val syncPlaysUseCase: SyncPlaysUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LiveAssistState())
    val state: StateFlow<LiveAssistState> = _state.asStateFlow()

    init {
        loadPlays()
        syncPlays()
    }

    private fun loadPlays() {
        getPlaysUseCase().onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        plays = result.data ?: emptyList(),
                        isLoading = false,
                        error = null
                    )
                }
                is Resource.Error -> {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
                is Resource.Loading -> {
                    _state.value = _state.value.copy(isLoading = true)
                }
            }
        }.launchIn(viewModelScope)
    }

    fun syncPlays() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isSyncing = true)
            when (val result = syncPlaysUseCase()) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(isSyncing = false, error = null)
                }
                is Resource.Error -> {
                    _state.value = _state.value.copy(isSyncing = false, error = result.message)
                }
                is Resource.Loading -> Unit
            }
        }
    }
}
