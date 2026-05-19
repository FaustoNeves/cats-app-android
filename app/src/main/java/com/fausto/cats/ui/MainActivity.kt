package com.fausto.cats.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation3.runtime.rememberNavBackStack
import com.fausto.designsystem.theme.CatsAppTheme
import com.fausto.route.CatalogKey
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    /** TODO LIST
     * Refine all authentication screens (login, register, account)
     * Create delete account endpoint
     *
     * Allow images to be favorited
     * Add favorite section in navigation bar
     * Only authenticated users can favorite
     *
     * Add fixed time for forgot password endpoint
     * Add success scree for user adding new password
     * */
    private var deepLink by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /**Works for fresh starts*/
        deepLink = intent.data?.toString()
        setContent {
            CatsAppTheme {
                CatsMainContainer(
                    deepLink = deepLink,
                    onDeepLinkConsumed = { deepLink = null },
                    navBackStack = rememberNavBackStack(CatalogKey),
                    snackbarHostState = remember { SnackbarHostState() })
            }
        }
    }

    /**Works when the app is already running but not for fresh starts*/
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        deepLink = intent.data?.toString()
    }
}