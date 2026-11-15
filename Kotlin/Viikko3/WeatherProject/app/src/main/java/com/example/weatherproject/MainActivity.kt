
package com.example.weatherproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import com.example.weatherproject.ui.theme.WeatherProjectTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContent {

            WeatherProjectTheme {

                WeatherApp()
            }
        }
    }
}
