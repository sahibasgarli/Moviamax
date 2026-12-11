package com.education.moviamax.stateEventControl

data class CreatePasswordState(
    val newPasswordText: String = "",
    val confirmPasswordText: String = "",
    val isNewPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false,
    val rememberMe: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSuccess: Boolean = false
)
