package com.fausto.cats.ui.viewmodel.viewstate

import android.net.Uri
import kotlinx.coroutines.channels.Channel

data class MainUIState(
    val isAuthenticated: Boolean? = null,
    val deepLinkUri: Uri? = null,
    val mainUIChannel: Channel<MainUIChannel> = Channel()
)

sealed interface MainUIChannel {
    object ValidDeepLink : MainUIChannel
    object InvalidDeepLink : MainUIChannel
}