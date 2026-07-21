package com.fausto.cats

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
     * After verifying its account, user is redirect to login screen but there is no navigation bar
     *
     * When receiving a deeplink that doesn't correspond to a particular screen (nav key), a snackbar must be shown.
     * In this situation, the deeplink is recreating the backstack and is pushing the user to the
     * catalog screen (home screen) POSSIBLE SOLUTION: change email verification success just returns user to the account screen with a param, just like we do with login key
     *
     * When entering in account screen (logged in), the screen is blank for a few moments, taking too long to display data
     *
     * Forgot password screen setforms doesn't have a formState, understand why
     *
     * Edit account screen
     *
     * Add structure for invalid deeplink
     *
     * Allow images to be favorited
     * Add favorite section in navigation bar
     * Only authenticated users can favorite
     *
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
            val mainViewModel: MainViewModel = hiltViewModel()
            val mainUIState by mainViewModel.mainUIState.collectAsStateWithLifecycle()
            CatsAppTheme {
                MainContainer(
                    uiState = mainUIState,
                    deepLinkUri = deepLink,
                    snackbarHostState = remember { SnackbarHostState() },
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