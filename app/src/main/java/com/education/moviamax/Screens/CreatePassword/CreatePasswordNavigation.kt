package com.education.moviamax.Screens.CreatePassword

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.education.moviamax.navigation.Route
import com.education.moviamax.stateEventControl.CreatePasswordEvent

fun NavGraphBuilder.createPasswordScreen(
    onBack: () -> Unit,
    onNavigateToFillProfile: () -> Unit
) {
    composable(Route.CreatePassword.route) {
        val viewModel: CreatePasswordViewModel = viewModel()
        val state by viewModel.state.collectAsState()

        LaunchedEffect(state.isSuccess) {
            if (state.isSuccess) {
                onNavigateToFillProfile()
            }
        }

        CreatePasswordScreen(
            state = state,
            onEvent = { event ->
                when (event) {
                    CreatePasswordEvent.OnBackClicked -> onBack()
                    else -> viewModel.onEvent(event)
                }
            }
        )
    }
}
