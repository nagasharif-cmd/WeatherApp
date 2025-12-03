package com.example.weatherapp.data.viewmodel

import com.example.weatherapp.data.model.WeatherResponse

data class WeatherState(
    val isLoading: Boolean = false,
    val weather: WeatherResponse? = null,
    val error: String? = null
)
