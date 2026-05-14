package com.example.togalugombe.presentation.puppetscan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.togalugombe.domain.model.Puppet
import com.example.togalugombe.domain.usecase.GetPuppetByIdUseCase
import com.example.togalugombe.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PuppetDetailState(
    val puppet: Puppet? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class PuppetDetailViewModel @Inject constructor(
    private val getPuppetByIdUseCase: GetPuppetByIdUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PuppetDetailState())
    val state: StateFlow<PuppetDetailState> = _state.asStateFlow()

    fun loadPuppet(puppetId: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            when (val result = getPuppetByIdUseCase(puppetId)) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        puppet = result.data,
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
}
