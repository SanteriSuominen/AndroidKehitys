package com.example.deadline

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.deadline.navigation.AppNavigation
import com.example.deadline.ui.theme.theme.DeadlineTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            DeadlineTheme {
                AppNavigation()
            }
        }
    }
}