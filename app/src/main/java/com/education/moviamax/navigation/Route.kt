package com.education.moviamax.navigation

sealed class Route(val route: String) {
    data object Splash : Route("splash")
    data object Welcome : Route("welcome")
    data object LetsYouIn : Route("lets_you_in")
    data object Login : Route("login")
    data object CreateAccount : Route("create_account")
    data object CreatePassword : Route("create_password")
    data object ForgotPassword : Route("forgot_password")
    data object FillProfile : Route("fill_profile")
    data object Home : Route("home")
}
