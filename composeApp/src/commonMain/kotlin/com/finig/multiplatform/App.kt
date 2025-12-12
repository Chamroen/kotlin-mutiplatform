package com.finig.multiplatform

import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.finig.designsystem.theme.FinigThemePreview
import com.finig.multiplatform.navigation.AppNavHost
import com.finig.multiplatform.ui.SplashVM
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App(
    loginViewModel: SplashVM = koinViewModel(),
    navController: NavHostController = rememberNavController()
) {
    FinigThemePreview {
        AppNavHost(navController)
    }
}