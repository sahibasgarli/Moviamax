package com.education.moviamax.Screens.Login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.education.moviamax.data.AuthRepository
import com.education.moviamax.data.AuthResult
import com.education.moviamax.stateEventControl.LoginEvent
import com.education.moviamax.stateEventControl.LoginState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authRepository: AuthRepository = AuthRepository()
) : ViewModel() {
    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.OnEmailChanged -> _state.update { it.copy(emailText = event.email, errorMessage = null) }
            is LoginEvent.OnPasswordChanged -> _state.update { it.copy(passwordText = event.password, errorMessage = null) }
            LoginEvent.OnTogglePasswordVisibility -> _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            LoginEvent.OnRememberMeToggled -> _state.update { it.copy(rememberMe = !it.rememberMe) }
            LoginEvent.OnSignInClicked -> performSignIn()
            else -> {}
        }
    }

    private fun performSignIn() {
        val email = _state.value.emailText.trim()
        val password = _state.value.passwordText.trim()

        if (email.isBlank() || password.isBlank()) {
            _state.update { it.copy(errorMessage = "Email and Password cannot be empty!") }
            return
        }

        _state.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            when (val result = authRepository.signInWithEmail(email, password)) {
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
