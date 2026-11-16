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
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
     * Add new ways of authentication (google, instagram, facebook, biometry)
     *
     * UI refactor
     *
     * Allow images to be favorited
     * Add favorite section in navigation bar
     * Only authenticated users can favorite
     * */
    val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /**Works for fresh starts*/
        val flags = intent.flags
        val isNewTask =
            flags and Intent.FLAG_ACTIVITY_NEW_TASK != 0 && flags and Intent.FLAG_ACTIVITY_CLEAR_TASK != 0
        var deepLinkUri: Uri? = null
        mainViewModel.handleIncomingIntent(intent.data)
        setContent {
            val invalidLinkMessage = stringResource(com.fausto.texts.R.string.invalid_deep_link)
            val snackbarHostState = remember { SnackbarHostState() }
            val mainUIState by mainViewModel.mainUIState.collectAsStateWithLifecycle()
            LaunchedEffect(mainUIState) {
                mainUIState.mainUIChannel.receiveAsFlow().collectLatest { mainUIChannel ->
                    when (mainUIChannel) {
                        MainUIChannel.ValidDeepLink -> {
                            deepLinkUri = mainUIState.deepLinkUri
                        }

                        MainUIChannel.InvalidDeepLink -> {
                            snackbarHostState.showSnackbar(invalidLinkMessage)
                        }
                    }
                }
            }
            CatsAppTheme {
                MainContainer(
                    uiState = mainUIState,
                    deepLinkUri = deepLinkUri,
                    snackbarHostState = snackbarHostState,
                    isNewTask = isNewTask,
                )
                deepLinkUri = null
            }
        }
    }

    /**Works when the app is already running but not for fresh starts*/
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        mainViewModel.handleIncomingIntent(intent.data)
    }
}