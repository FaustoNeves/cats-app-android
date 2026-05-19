package com.fausto.authentication.route

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import com.fausto.persistence.repository.TokenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.serialization.Serializable
import javax.inject.Inject

@Serializable
data object AccountKey : NavKey

@Composable
fun AccountRoute(
    modifier: Modifier = Modifier,
    viewModel: AccountViewModel = hiltViewModel(),
    onLogin: () -> Unit
) {
    val isLoggedIn by viewModel.isLoggedIn.collectAsStateWithLifecycle()

    Column(modifier = modifier.padding(12.dp)) {
        if (!isLoggedIn) Text(
            /** Redirecting test, remove this later*/
            modifier = Modifier.clickable { onLogin() },
            text = "To have access to this page, you need to be logged in"
        )
        else Text("Welcome")
    }
}

@HiltViewModel
class AccountViewModel @Inject constructor(tokenRepository: TokenRepository) : ViewModel() {
    private val accessToken = tokenRepository.accessToken

    val isLoggedIn = accessToken.map { accessToken ->
        accessToken != null
    }.stateIn(
        scope = CoroutineScope(context = Dispatchers.IO),
        started = SharingStarted.Eagerly,
        initialValue = false,
    )
}