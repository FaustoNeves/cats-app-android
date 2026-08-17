package com.fausto.cats

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.fausto.cats.ui.MainContainer
import com.fausto.cats.ui.viewmodel.MainViewModel
import com.fausto.cats.ui.viewmodel.viewstate.MainUIChannel
import com.fausto.designsystem.theme.CatsAppTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    /**
     * Bug: email change deeplink is not working for both authenticated and unauthenticated state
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
    val mainViewModel: MainViewModel by viewModels()
    private var intentData by mutableStateOf<Uri?>(null)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /**Works for fresh starts*/
        intentData = intent.data
        val flags = intent.flags
        val isNewTask =
            flags and Intent.FLAG_ACTIVITY_NEW_TASK != 0 && flags and Intent.FLAG_ACTIVITY_CLEAR_TASK != 0
        var deepLinkUri: Uri? = null
        mainViewModel.handleIncomingIntent(intent.data)
        setContent {
            val mainUIState by mainViewModel.mainUIState.collectAsState()
            LaunchedEffect(mainUIState) {
                mainUIState.mainUIChannel.receiveAsFlow().collectLatest { mainUIChannel ->
                    when (mainUIChannel) {
                        MainUIChannel.HandleIncomingIntent -> {
                            deepLinkUri = intentData
                        }
                    }
                }
            }
            CatsAppTheme {
                MainContainer(
                    uiState = mainUIState,
                    deepLinkUri = deepLinkUri,
                    snackbarHostState = remember { SnackbarHostState() },
                    isNewTask = isNewTask,
                )
                deepLinkUri = null
            }
        }
    }

    /**Works when the app is already running but not for fresh starts*/
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        intentData = intent.data
        mainViewModel.handleIncomingIntent(intent.data)
    }
}