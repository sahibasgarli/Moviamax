package com.education.moviamax.Screens.FillProfile

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.education.moviamax.navigation.Route
import com.education.moviamax.stateEventControl.FillProfileEvent

fun NavGraphBuilder.fillProfileScreen(
    onBack: () -> Unit,
    onProfileCompleted: () -> Unit
) {
    composable(Route.FillProfile.route) {
        val viewModel: FillProfileViewModel = viewModel()
        val state by viewModel.state.collectAsState()

        FillProfileScreen(
            state = state,
            onEvent = { event ->
                when (event) {
                    FillProfileEvent.OnBackClicked -> onBack()
                    FillProfileEvent.OnContinueClicked,
                    FillProfileEvent.OnSkipClicked -> onProfileCompleted()
                    else -> viewModel.onEvent(event)
                }
            }
        )
    }
}
