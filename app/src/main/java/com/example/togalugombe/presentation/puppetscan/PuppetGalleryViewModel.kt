package com.example.togalugombe.presentation.puppetscan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.togalugombe.domain.model.Puppet
import com.example.togalugombe.domain.usecase.GetPuppetsUseCase
import com.example.togalugombe.domain.usecase.SyncPuppetsUseCase
import com.example.togalugombe.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PuppetGalleryState(
    val puppets: List<Puppet> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSyncing: Boolean = false
)

@HiltViewModel
class PuppetGalleryViewModel @Inject constructor(
    private val getPuppetsUseCase: GetPuppetsUseCase,
    private val syncPuppetsUseCase: SyncPuppetsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PuppetGalleryState())
    val state: StateFlow<PuppetGalleryState> = _state.asStateFlow()

    init {
        loadPuppets()
        syncPuppets()
    }

    private fun loadPuppets() {
        getPuppetsUseCase().onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        puppets = result.data ?: emptyList(),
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

    fun syncPuppets() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isSyncing = true)
            when (val result = syncPuppetsUseCase()) {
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
