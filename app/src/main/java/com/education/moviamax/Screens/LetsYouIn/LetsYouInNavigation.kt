package com.education.moviamax.Screens.LetsYouIn

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.education.moviamax.navigation.Route
import com.education.moviamax.stateEventControl.LetsYouInEvent

fun NavGraphBuilder.letsYouInScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToCreateAccount: () -> Unit,
    onBack: () -> Unit
) {
    composable(Route.LetsYouIn.route) {
        val viewModel: LetsYouInViewModel = viewModel()
        val state by viewModel.state.collectAsState()

        LetsYouInScreen(
            state = state,
            onEvent = { event ->
                when (event) {
                    LetsYouInEvent.OnPasswordSignInClicked -> onNavigateToLogin()
                    LetsYouInEvent.OnSignUpClicked -> onNavigateToCreateAccount()
                    LetsYouInEvent.OnBackClicked -> onBack()
                    else -> viewModel.onEvent(event)
                }
            }
        )
    }
}
