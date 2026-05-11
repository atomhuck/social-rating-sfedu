package com.example.socialratingsfedu.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.socialratingsfedu.ui.screens.*
import com.example.socialratingsfedu.viewmodel.AuthViewModel
import com.example.socialratingsfedu.viewmodel.MainViewModel

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Profile : Screen("profile", "Профиль", Icons.Filled.Person)
    object PromoCode : Screen("promo", "Промокод", Icons.Filled.ConfirmationNumber)
    object Leaderboard : Screen("leaderboard", "Топ", Icons.Filled.Leaderboard)
}

@Composable
fun MainNavigation() {
    val navController = rememberNavController()
    var isLoggedIn by remember { mutableStateOf(false) }
    
    val authViewModel: AuthViewModel = viewModel()
    val mainViewModel: MainViewModel = viewModel()

    if (!isLoggedIn) {
        LoginScreen(
            viewModel = authViewModel,
            onLoginSuccess = { isLoggedIn = true }
        )
    } else {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route

                    val items = listOf(
                        Screen.Profile,
                        Screen.PromoCode,
                        Screen.Leaderboard
                    )

                    items.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Screen.Profile.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Screen.Profile.route) { ProfileScreen(mainViewModel) }
                composable(Screen.PromoCode.route) { PromoCodeScreen(mainViewModel) }
                composable(Screen.Leaderboard.route) { LeaderboardScreen(mainViewModel) }
            }
        }
    }
}
