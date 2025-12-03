package com.example.weatherapp.data.remote

import com.example.weatherapp.BuildConfig
import com.example.weatherapp.data.model.WeatherResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("data/2.5/weather")
    suspend fun getWeatherApi(
        @Query("q")city:String,
        @Query("appid")apiKey: String = BuildConfig.WEATHER_API_KEY,
        @Query("units") units:String = "metric"
    ): Response<WeatherResponse>
}