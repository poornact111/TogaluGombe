package com.example.togalugombe.presentation.historyfeed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.togalugombe.domain.model.HistoryVideo
import com.example.togalugombe.domain.usecase.GetHistoryVideosUseCase
import com.example.togalugombe.domain.usecase.SyncHistoryVideosUseCase
import com.example.togalugombe.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HistoryFeedState(
    val videos: List<HistoryVideo> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSyncing: Boolean = false
)

@HiltViewModel
class HistoryFeedViewModel @Inject constructor(
    private val getHistoryVideosUseCase: GetHistoryVideosUseCase,
    private val syncHistoryVideosUseCase: SyncHistoryVideosUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HistoryFeedState())
    val state: StateFlow<HistoryFeedState> = _state.asStateFlow()

    init {
        loadVideos()
        syncVideos()
    }

    private fun loadVideos() {
        getHistoryVideosUseCase().onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        videos = result.data ?: emptyList(),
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

    fun syncVideos() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isSyncing = true)
            when (val result = syncHistoryVideosUseCase()) {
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
