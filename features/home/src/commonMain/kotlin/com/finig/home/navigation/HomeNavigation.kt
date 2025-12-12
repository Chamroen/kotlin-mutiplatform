package com.finig.home.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.finig.home.ui.HomeScreen
import kotlinx.serialization.Serializable
@Serializable
object HomeRoute

fun NavController.navigateToHome(navOptions: NavOptions) = navigate(route = HomeRoute, navOptions)

fun NavGraphBuilder.homeScreen(
    onNavigate: (Any) -> Unit,
) {
    composable<HomeRoute> {
        HomeScreen(onNavigate)
    }
}
