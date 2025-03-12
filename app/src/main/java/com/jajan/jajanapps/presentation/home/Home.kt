package com.jajan.jajanapps.presentation.home

import android.net.Uri
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jajan.jajanapps.R
import com.jajan.jajanapps.presentation.account.AccountLayout
import com.jajan.jajanapps.presentation.camera.CameraScreenLayout
import com.jajan.jajanapps.presentation.login.LoginLayout
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.navitgation.NavigationHomeItem
import com.jajan.jajanapps.presentation.register.RegisterLayout
import com.jajan.jajanapps.presentation.store.CreateStoreLayout
import com.jajan.jajanapps.presentation.store.SuccessCreateStoreLayout
import com.jajan.jajanapps.ui.theme.Blue
import com.jajan.jajanapps.ui.theme.Gray

@Composable
fun HomeNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    var imageUri by remember { mutableStateOf<Uri?>(null)}
    Scaffold(
        bottomBar = {
            if(currentDestinationDoestNotRequireBottomNav(navController)) {
                BottomBar(navController)
            }
        },
        modifier = modifier
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = HomeScreenNavigation.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(HomeScreenNavigation.Home.route) {
                HomeScreen()
            }
            composable(HomeScreenNavigation.Favorite.route) {
                HomeScreen()
            }
            composable(HomeScreenNavigation.Account.route) {
                AccountLayout(navController = navController)
//                LoginLayout(navController = navController)
            }
            composable(HomeScreenNavigation.Login.route) {
                LoginLayout(navController = navController)
            }
            composable(HomeScreenNavigation.Register.route) {
                RegisterLayout(navController = navController)
            }
            composable(HomeScreenNavigation.CreateStore.route) {
                CreateStoreLayout(imageUri = imageUri, navController = navController)
            }
            composable(HomeScreenNavigation.Camera.route) {
                CameraScreenLayout { uri ->
                    imageUri = uri
                    navController.navigate(HomeScreenNavigation.CreateStore.route)
                }
            }
            composable(HomeScreenNavigation.SuccessCreateStore.route) {
                SuccessCreateStoreLayout(
                    navController = navController,
                )
            }
        }
    }
}

@Composable
fun HomeScreen() {
}

@Composable
private fun BottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier.shadow(
            elevation = 20.dp,
            spotColor = Color.Black,
            ambientColor = Color.Black
        ),
        containerColor = Color.White
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        val navigationItems = listOf(
            NavigationHomeItem(
                title = "Home",
                icon = R.drawable.home_bottom,
                screen = HomeScreenNavigation.Home
            ),
            NavigationHomeItem(
                title = "Favorite",
                icon = R.drawable.favorite_bottom,
                screen = HomeScreenNavigation.Favorite
            ),
            NavigationHomeItem(
                title = "Akun",
                icon = R.drawable.profile_bottom,
                screen = HomeScreenNavigation.Login
            )
        )
        navigationItems.map {
            NavigationBarItem(
                label = { Text(it.title) },
                selected = currentRoute == it.screen.route,
                onClick = {
                    navController.navigate(it.screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        restoreState = true
                        launchSingleTop = true
                    }
                }, icon = {
                    Icon(
                        painter = painterResource(id = it.icon),
                        contentDescription = it.title,
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Blue,
                    selectedTextColor = Blue,
                    unselectedIconColor = Gray,
                    unselectedTextColor = Gray,
                    indicatorColor = Color.White
                )
            )
        }
    }
}

fun currentDestinationDoestNotRequireBottomNav(navController: NavController): Boolean {
    val currentDestination = navController.currentBackStackEntry?.destination?.route
    return currentDestination != "camera"
}