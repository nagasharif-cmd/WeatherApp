package com.example.weatherapp.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
        viewModelScope.launch(Dispatchers.IO) {
            state.value =state.value.copy(
                isLoading = true, error = null
            )
            try {
                val response =repository.getWeather(city)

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
                state.value= state.value.copy(
                    isLoading = false,
                    error=e.message
                )

            }

        }
    }
}