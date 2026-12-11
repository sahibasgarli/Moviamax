package com.education.moviamax.Screens.CreateAccount

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.education.moviamax.data.AuthRepository
import com.education.moviamax.data.AuthResult
import com.education.moviamax.stateEventControl.CreateAccountEvent
import com.education.moviamax.stateEventControl.CreateAccountState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateAccountViewModel(
    private val authRepository: AuthRepository = AuthRepository()
) : ViewModel() {
    private val _state = MutableStateFlow(CreateAccountState())
    val state = _state.asStateFlow()

    fun onEvent(event: CreateAccountEvent) {
        when (event) {
            is CreateAccountEvent.OnEmailChanged -> _state.update { it.copy(emailText = event.email, errorMessage = null) }
            is CreateAccountEvent.OnPasswordChanged -> _state.update { it.copy(passwordText = event.password, errorMessage = null) }
            CreateAccountEvent.OnTogglePasswordVisibility -> _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            CreateAccountEvent.OnRememberMeToggled -> _state.update { it.copy(rememberMe = !it.rememberMe) }
            CreateAccountEvent.OnSignUpClicked -> performSignUp()
            else -> {}
        }
    }

    private fun performSignUp() {
        val email = _state.value.emailText.trim()
        val password = _state.value.passwordText.trim()

        if (email.isBlank() || password.isBlank()) {
            _state.update { it.copy(errorMessage = "Email and Password cannot be empty!") }
            return
        }

        _state.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            when (val result = authRepository.createUserWithEmail(email, password)) {
                is AuthResult.Success -> {
                    _state.update { it.copy(isLoading = false, isSuccess = true) }
                }
                is AuthResult.Error -> {
                    _state.update { it.copy(isLoading = false, errorMessage = result.message) }
                }
            }
        }
    }
}
