package com.jajan.jajanapps.presentation.main

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.jajan.jajanapps.presentation.account.AccountLayout
import com.jajan.jajanapps.presentation.camera.CameraScreen
import com.jajan.jajanapps.presentation.camera.CameraScreenLayout
import com.jajan.jajanapps.presentation.home.HomeScreen
import com.jajan.jajanapps.presentation.login.LoginLayout
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.onboarding.OnBoarding
import com.jajan.jajanapps.presentation.product.createproduct.CreateProductLayout
import com.jajan.jajanapps.presentation.register.RegisterLayout
import com.jajan.jajanapps.presentation.store.SuccessCreateStoreLayout
import com.jajan.jajanapps.presentation.store.createstore.CreateStoreLayout
import com.jajan.jajanapps.presentation.store.managestore.ManageStoreLayout
import com.jajan.jajanapps.presentation.store.registerstore.CameraRegisterStore
import com.jajan.jajanapps.presentation.store.registerstore.ImageViewerScreen
import com.jajan.jajanapps.presentation.store.registerstore.RegisterStoreLayout
import com.jajan.jajanapps.utils.camera.saveBitmapToCache
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    NavHost(
        navController = navController,
        startDestination = HomeScreenNavigation.OnBoarding.route,
        modifier = modifier
    ) {
        composable(HomeScreenNavigation.OnBoarding.route) {
            OnBoarding(navController = navController)
        }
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
//                innerPaddingValues = innerPadding
            )
        }
        composable(HomeScreenNavigation.CreateProduct.route) {
            CreateProductLayout(
                navController = navController
            )
        }
    }
}