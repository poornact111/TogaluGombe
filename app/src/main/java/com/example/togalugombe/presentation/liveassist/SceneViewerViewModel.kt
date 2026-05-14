package com.example.togalugombe.presentation.liveassist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.togalugombe.domain.model.Scene
import com.example.togalugombe.domain.usecase.GetScenesForPlayUseCase
import com.example.togalugombe.domain.usecase.SyncScenesUseCase
import com.example.togalugombe.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SceneViewerState(
    val scenes: List<Scene> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSyncing: Boolean = false
)

@HiltViewModel
class SceneViewerViewModel @Inject constructor(
    private val getScenesForPlayUseCase: GetScenesForPlayUseCase,
    private val syncScenesUseCase: SyncScenesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SceneViewerState())
    val state: StateFlow<SceneViewerState> = _state.asStateFlow()

    private var currentPlayId: String? = null

    fun initForPlay(playId: String) {
        if (currentPlayId == playId) return
        currentPlayId = playId
        loadScenes(playId)
        syncScenes(playId)
    }

    private fun loadScenes(playId: String) {
        getScenesForPlayUseCase(playId).onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        scenes = result.data ?: emptyList(),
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

    fun syncScenes(playId: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isSyncing = true)
            when (val result = syncScenesUseCase(playId)) {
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
