package com.example.weatherapp.data.repository

import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.remote.RetrofitInstance
import retrofit2.Response


class WeatherRepository {

    suspend fun getWeather( city:String): Response<WeatherResponse>
    {
return RetrofitInstance.api.getWeatherApi(city)
    }
}