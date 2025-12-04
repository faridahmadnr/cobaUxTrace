package com.example.uxtrace

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.uxtrace.login.SplashScreen
import com.example.uxtrace.dashboard.DashboardScreen
import com.example.uxtrace.dashboard.DashboardViewModel

// biar rapih, navigasinya semua di sini aja yaaa... jangan lupa daftarin routes nyaa !!

object ROUTES{
    const val SPLASH = "splash_route"
    const val LOGIN = "login_route"
    const val DASHBOARD = "dashboard_route"
}

@Composable
fun MainAppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ROUTES.SPLASH
    ) {
        composable(ROUTES.SPLASH) {
            SplashScreen(
                onTimeout = {
                    navController.navigate(ROUTES.LOGIN) {
                        popUpTo(ROUTES.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(ROUTES.LOGIN) {
            LoginScreen(
                viewModel = viewModel(),
                onLoginSuccess = {
                    navController.navigate(ROUTES.DASHBOARD) {
                        popUpTo(ROUTES.LOGIN) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(ROUTES.DASHBOARD) {
            DashboardScreen(
                viewModel = viewModel<DashboardViewModel>(),
                onGraphClick = { graphData ->
                    // Handle graph click if needed
                },
                onMenuClick = { menuItem ->
                    // Handle menu click if needed
                }
            )
        }
    }
}
