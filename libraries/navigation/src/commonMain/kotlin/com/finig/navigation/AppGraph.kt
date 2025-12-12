package com.finig.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import com.finig.authentication.signin.navigation.loginScreen
import com.finig.home.navigation.HomeRoute
import com.finig.home.navigation.homeScreen

fun NavGraphBuilder.appGraph(navController: NavHostController) {

    loginScreen(
        onNavigate = {
            navController.navigate(HomeRoute)
        }
    )

    homeScreen {
       // navController.navigate()
    }
}