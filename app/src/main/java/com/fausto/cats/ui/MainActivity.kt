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
     * Move data and use cases to its respective feature layers
     * Fix error dialogs when there is an error in getting breed detail (user is getting stuck)
     * Backend hosted
     * Push notification while in breed details screen
     * Add analytics service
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