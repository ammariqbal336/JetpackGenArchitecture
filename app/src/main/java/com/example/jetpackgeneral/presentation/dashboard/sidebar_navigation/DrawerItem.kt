package com.example.jetpackgeneral.presentation.dashboard.sidebar_navigation

import androidx.compose.material3.DrawerState
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.jetpackgeneral.presentation.dashboard.bottom_navigation.BottomNavItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun DrawerItem(
    screen: BottomNavItem,
    navController: NavHostController,
    drawerState: DrawerState,
    scope: CoroutineScope
) {
    val currentDestination = navController.currentBackStackEntry?.destination?.route
    NavigationDrawerItem(
        label = { Text(screen.title) },
        selected = currentDestination == screen.route,
        onClick = {
            navController.navigate(screen.route) {
                launchSingleTop = true
                popUpTo(BottomNavItem.Home.route) { inclusive = false }
            }
            scope.launch { drawerState.close() }
        }
    )
}
