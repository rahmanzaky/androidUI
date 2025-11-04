package com.example.androidUI

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidUI.ui.RegistrationScreen
import com.example.androidUI.ui.AvatarScreen
import com.example.androidUI.ui.LoginScreen
import com.example.androidUI.ui.ProfileScreen
import com.example.androidUI.ui.HomeScreen
import com.example.androidUI.ui.theme.AndroiduiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroiduiTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "home") {

                composable("home") {
                    HomeScreen(navController)
                }
                composable("login") {
                    LoginScreen(navController)
                }
                composable("registration")
                {
                    RegistrationScreen(navController)
                }
                composable("profile")
                {
                    ProfileScreen(navController)
                }
                composable("avatar")
                {
                    AvatarScreen(navController)
                }


            }
            }
        }
    }
}

