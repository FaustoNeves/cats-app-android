package com.fausto.authentication.route

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.fausto.authentication.R
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OAuthCallbackBus @Inject constructor() {
    private val channel = Channel<Uri>(Channel.BUFFERED)
    val callbacks = channel.receiveAsFlow()

    fun post(uri: Uri) {
        channel.trySend(uri)
    }
}

@AndroidEntryPoint
class OAuthRedirectActivity : ComponentActivity() {

    @Inject
    lateinit var callbackBus: OAuthCallbackBus

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        intent.data?.let { callbackBus.post(it) }

        packageManager.getLaunchIntentForPackage(packageName)?.let { launch ->
            launch.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(launch)
        }
        finish()
    }
}