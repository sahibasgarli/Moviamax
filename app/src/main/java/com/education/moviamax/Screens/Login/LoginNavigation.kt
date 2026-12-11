package com.education.moviamax.Screens.Login

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.education.moviamax.navigation.Route
import com.education.moviamax.stateEventControl.LoginEvent

fun NavGraphBuilder.loginScreen(
    onBack: () -> Unit,
    onNavigateToForgotPassword: () -> Unit,
    onNavigateToCreateAccount: () -> Unit,
    onNavigateToHome: () -> Unit
) {
    composable(Route.Login.route) {
        val viewModel: LoginViewModel = viewModel()
        val state by viewModel.state.collectAsState()

        LaunchedEffect(state.isSuccess) {
            if (state.isSuccess) {
                onNavigateToHome()
            }
        }

        LoginScreen(
            state = state,
            onEvent = { event ->
                when (event) {
                    LoginEvent.OnBackClicked -> onBack()
                    LoginEvent.OnForgotPasswordClicked -> onNavigateToForgotPassword()
                    LoginEvent.OnSignUpClicked -> onNavigateToCreateAccount()
                    else -> viewModel.onEvent(event)
                }
            }
        )
    }
}
