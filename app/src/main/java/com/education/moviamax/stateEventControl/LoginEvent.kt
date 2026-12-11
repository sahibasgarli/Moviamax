package com.education.moviamax.stateEventControl

sealed interface LoginEvent {
    data class OnEmailChanged(val email: String) : LoginEvent
    data class OnPasswordChanged(val password: String) : LoginEvent
    object OnTogglePasswordVisibility : LoginEvent
    object OnRememberMeToggled : LoginEvent
    object OnSignInClicked : LoginEvent
    object OnForgotPasswordClicked : LoginEvent
    object OnGoogleSignInClicked : LoginEvent
    object OnFacebookSignInClicked : LoginEvent
    object OnAppleSignInClicked : LoginEvent
    object OnSignUpClicked : LoginEvent
    object OnBackClicked : LoginEvent
}
