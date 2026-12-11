package com.education.moviamax.Screens.Welcome

sealed interface WelcomeEvent {
    data object OnGetStartedClicked : WelcomeEvent
}