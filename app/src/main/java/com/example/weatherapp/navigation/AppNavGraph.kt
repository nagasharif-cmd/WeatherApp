package com.example.weatherapp.navigation

import androidx.compose.runtime.Composable

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.weatherapp.ui.Weatherfun.WeatherScreen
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
                    navController.navigate("weather"){
                        popUpTo("splash"){
                            inclusive = true
                        }
                    }
                }
            )



        }


        composable ("weather"){
            WeatherScreen()


        }
    }
}