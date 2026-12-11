package com.education.moviamax.Screens.CreateAccount

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.education.moviamax.navigation.Route
import com.education.moviamax.stateEventControl.CreateAccountEvent

fun NavGraphBuilder.createAccountScreen(
    onBack: () -> Unit,
    onNavigateToCreatePassword: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    composable(Route.CreateAccount.route) {
        val viewModel: CreateAccountViewModel = viewModel()
        val state by viewModel.state.collectAsState()

        LaunchedEffect(state.isSuccess) {
            if (state.isSuccess) {
                onNavigateToCreatePassword()
            }
        }

        CreateAccountScreen(
            state = state,
            onEvent = { event ->
                when (event) {
                    CreateAccountEvent.OnBackClicked -> onBack()
                    CreateAccountEvent.OnSignInClicked -> onNavigateToLogin()
                    else -> viewModel.onEvent(event)
                }
            }
        )
    }
}
