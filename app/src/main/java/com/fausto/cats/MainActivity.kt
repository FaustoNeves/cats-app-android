package com.fausto.cats

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.cats.ui.MainContainer
import com.fausto.cats.ui.viewmodel.MainViewModel
import com.fausto.designsystem.theme.CatsAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    /**
     *
     * /**  catsapp://auth/email-change-success
     *      * Still needs to add email verification success
     *      *
     *      * Bugs list:
     *      * works in:
     *      * 1. hotstart and logged off
     *      * 2. hotstart and logged in
     *      *
     *      * doesn't work in:
     *      * 1. coldstart and logged off
     *      * 2. coldstart and logged in
     *      * */
     *
     * Edit password screen
     *
     * Move all countdown stuff to core module (countdowns and resending timers)
     *
     * Add structure for invalid deeplink
     *
     * A second hot deeplink won't work properly because, onCreate will not be called twice
     *
     * Allow images to be favorited
     * Add favorite section in navigation bar
     * Only authenticated users can favorite
     * */
    private var deepLink by mutableStateOf<Uri?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /**Works for fresh starts*/
        deepLink = intent.data
        Log.e("MainContainer", "deepLinkUri  ${deepLink?.pathSegments.toString()}")
        val flags = intent.flags
        val isNewTask =
            flags and Intent.FLAG_ACTIVITY_NEW_TASK != 0 && flags and Intent.FLAG_ACTIVITY_CLEAR_TASK != 0
        setContent {
            val mainViewModel: MainViewModel = hiltViewModel()
            val mainUIState by mainViewModel.mainUIState.collectAsStateWithLifecycle()
            mainUIState.isAuthenticated
            CatsAppTheme {
                MainContainer(
                    uiState = mainUIState,
                    deepLinkUri = deepLink,
                    snackbarHostState = remember { SnackbarHostState() },
                    isNewTask = isNewTask,
                )
                /**
                 * Search for a "better"(correct, in other words) solution because this is very bad and causes lots of bugs
                 * */
//                deepLink = null
            }
        }
    }

    /**Works when the app is already running but not for fresh starts*/
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        deepLink = intent.data
    }
}