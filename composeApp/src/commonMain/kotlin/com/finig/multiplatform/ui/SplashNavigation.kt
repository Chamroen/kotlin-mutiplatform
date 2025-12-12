package com.finig.multiplatform.ui

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
@Serializable
object SplashRoute

fun NavController.navigateToSplash(navOptions: NavOptions) = navigate(route = SplashRoute, navOptions)

fun NavGraphBuilder.splashScreen(
    onNavigate: () -> Unit,
) {
    composable<SplashRoute> {
        SplashScreen(onNavigate = onNavigate)
    }
}
