package com.example.weatherapp.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.BuildConfig
import com.example.weatherapp.data.repository.WeatherRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.weatherapp.data.viewmodel.WeatherState




class WeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository()
): ViewModel() {

    var state = androidx.compose.runtime.mutableStateOf(WeatherState())
        private set
    // var and private set above gives ui to read state not change only viewmodel can do
    fun getWeather(city:String){
        println("🌍 ViewModel: getWeather() called for city = $city")
      //  println("🔑 API KEY from BuildConfig = ${BuildConfig.WEATHER_API_KEY}")

        viewModelScope.launch(Dispatchers.IO) {
            state.value =state.value.copy(
                isLoading = true, error = null
            )

            try {
                val response =repository.getWeather(city)
                println("🌐 Response Code = ${response.code()}")
                println("📩 Raw Response = ${response.raw()}")
                println("📦 Body = ${response.body()}")


                if(response.isSuccessful)
                {
                    state.value= state.value.copy(
                        isLoading = false,
                        weather = response.body(),
                        error= null
                    )
                }
                else{
                    state.value=state.value.copy(
                        isLoading = false
                        ,
                        error = response.message()
                    )
                }
            }
            catch (e:Exception){
                println("❌ ERROR OCCURRED: ${e.message}")
                state.value= state.value.copy(
                    isLoading = false,
                    error=e.message
                )

            }

        }
    }
}