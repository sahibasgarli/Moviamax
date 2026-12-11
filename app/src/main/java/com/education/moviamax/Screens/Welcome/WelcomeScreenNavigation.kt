package com.education.moviamax.Screens.Welcome

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.education.moviamax.navigation.Route

fun NavGraphBuilder.welcomeScreen(
    onNavigateToLetsYouIn: () -> Unit
) {
    composable(Route.Welcome.route) {
        val viewModel: WelcomeViewModel = viewModel()
        val state by viewModel.state.collectAsState()

        WelcomeScreen(
            state = state,
            onEvent = { event ->
                when (event) {
                    WelcomeUiEvent.OnGetStartedClicked -> onNavigateToLetsYouIn()
                    else -> viewModel.onEvent(event)
                }
            }
        )
    }
}
