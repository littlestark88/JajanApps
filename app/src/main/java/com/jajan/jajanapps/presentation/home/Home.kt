package com.jajan.jajanapps.presentation.home

import android.net.Uri
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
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

//@Composable
//fun HomeNavigation(
//    modifier: Modifier = Modifier,
//    navController: NavHostController = rememberNavController(),
//) {
//    var imageUri by remember { mutableStateOf<Uri?>(null)}
//    val context = LocalContext.current
//    Scaffold(
//        bottomBar = {
//            if(currentDestinationDoestNotRequireBottomNav(navController)) {
//                BottomBar(navController)
//            }
//        },
//        modifier = modifier,
//        contentWindowInsets = ScaffoldDefaults.contentWindowInsets
//    ) { innerPadding ->
//        NavHost(
//            navController = navController,
//            startDestination = HomeScreenNavigation.Home.route,
//            modifier = Modifier
//                .padding(innerPadding)
//                .consumeWindowInsets(innerPadding)
////                .fillMaxSize()
//        ) {
//            composable(HomeScreenNavigation.Home.route) {
//
//            }
//
//        }
//    }
//}

@Composable
fun HomeScreen() {
}



fun currentDestinationDoestNotRequireBottomNav(navController: NavController): Boolean {
    val currentDestination = navController.currentBackStackEntry?.destination?.route
    return currentDestination != "camera"
}