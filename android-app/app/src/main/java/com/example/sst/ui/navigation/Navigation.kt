package com.example.sst.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sst.ui.screens.HomeScreen
import com.example.sst.ui.screens.MapScreen

/**
 * Definición de las rutas de navegación de la aplicación
 */
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Map : Screen("map")
}

/**
 * Configuración principal de navegación de la aplicación
 *
 * Gestiona la navegación entre las pantallas Home y Map
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToMap = {
                    navController.navigate(Screen.Map.route)
                }
            )
        }

        composable(Screen.Map.route) {
            MapScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
