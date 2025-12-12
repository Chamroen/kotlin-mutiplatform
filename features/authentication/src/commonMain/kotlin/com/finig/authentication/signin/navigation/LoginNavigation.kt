package com.finig.authentication.signin.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.finig.authentication.signin.event.NavigationPostEvent
import com.finig.authentication.signin.ui.SigInScreen
import kotlinx.serialization.Serializable
@Serializable
object SigInRoute

fun NavController.navigateToSigIn(navOptions: NavOptions) = navigate(route = SigInRoute, navOptions)

fun NavGraphBuilder.loginScreen(
    onNavigate: (NavigationPostEvent) -> Unit,
) {
    composable<SigInRoute> {
        SigInScreen(onNavigate)
    }
}
