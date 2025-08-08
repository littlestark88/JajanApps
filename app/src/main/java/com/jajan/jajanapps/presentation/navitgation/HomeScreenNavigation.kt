package com.jajan.jajanapps.presentation.navitgation

import android.net.Uri
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

sealed class HomeScreenNavigation(val route: String) {
    data object Home: HomeScreenNavigation("home")
    data object Favorite: HomeScreenNavigation("favorite")
    data object Account: HomeScreenNavigation("account")
    data object Login: HomeScreenNavigation("login")
    data object OnBoarding: HomeScreenNavigation("onboarding")
    data object Register: HomeScreenNavigation("register")
    data object CreateStore: HomeScreenNavigation("create_store/{imageUri}") {
        fun createRouteImageBitmap(imageUri: Uri?): String {
            val encodeUri = URLEncoder.encode(imageUri.toString(), StandardCharsets.UTF_8.toString())
            return "create_store/$encodeUri"
        }
    }
    data object Camera: HomeScreenNavigation("camera")
    data object SuccessCreateStore: HomeScreenNavigation("success_create_store")
    data object RegisterStore: HomeScreenNavigation("register_store")
    data object CameraRegisterStore: HomeScreenNavigation("camera_register_store")
    data object PreviewCameraRegisterStore: HomeScreenNavigation("preview_camera_register_store/{imageUri}") {
        fun createRouteImageBitmap(imageUri: Uri?): String {
            val encodeUri = URLEncoder.encode(imageUri.toString(), StandardCharsets.UTF_8.toString())
            return "preview_camera_register_store/$encodeUri"
        }
    }
    data object CameraScreen: HomeScreenNavigation("camera_screen")
    data object ManageStore: HomeScreenNavigation("manage_store")
    data object CreateProduct: HomeScreenNavigation("create_product")
}