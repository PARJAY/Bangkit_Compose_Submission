package com.example.bangkitcomposesubmission.ui.navigation

sealed class Screen(val route: String) {
    object ListScreen : Screen("list")
    object DetailScreen : Screen("detail")
    object AboutScreen : Screen("about")
}
