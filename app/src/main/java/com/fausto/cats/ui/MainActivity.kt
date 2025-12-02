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
     * Write unit tests
     * Understand everything here https://learn.microsoft.com/en-us/azure/devops/pipelines/get-started/key-pipelines-concepts?view=azure-devops
     * Study about the Gradle itself, AGP, Android, Java and Kotlin plugins and android tasks
     * Backend locally
     * Backend hosted
     * Consider to have auth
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