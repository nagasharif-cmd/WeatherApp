package com.example.weatherapp.navigation

import androidx.compose.runtime.Composable

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.weatherapp.ui.auth.PhoneScreen
import com.example.weatherapp.ui.splash.SplashScreen

@Composable
fun AppNavGraph(
    navController: NavHostController
)
{
    NavHost(
        navController = navController,
        startDestination = "splash"
    )  {
        composable("splash") {
            SplashScreen (
                onTimeout = {
                    navController.navigate("phone"){
                        popUpTo("splash"){
                            inclusive = true
                        }
                    }
                }
            )



        }
        composable("phone") {
            PhoneScreen(
                onSubmit = {
                    navController.navigate("Weather"){
                        popUpTo("phone") { inclusive =true }
                    }
                }
            )

        }

        composable ("weather"){


        }
    }
}