package com.jajan.jajanapps.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jajan.jajanapps.presentation.home.HomeNavigation
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.onboarding.OnBoarding
import com.jajan.jajanapps.presentation.register.RegisterLayout
import com.jajan.jajanapps.ui.theme.JajanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        setContent {
            JajanTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavigationLayout()
                }
            }
        }
    }
}

@Composable
fun NavigationLayout() {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeScreenNavigation.OnBoarding.route
    ) {
        composable(HomeScreenNavigation.OnBoarding.route) {
            OnBoarding(navController = navController)
        }
        composable(HomeScreenNavigation.Home.route) {
            HomeNavigation()
        }
        composable(HomeScreenNavigation.Register.route) {
            RegisterLayout(navController = navController)
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JajanTheme {
        NavigationLayout()
    }
}