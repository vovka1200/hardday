package com.example.hardday

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.hardday.ui.GreetingScreen
import com.example.hardday.ui.ui.login.LoginScreen
import dagger.hilt.android.AndroidEntryPoint

data class AppInfo(val versionName: String)

sealed class Screen(val route: String) {
    object Greeting : Screen("greeting")
    object Login : Screen("login")
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(
                navController = navController,
                startDestination = Screen.Greeting.route
            ) {
                composable(Screen.Greeting.route) {
                    GreetingScreen(onNavigateToLogin = {
                        navController.navigate(Screen.Login.route)
                    })
                }
                composable(Screen.Login.route) {
                    LoginScreen(onNavigateToLogin = {
                        navController.navigate(Screen.Greeting.route)
                    })
                }
            }
        }
    }
}
