package com.fausto.cats.ui.viewmodel.viewstate

import kotlinx.coroutines.channels.Channel

data class MainUIState(
    val isAuthenticated: Boolean? = null,
    val incomingUri: String? = null,
    val mainUIChannel: Channel<MainUIChannel> = Channel()
)

sealed interface MainUIChannel {
    object HandleIncomingIntent : MainUIChannel
}