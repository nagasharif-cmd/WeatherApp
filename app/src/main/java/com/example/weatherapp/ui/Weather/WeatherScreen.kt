package com.example.weatherapp.ui.Weatherfun


import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.*


import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.BuildConfig
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.viewmodel.WeatherViewModel
import com.example.weatherapp.ui.theme.AppMainColor


@Composable
fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
    var city by remember { mutableStateOf("") }



    val state = viewModel.state.value

    Box(
        modifier = Modifier.fillMaxSize()
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                .align(Alignment.TopCenter)
                .background(AppMainColor),
            contentAlignment = Alignment.Center,

            )
        {
            Text(text = "Weather App", color = Color.Black, fontSize = 20.sp)

        }


//bottom scrren
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp))
                .align(Alignment.BottomCenter)
                .background(Color(0xC642725B)),
            contentAlignment = Alignment.Center
        )
        {
            Text(text = "powered by sharif", color = Color.Black)
        }


        //mainUi

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
                .padding(top = 150.dp, bottom = 150.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SearchBarUI(
                value = city,
                onValueChange = { city = it },
                onSearch = {
                    println("search triggered .Inptcity= $city")
                    if (city.isNotBlank()) {
                        println("👉 Calling ViewModel.getWeather")
                        viewModel.getWeather(city)

                    } else {
                        println("⚠ City is empty!")
                    }
                })
            Spacer(modifier = Modifier.height(30.dp))
            //LoadingState
          when{
              state.isLoading-> {
                  Text("Loading..." , color = Color.Green, fontSize = 20.sp)
              }
              state.error!=null -> {
                  Text(
                      text = state.error ?: "unKnown error",
                      color=Color.Red, fontSize = 20.sp
                  )
              }
              state.weather != null ->{
                  WeatherCard(state.weather!!)
              }
          }


        }
    }
}
@Composable
fun SearchBarUI(
    value: String,
    onValueChange: (String)-> Unit,
    onSearch: ()-> Unit
) {
    Box(modifier = Modifier.fillMaxWidth()
        .height(55.dp)
        .clip(RoundedCornerShape(30.dp))
        .background(Color(0xFFEFEFEF))
        .padding(start = 15.dp, end = 15.dp),
        contentAlignment = Alignment.CenterStart)
    {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = Color.Blue,
                modifier = Modifier.size(30.dp)
                    .clickable{
                        println("search icon clicked")
                        onSearch()
                    }
            )
            Spacer(modifier = Modifier.width(20.dp))
            TextField(
                value = value,
                onValueChange = onValueChange,
                placeholder = { Text("Enter city name", color = Color.DarkGray )},
                singleLine = true,
                textStyle = LocalTextStyle.current.copy(color = Color.Black),
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Search
                ),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        println("INE search pressed")
                        onSearch() }
                ),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
@Composable
fun WeatherCard(weather1: WeatherResponse) {

   Card(modifier = Modifier.fillMaxWidth()
       .padding(10.dp)
   , shape = RoundedCornerShape(20.dp),
       colors = CardDefaults.cardColors(containerColor = Color.Black),
       elevation = CardDefaults.cardElevation(8.dp)
   )
   {
       Column(modifier = Modifier.padding(20.dp),
           horizontalAlignment = Alignment.CenterHorizontally)
                 {
                     Text(weather1.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                     Spacer(modifier = Modifier.height(12.dp))
                     Text(weather1.weather[0].main, fontSize = 32.sp)

                     Text("Temperature: ${weather1.main.temp}°C", fontSize = 18.sp)
                     Text("Humidity: ${weather1.main.humidity}%", fontSize = 18.sp)
                     Text("Pressure: ${weather1.main.pressure} hPa", fontSize = 18.sp)
                     Text("Wind Speed: ${weather1.wind.speed} m/s", fontSize = 18.sp)
                     Spacer(modifier = Modifier.height(6.dp))
                     Text(weather1.weather[0].description.replaceFirstChar { it.uppercase() })

                 }
   }
}


@Preview(showBackground = true)
@Composable
fun getWeatherScreenPreview(){
    WeatherScreen()
}

