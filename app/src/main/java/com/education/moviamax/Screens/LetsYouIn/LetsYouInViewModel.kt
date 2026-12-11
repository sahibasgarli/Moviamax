package com.education.moviamax.Screens.LetsYouIn

import androidx.lifecycle.ViewModel
import com.education.moviamax.stateEventControl.LetsYouInEvent
import com.education.moviamax.stateEventControl.LetsYouInState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class LetsYouInViewModel : ViewModel() {
    private val _state = MutableStateFlow(LetsYouInState())
    val state = _state.asStateFlow()

    fun onEvent(event: LetsYouInEvent) {
        when (event) {
            else -> {}
        }
    }
}
