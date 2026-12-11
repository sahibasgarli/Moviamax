package com.education.moviamax.Screens.Home

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.education.moviamax.navigation.Route

fun NavGraphBuilder.homeScreen(
    onSignOut: () -> Unit
) {
    composable(Route.Home.route) {
        HomeScreen(
            onSignOut = onSignOut
        )
    }
}
