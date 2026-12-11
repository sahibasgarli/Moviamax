package com.education.moviamax.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.education.moviamax.Screens.CreateAccount.createAccountScreen
import com.education.moviamax.Screens.CreatePassword.createPasswordScreen
import com.education.moviamax.Screens.FillProfile.fillProfileScreen
import com.education.moviamax.Screens.ForgotPassword.forgotPasswordScreen
import com.education.moviamax.Screens.Home.homeScreen
import com.education.moviamax.Screens.LetsYouIn.letsYouInScreen
import com.education.moviamax.Screens.Login.loginScreen
import com.education.moviamax.Screens.Splash.splashScreen
import com.education.moviamax.Screens.Welcome.welcomeScreen

fun NavHostController.safePopBackStack() {
    if (currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
        popBackStack()
    }
}

@Composable
fun AppGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Route.Splash.route,
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        splashScreen(
            onNavigateToWelcome = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.Welcome.route) {
                        popUpTo(Route.Splash.route) { inclusive = true }
                    }
                }
            }
        )

        welcomeScreen(
            onNavigateToLetsYouIn = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.LetsYouIn.route) {
                        popUpTo(Route.Welcome.route) { inclusive = true }
                    }
                }
            }
        )

        letsYouInScreen(
            onNavigateToLogin = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.Login.route)
                }
            },
            onNavigateToCreateAccount = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.CreateAccount.route)
                }
            },
            onBack = {
                navController.safePopBackStack()
            }
        )

        loginScreen(
            onBack = { navController.safePopBackStack() },
            onNavigateToForgotPassword = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.ForgotPassword.route)
                }
            },
            onNavigateToCreateAccount = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.CreateAccount.route)
                }
            },
            onNavigateToHome = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.Home.route) {
                        popUpTo(Route.Splash.route) { inclusive = true }
                    }
                }
            }
        )

        createAccountScreen(
            onBack = { navController.safePopBackStack() },
            onNavigateToCreatePassword = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.CreatePassword.route)
                }
            },
            onNavigateToLogin = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.Login.route)
                }
            }
        )

        createPasswordScreen(
            onBack = { navController.safePopBackStack() },
            onNavigateToFillProfile = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.FillProfile.route)
                }
            }
        )

        forgotPasswordScreen(
            onBack = { navController.safePopBackStack() },
            onNavigateToCreatePassword = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.CreatePassword.route)
                }
            }
        )

        fillProfileScreen(
            onBack = { navController.safePopBackStack() },
            onProfileCompleted = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.Home.route) {
                        popUpTo(Route.Splash.route) { inclusive = true }
                    }
                }
            }
        )

        homeScreen(
            onSignOut = {
                if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                    navController.navigate(Route.LetsYouIn.route) {
                        popUpTo(Route.Home.route) { inclusive = true }
                    }
                }
            }
        )
    }
}
