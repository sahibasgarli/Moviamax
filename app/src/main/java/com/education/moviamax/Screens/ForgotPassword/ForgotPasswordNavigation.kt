package com.education.moviamax.Screens.ForgotPassword

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.education.moviamax.navigation.Route
import com.education.moviamax.stateEventControl.ForgotPasswordEvent

fun NavGraphBuilder.forgotPasswordScreen(
    onBack: () -> Unit,
    onNavigateToCreatePassword: () -> Unit
) {
    composable(Route.ForgotPassword.route) {
        val viewModel: ForgotPasswordViewModel = viewModel()
        val state by viewModel.state.collectAsState()

        ForgotPasswordScreen(
            state = state,
            onEvent = { event ->
                when (event) {
                    ForgotPasswordEvent.OnBackClicked -> onBack()
                    ForgotPasswordEvent.OnVerifyClicked -> onNavigateToCreatePassword()
                    else -> viewModel.onEvent(event)
                }
            }
        )
    }
}
