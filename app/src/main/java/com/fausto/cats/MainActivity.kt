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
     * Bug: after reseting password sucessfully (for the second time, the first one is ok),
     * user is redirected to account screen (logged). Clicking in the top icon arrow, user is taken back to login
     * Needs to test with manual back button
     *
     * Bug: password visibility in change password screen
     *
     * Move all countdown stuff to core module (countdowns and resending timers)
     *
     * Add structure for invalid deeplink
     *
     * Fix and improve pipeline
     *
     * Allow images to be favorited
     * Add favorite section in navigation bar
     * Only authenticated users can favorite
     * */
    private var deepLinkHotStart by mutableStateOf<Uri?>(null)
    private var deepLinkColdStart: Uri? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /**Works for fresh starts*/
        deepLinkColdStart = intent.data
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
                    deepLinkUri = deepLinkHotStart ?: deepLinkColdStart,
                    snackbarHostState = remember { SnackbarHostState() },
                    isNewTask = isNewTask,
                )
                deepLinkHotStart = null
            }
        }
    }

    /**Works when the app is already running but not for fresh starts*/
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        deepLinkColdStart = null
        deepLinkHotStart = intent.data
    }
}