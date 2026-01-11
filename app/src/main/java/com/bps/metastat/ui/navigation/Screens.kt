package com.bps.metastat.ui.navigation

sealed class Screens(val route: String) {
    object Login : Screens("login")
    object Home : Screens("home")
    object Detail : Screens("detail/{activityId}") {
        fun createRoute(activityId: Long) = "detail/$activityId"
    }
    object Profile : Screens("profile")
}
