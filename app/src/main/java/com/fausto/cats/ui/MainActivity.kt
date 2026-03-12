package com.fausto.cats.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.fausto.cats.navigation.CatsNavGraph
import com.fausto.designsystem.theme.CatsAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    /**
     * Add a global listener that notify the users if the device is offline and block any action from there
     * When poping back from details screen, its resets the list (shows loading and results). It should return in the position list where the user clicked
     * Currently, dialog error in breed details only retry or pop the screen. If the error is in one single breed, this prevent the user to keep looking other breeds
     * Add custom exceptions from the backend
     * Backend hosted
     * Add analytics service
     * Back button in breed details screen is barely visible in dark mode
     * Consider having offline experience (database and etc)
     * */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CatsAppTheme {
                CatsNavGraph()
            }
        }
    }
}