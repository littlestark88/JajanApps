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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.jajan.jajanapps.R
import com.jajan.jajanapps.presentation.account.AccountLayout
import com.jajan.jajanapps.presentation.camera.CameraScreenLayout
import com.jajan.jajanapps.presentation.login.LoginLayout
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.navitgation.NavigationHomeItem
import com.jajan.jajanapps.presentation.register.RegisterLayout
import com.jajan.jajanapps.presentation.store.createstore.CreateStoreLayout
import com.jajan.jajanapps.presentation.store.SuccessCreateStoreLayout
import com.jajan.jajanapps.presentation.store.registerstore.CameraRegisterStore
import com.jajan.jajanapps.presentation.store.registerstore.ImageViewerScreen
import com.jajan.jajanapps.presentation.store.registerstore.RegisterStoreLayout
import com.jajan.jajanapps.ui.theme.Blue
import com.jajan.jajanapps.ui.theme.Gray
import com.jajan.jajanapps.utils.camera.saveBitmapToCache
import com.jajan.jajanapps.utils.preferences.ResponsePreferences
import androidx.core.net.toUri
import com.jajan.jajanapps.presentation.camera.CameraScreen
import com.jajan.jajanapps.presentation.product.createproduct.CreateProductLayout
import com.jajan.jajanapps.presentation.store.managestore.ManageStoreLayout
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@Composable
fun HomeNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    var imageUri by remember { mutableStateOf<Uri?>(null)}
    val context = LocalContext.current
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
            }
            composable(HomeScreenNavigation.Login.route) {
                LoginLayout(navController = navController)
            }
            composable(HomeScreenNavigation.Register.route) {
                RegisterLayout(navController = navController)
            }
            composable(route = HomeScreenNavigation.CreateStore.route,
                arguments = listOf(navArgument("imageUri") { type = NavType.StringType; nullable = true } )
            ) {
                val imageUri = it.arguments?.getString("imageUri") ?: ""
                imageUri.let {
                    URLDecoder.decode(it, StandardCharsets.UTF_8.toString()).toUri()
                }
                CreateStoreLayout(imageUri = imageUri.toUri(), navController = navController)
            }
            composable(
                route = HomeScreenNavigation.Camera.route
            ) {
                CameraScreenLayout { uri ->
                    val imageUri = saveBitmapToCache(context, uri)
//                    navController.navigate(HomeScreenNavigation.CreateStore.createRouteImageBitmap(uri))
                }
            }
            composable(HomeScreenNavigation.SuccessCreateStore.route) {
                SuccessCreateStoreLayout(
                    navController = navController,
                )
            }
            composable(HomeScreenNavigation.RegisterStore.route) {
                RegisterStoreLayout(
                    navController = navController
                )
            }
            composable(HomeScreenNavigation.CameraRegisterStore.route) {
                CameraRegisterStore(
                    navController = navController,
                    imageBitmap = {
                        val imageUri = saveBitmapToCache(context, it)
                        navController.navigate(HomeScreenNavigation.PreviewCameraRegisterStore.createRouteImageBitmap(imageUri))
                    }
                )
            }
            composable(
                route = HomeScreenNavigation.PreviewCameraRegisterStore.route,
                arguments =listOf(navArgument("imageUri") { type = NavType.StringType; nullable = true } )
            ) {
                val imageUri = it.arguments?.getString("imageUri")
                imageUri?.let {
                    URLDecoder.decode(it, StandardCharsets.UTF_8.toString()).toUri()
                }
                ImageViewerScreen(
                    imageUri = imageUri?.toUri(),
                    navController = navController,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
            composable(HomeScreenNavigation.CameraScreen.route) {
                CameraScreen(
                    navController = navController
                )
            }
            composable(HomeScreenNavigation.ManageStore.route) {
                ManageStoreLayout(
                    navController = navController
                )
            }
            composable(HomeScreenNavigation.CreateProduct.route) {
                CreateProductLayout(
                    navController = navController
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

fun currentDestinationDoestNotRequireBottomNav(navController: NavController): Boolean {
    val currentDestination = navController.currentBackStackEntry?.destination?.route
    return currentDestination != "camera"
}