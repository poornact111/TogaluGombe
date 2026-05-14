package com.example.togalugombe.presentation.artistconnect

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.togalugombe.domain.model.Artist
import com.example.togalugombe.domain.usecase.GetArtistsUseCase
import com.example.togalugombe.domain.usecase.SyncArtistsUseCase
import com.example.togalugombe.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ArtistDirectoryState(
    val artists: List<Artist> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSyncing: Boolean = false
)

@HiltViewModel
class ArtistDirectoryViewModel @Inject constructor(
    private val getArtistsUseCase: GetArtistsUseCase,
    private val syncArtistsUseCase: SyncArtistsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ArtistDirectoryState())
    val state: StateFlow<ArtistDirectoryState> = _state.asStateFlow()

    init {
        loadArtists()
        syncArtists()
    }

    private fun loadArtists() {
        getArtistsUseCase().onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        artists = result.data ?: emptyList(),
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

    fun syncArtists() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isSyncing = true)
            when (val result = syncArtistsUseCase()) {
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
