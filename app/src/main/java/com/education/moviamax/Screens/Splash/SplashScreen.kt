package com.education.moviamax.Screens.Splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.education.moviamax.R
import com.education.moviamax.ui.theme.MoviamaxTheme

data class SplashUiState(
    val isLoading: Boolean = true,
    val navigateToWelcome: Boolean = false
)

sealed interface SplashUiEvent {
    object OnLoadFinished : SplashUiEvent
}

@Composable
fun SplashScreen(
    state: SplashUiState = SplashUiState(),
    onEvent: (SplashUiEvent) -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Moviamax Logo",
                modifier = Modifier.size(160.dp)
            )

            Spacer(modifier = Modifier.height(64.dp))

            if (state.isLoading) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(50.dp),
                    strokeWidth = 3.dp
                )
            }
        }
    }
}

@Preview(name = "Splash Screen", showBackground = true)
@Composable
fun SplashScreenPreview() {
    MoviamaxTheme {
        SplashScreen()
    }
}
