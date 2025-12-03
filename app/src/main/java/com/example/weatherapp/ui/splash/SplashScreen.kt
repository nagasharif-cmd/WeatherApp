package com.example.weatherapp.ui.splash

import android.text.Layout
import android.window.SplashScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.ui.theme.AppMainColor
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onTimeout: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(5000)
        onTimeout()

    }
    Box(modifier = Modifier.fillMaxSize()) {
        //top bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(
                    RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)
                )
                .background(AppMainColor)
                .align(Alignment.TopStart),

            contentAlignment = Alignment.Center
        )
        {
            Text(
                text = "Weather",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        //bottom bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)

                .clip(RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp))
                .align(Alignment.BottomStart)

                .background(color = AppMainColor),
            contentAlignment = Alignment.Center


        )
        {
            Text(text = "Powered by Sharif", color = Color.White)

        }
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        )
        {


            Text(
                text = "Welcome to Weather App ",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary

            )
        }
    }
}
@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun SplashScreenPreview(){
    SplashScreen (onTimeout = { })
}
