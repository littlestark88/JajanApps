package com.jajan.jajanapps.presentation.navitgation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jajan.jajanapps.presentation.main.AppNavHost

@Composable
fun NavigationLayout() {
    val navController: NavHostController = rememberNavController()
    val screenWithBottomNav = listOf(
        HomeScreenNavigation.Home.route,
        HomeScreenNavigation.Favorite.route,
        HomeScreenNavigation.Account.route
    )
    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route
            if (currentRoute in screenWithBottomNav) {
                BottomBar(navController)
            }
        }
    ) { innerPadding ->
        AppNavHost(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}