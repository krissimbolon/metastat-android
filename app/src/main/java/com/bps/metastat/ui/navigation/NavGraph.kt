package com.bps.metastat.ui.navigation

import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.bps.metastat.data.local.TokenManager
import com.bps.metastat.ui.detail.DetailScreen
import com.bps.metastat.ui.home.HomeScreen
import com.bps.metastat.ui.login.LoginScreen
import com.bps.metastat.ui.profile.ProfileScreen
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

@Composable
fun NavGraph(
    navController: NavHostController,
    tokenManager: TokenManager
) {
    // Check if user is logged in
    val isLoggedIn = remember {
        runBlocking {
            !tokenManager.getToken().first().isNullOrBlank()
        }
    }
    
    val startDestination = if (isLoggedIn) Screens.Home.route else Screens.Login.route
    
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(route = Screens.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screens.Home.route) {
                        popUpTo(Screens.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(route = Screens.Home.route) {
            HomeScreen(navController = navController)
        }
        
        composable(
            route = Screens.Detail.route,
            arguments = listOf(
                navArgument("activityId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val activityId = backStackEntry.arguments?.getLong("activityId") ?: 0L
            DetailScreen(
                activityId = activityId,
                navController = navController
            )
        }
        
        composable(route = Screens.Profile.route) {
            ProfileScreen(
                navController = navController,
                onLogout = {
                    navController.navigate(Screens.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
