package com.education.moviamax.stateEventControl

sealed interface CreatePasswordEvent {
    data class OnNewPasswordChanged(val password: String) : CreatePasswordEvent
    data class OnConfirmPasswordChanged(val password: String) : CreatePasswordEvent
    object OnToggleNewPasswordVisibility : CreatePasswordEvent
    object OnToggleConfirmPasswordVisibility : CreatePasswordEvent
    object OnRememberMeToggled : CreatePasswordEvent
    object OnContinueClicked : CreatePasswordEvent
    object OnBackClicked : CreatePasswordEvent
}
