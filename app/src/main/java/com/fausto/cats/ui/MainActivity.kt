package com.fausto.cats.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.fausto.designsystem.theme.CatsAppTheme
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
    private var deepLink by mutableStateOf<Uri?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /**Works for fresh starts*/
        deepLink = intent.data
        val flags = intent.flags
        val isNewTask =
            flags and Intent.FLAG_ACTIVITY_NEW_TASK != 0 && flags and Intent.FLAG_ACTIVITY_CLEAR_TASK != 0

        setContent {
            CatsAppTheme {
                CatsMainContainer(
                    deepLinkUri = deepLink,
                    onDeepLinkConsumed = { deepLink = null },
                    snackbarHostState = remember { SnackbarHostState() },
//                    navBackStack = rememberNavBackStack(CatalogKey),
                    isNewTask = isNewTask,
                )
            }
        }
    }

    /**Works when the app is already running but not for fresh starts*/
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        deepLink = intent.data
    }
}