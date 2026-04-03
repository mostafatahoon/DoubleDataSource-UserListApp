package com.example.usercatsapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.usercatsapp.presentation.listscreen.ListScreen
import com.example.usercatsapp.presentation.loginscreen.LoginScreen

@Composable
fun NavGraph( navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = LoginRoute
    ) {
        composable<LoginRoute> {
            LoginScreen(
                onLoginClick = { username ->
                    navController.navigate(ListRoute(username))
                }
            )
        }


        composable<ListRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<ListRoute>()
            ListScreen(username = args.username)
        }
    }
}

