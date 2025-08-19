package com.jajan.jajanapps.presentation.navitgation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.jajan.jajanapps.R
import com.jajan.jajanapps.ui.theme.Blue
import com.jajan.jajanapps.ui.theme.Gray
import com.jajan.jajanapps.utils.preferences.ResponsePreferences

@Composable
fun BottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val responsePreferences = ResponsePreferences(context)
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
            val isAccount = it.screen.route == HomeScreenNavigation.Login.route
            val selected = if (isAccount) {
                currentRoute == HomeScreenNavigation.Login.route || currentRoute == HomeScreenNavigation.Account.route
            } else {
                currentRoute == it.screen.route
            }
            NavigationBarItem(
                label = { Text(it.title) },
                selected = selected,
                onClick = {
                    if (isAccount) {
                        if (responsePreferences.getToken() != "") {
                            navController.navigate(HomeScreenNavigation.Account.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                restoreState = true
                                launchSingleTop = true
                            }
                        } else {
                            navController.navigate(HomeScreenNavigation.Login.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                restoreState = true
                                launchSingleTop = true
                            }
                        }
                    } else {
                        navController.navigate(it.screen.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            restoreState = true
                            launchSingleTop = true
                        }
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