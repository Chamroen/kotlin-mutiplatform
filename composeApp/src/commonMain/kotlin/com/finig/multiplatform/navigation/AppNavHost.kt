package com.finig.multiplatform.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.finig.authentication.signin.navigation.SigInRoute
import com.finig.multiplatform.ui.SplashRoute
import com.finig.multiplatform.ui.splashScreen
import com.finig.navigation.appGraph

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = SplashRoute,
        modifier = modifier,
    ) {
        splashScreen(
            onNavigate = {
                navController.navigate(SigInRoute)
            }
        )

        appGraph(navController)
    }
}