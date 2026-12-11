package com.education.moviamax.Screens.ForgotPassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.education.moviamax.data.AuthRepository
import com.education.moviamax.data.AuthResult
import com.education.moviamax.stateEventControl.ForgotPasswordEvent
import com.education.moviamax.stateEventControl.ForgotPasswordState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ForgotPasswordViewModel(
    private val authRepository: AuthRepository = AuthRepository()
) : ViewModel() {
    private val _state = MutableStateFlow(ForgotPasswordState())
    val state = _state.asStateFlow()

    fun onEvent(event: ForgotPasswordEvent) {
        when (event) {
            is ForgotPasswordEvent.OnDigitEntered -> {
                val updated = _state.value.codeDigits.toMutableList()
                if (event.index in updated.indices) {
                    updated[event.index] = event.digit
                    _state.update { it.copy(codeDigits = updated, errorMessage = null) }
                }
            }
            ForgotPasswordEvent.OnResendCodeClicked -> {
                _state.update { it.copy(timerSeconds = 60, canResend = false) }
            }
            else -> {}
        }
    }

    fun sendResetEmail(email: String) {
        if (email.isBlank()) return
        _state.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            when (val result = authRepository.sendPasswordResetEmail(email)) {
                is AuthResult.Success -> {
                    _state.update { it.copy(isLoading = false, isResetEmailSent = true) }
                }
                is AuthResult.Error -> {
                    _state.update { it.copy(isLoading = false, errorMessage = result.message) }
                }
            }
        }
    }
}
