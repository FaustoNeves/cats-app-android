package com.fausto.cats.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.fausto.designsystem.theme.CatsAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private var deepLink by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /**Works for fresh starts*/
        deepLink = intent.data?.toString()
        setContent {
            CatsAppTheme {
                CatsMainContainer(
                    deepLink = deepLink, onDeepLinkConsumed = { deepLink = null })
            }
        }
    }

    /**Works when the app is already running but not for fresh starts*/
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        deepLink = intent.data?.toString()
    }
}