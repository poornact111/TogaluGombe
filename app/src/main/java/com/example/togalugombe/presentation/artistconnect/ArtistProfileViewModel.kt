package com.example.togalugombe.presentation.artistconnect

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.togalugombe.domain.model.Artist
import com.example.togalugombe.domain.usecase.GetArtistByIdUseCase
import com.example.togalugombe.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ArtistProfileState(
    val artist: Artist? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val messageSent: Boolean = false
)

@HiltViewModel
class ArtistProfileViewModel @Inject constructor(
    private val getArtistByIdUseCase: GetArtistByIdUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ArtistProfileState())
    val state: StateFlow<ArtistProfileState> = _state.asStateFlow()

    fun loadArtist(artistId: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            when (val result = getArtistByIdUseCase(artistId)) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        artist = result.data,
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
                is Resource.Loading -> Unit
            }
        }
    }

    fun sendMessage(artistId: String, message: String) {
        // Stub for messaging functionality
        // In a real app, this would send to Firestore / Backend
        viewModelScope.launch {
            _state.value = _state.value.copy(messageSent = true)
        }
    }
    
    fun resetMessageStatus() {
        _state.value = _state.value.copy(messageSent = false)
    }
}
