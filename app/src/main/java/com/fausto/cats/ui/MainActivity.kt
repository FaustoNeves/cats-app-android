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
     * Add analytics service
     * Create third environment for hml to consume the backend locally
     * Release build must reference the backend
     * Consider to have auth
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