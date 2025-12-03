package com.example.weatherapp.ui.auth

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.ui.theme.AppMainColor
import com.example.weatherapp.ui.theme.Black
import kotlin.contracts.contract


@Composable
fun PhoneScreen(onSubmit: () -> Unit ) {
    var phone by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize()
            .background(Black)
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

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    )


    {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White.copy(alpha = 0.95f))
                .padding(20.dp)
        )
        {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("phone number", color = Black) },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppMainColor,
                        contentColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(30.dp)
                )
                {
                    Text("Request Code", fontSize = 26.sp)
                }
                Spacer(modifier = Modifier.height(32.dp))


                OutlinedTextField(

                    value = code,
                    onValueChange = { code = it },
                    label = { Text("Enter 6 digit code", color = Black) },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))


                Button(
                    onClick = {
                        onSubmit()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppMainColor,
                        contentColor = Color.White

                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(30.dp)

                ) {
                    Text("Submit", fontSize = 26.sp)
                }

            }
        }
    }
}
@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun PhoneScreenPreview(){
    PhoneScreen(onSubmit = {})
}

