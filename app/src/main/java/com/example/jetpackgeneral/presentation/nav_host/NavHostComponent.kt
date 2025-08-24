package com.example.jetpackgeneral.presentation.nav_host

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.jetpackgeneral.presentation.bottom_navigation.BottomNavItem
import com.example.jetpackgeneral.presentation.dashboard.DefaultScreen
import com.example.jetpackgeneral.presentation.user.UserScreen

@Composable
fun NavHostComponent(
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(BottomNavItem.Home.route) { UserScreen() }
        composable(BottomNavItem.Profile.route) { DefaultScreen("Profile") }
        composable(BottomNavItem.Settings.route) { DefaultScreen("Route") }
    }
}