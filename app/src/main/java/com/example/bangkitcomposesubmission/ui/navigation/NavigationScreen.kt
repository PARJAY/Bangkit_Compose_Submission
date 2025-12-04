package com.example.bangkitcomposesubmission.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bangkitcomposesubmission.SharedViewModel
import com.example.bangkitcomposesubmission.ui.screen.about.AboutScreen
import com.example.bangkitcomposesubmission.ui.screen.detail.DetailScreen
import com.example.bangkitcomposesubmission.ui.screen.list.ListScreen

@Composable
fun NavigationSceren() {
    val sharedviewModel: SharedViewModel = viewModel()
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.ListScreen.route) {
        composable(route = Screen.ListScreen.route) {
            ListScreen(navController, sharedviewModel)
        }
        composable (route = Screen.DetailScreen.route) {
            DetailScreen(sharedviewModel)
        }
        composable("about") {
            AboutScreen (navController)
        }
    }
}

//data class NavigationItem(
//    val title: String,
//    val icon: ImageVector,
//    val screen: Screen
//)
