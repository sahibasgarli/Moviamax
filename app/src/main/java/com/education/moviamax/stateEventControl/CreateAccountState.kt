package com.education.moviamax.stateEventControl

data class CreateAccountState(
    val emailText: String = "",
    val passwordText: String = "",
    val isPasswordVisible: Boolean = false,
    val rememberMe: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSuccess: Boolean = false
)
