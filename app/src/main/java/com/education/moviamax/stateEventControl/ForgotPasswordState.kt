package com.education.moviamax.stateEventControl

data class ForgotPasswordState(
    val emailText: String = "",
    val phoneNumber: String = "+994 50 *** ** 88",
    val codeDigits: List<String> = listOf("", "", "", ""),
    val timerSeconds: Int = 53,
    val canResend: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isResetEmailSent: Boolean = false
)
