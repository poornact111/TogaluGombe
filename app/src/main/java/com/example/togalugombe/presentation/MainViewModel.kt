package com.example.togalugombe.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.togalugombe.data.local.prefs.LanguagePreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val languagePreferences: LanguagePreferences
) : ViewModel() {

    val isKannada: StateFlow<Boolean> = languagePreferences.isKannada.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = false
    )

    fun toggleLanguage() {
        viewModelScope.launch {
            languagePreferences.setKannada(!isKannada.value)
        }
    }
}
