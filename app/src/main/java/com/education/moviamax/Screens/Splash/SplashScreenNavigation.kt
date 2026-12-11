package com.education.moviamax.Screens.Splash

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.education.moviamax.navigation.Route

fun NavGraphBuilder.splashScreen(
    onNavigateToWelcome: () -> Unit
) {
    composable(Route.Splash.route) {
        val viewModel: SplashViewModel = viewModel()
        val state by viewModel.state.collectAsState()

        LaunchedEffect(state.navigateToWelcome) {
            if (state.navigateToWelcome) {
                onNavigateToWelcome()
            }
        }

        SplashScreen(
            state = state,
            onEvent = viewModel::onEvent
        )
    }
}
