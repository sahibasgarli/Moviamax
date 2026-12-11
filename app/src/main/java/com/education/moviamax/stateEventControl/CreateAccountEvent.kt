package com.education.moviamax.stateEventControl

sealed interface CreateAccountEvent {
    data class OnEmailChanged(val email: String) : CreateAccountEvent
    data class OnPasswordChanged(val password: String) : CreateAccountEvent
    object OnTogglePasswordVisibility : CreateAccountEvent
    object OnRememberMeToggled : CreateAccountEvent
    object OnSignUpClicked : CreateAccountEvent
    object OnSignInClicked : CreateAccountEvent
    object OnGoogleSignUpClicked : CreateAccountEvent
    object OnFacebookSignUpClicked : CreateAccountEvent
    object OnAppleSignUpClicked : CreateAccountEvent
    object OnBackClicked : CreateAccountEvent
}
