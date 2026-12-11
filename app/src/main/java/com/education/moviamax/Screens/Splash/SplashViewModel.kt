package com.education.moviamax.Screens.Splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {

    private val _state = MutableStateFlow(SplashUiState())
    val state = _state.asStateFlow()

    init {
        startSplashTimer()
    }

    private fun startSplashTimer() {
        viewModelScope.launch {
            delay(3000)

            _state.update {
                it.copy(
                    isLoading = false,
                    navigateToWelcome = true
                )
            }
        }
    }

    fun onEvent(event: SplashUiEvent) {
        when (event) {
            SplashUiEvent.OnLoadFinished -> {
                _state.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }
}
