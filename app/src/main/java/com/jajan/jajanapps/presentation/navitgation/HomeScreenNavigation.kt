package com.jajan.jajanapps.presentation.navitgation

sealed class HomeScreenNavigation(val route: String) {
    data object Home: HomeScreenNavigation("home")
    data object Favorite: HomeScreenNavigation("favorite")
    data object Account: HomeScreenNavigation("account")
    data object Login: HomeScreenNavigation("login")
    data object OnBoarding: HomeScreenNavigation("onboarding")
    data object Register: HomeScreenNavigation("register")
    data object CreateStore: HomeScreenNavigation("create_store")
    data object Camera: HomeScreenNavigation("camera")
    data object SuccessCreateStore: HomeScreenNavigation("success_create_store")
}