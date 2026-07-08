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
     * After login, where user should go? Account screen or home? Maybe add fixed timer to tell user that now is logged in?
     *
     * Add deeplink for user after validating account
     * Create delete account endpoint
     *
     * After logged in, deal with the scenario where token is expired and user enters account screen
     *
     * Login bug: error message is "Attempt expired. Request a new verification email"
     * Error message is misleading, it just needs the user to login again
     *
     * Allow images to be favorited
     * Add favorite section in navigation bar
     * Only authenticated users can favorite
     *
     * Add fixed time in backend for forgot password endpoint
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