package com.education.moviamax.Screens

sealed interface SplashEvent {
    data object OnLoadFinished : SplashEvent
}