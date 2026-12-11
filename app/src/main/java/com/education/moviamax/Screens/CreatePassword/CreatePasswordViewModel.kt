package com.education.moviamax.Screens.CreatePassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.education.moviamax.data.AuthRepository
import com.education.moviamax.stateEventControl.CreatePasswordEvent
import com.education.moviamax.stateEventControl.CreatePasswordState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreatePasswordViewModel(
    private val authRepository: AuthRepository = AuthRepository()
) : ViewModel() {
    private val _state = MutableStateFlow(CreatePasswordState())
    val state = _state.asStateFlow()

    fun onEvent(event: CreatePasswordEvent) {
        when (event) {
            is CreatePasswordEvent.OnNewPasswordChanged -> _state.update { it.copy(newPasswordText = event.password, errorMessage = null) }
            is CreatePasswordEvent.OnConfirmPasswordChanged -> _state.update { it.copy(confirmPasswordText = event.password, errorMessage = null) }
            CreatePasswordEvent.OnToggleNewPasswordVisibility -> _state.update { it.copy(isNewPasswordVisible = !it.isNewPasswordVisible) }
            CreatePasswordEvent.OnToggleConfirmPasswordVisibility -> _state.update { it.copy(isConfirmPasswordVisible = !it.isConfirmPasswordVisible) }
            CreatePasswordEvent.OnRememberMeToggled -> _state.update { it.copy(rememberMe = !it.rememberMe) }
            CreatePasswordEvent.OnContinueClicked -> performPasswordCreation()
            else -> {}
        }
    }

    private fun performPasswordCreation() {
        val newPswd = _state.value.newPasswordText.trim()
        val confirmPswd = _state.value.confirmPasswordText.trim()

        if (newPswd.isBlank() || confirmPswd.isBlank()) {
            _state.update { it.copy(errorMessage = "Passwords cannot be empty!") }
            return
        }

        if (newPswd != confirmPswd) {
            _state.update { it.copy(errorMessage = "Passwords do not match!") }
            return
        }

        _state.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = false, isSuccess = true) }
        }
    }
}
