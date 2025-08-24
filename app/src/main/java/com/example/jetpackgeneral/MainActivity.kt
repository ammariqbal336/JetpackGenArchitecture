package com.example.jetpackgeneral

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.jetpackgeneral.presentation.dashboard.DashboardScreen
import com.example.jetpackgeneral.presentation.sidebar_navigation.SideBarWithNavigation
import com.example.jetpackgeneral.ui.theme.JetpackGeneralTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DashboardScreen()
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DashboardScreen()
}