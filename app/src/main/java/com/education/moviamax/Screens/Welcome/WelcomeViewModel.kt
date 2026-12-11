package com.education.moviamax.Screens.Welcome

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class WelcomeViewModel : ViewModel() {
    private val _state = MutableStateFlow(WelcomeUiState())
    val state = _state.asStateFlow()

    fun onEvent(event: WelcomeUiEvent) {
        when (event) {
            WelcomeUiEvent.OnGetStartedClicked -> {}
        }
    }
}
