package com.education.moviamax.stateEventControl

sealed interface ForgotPasswordEvent {
    data class OnDigitEntered(val index: Int, val digit: String) : ForgotPasswordEvent
    object OnResendCodeClicked : ForgotPasswordEvent
    object OnVerifyClicked : ForgotPasswordEvent
    object OnBackClicked : ForgotPasswordEvent
}
