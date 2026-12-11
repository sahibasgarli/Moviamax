package com.education.moviamax.stateEventControl

sealed interface LetsYouInEvent {
    object OnGoogleSignInClicked : LetsYouInEvent
    object OnFacebookSignInClicked : LetsYouInEvent
    object OnAppleSignInClicked : LetsYouInEvent
    object OnPasswordSignInClicked : LetsYouInEvent
    object OnSignUpClicked : LetsYouInEvent
    object OnBackClicked : LetsYouInEvent
}
