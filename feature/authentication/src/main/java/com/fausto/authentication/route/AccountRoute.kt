package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.ui.account.screen.AccountScreen
import com.fausto.authentication.ui.account.viewmodel.AccountViewModel
import kotlinx.serialization.Serializable

@Serializable
data object AccountKey : NavKey

@Composable
fun AccountRoute(
    modifier: Modifier = Modifier,
    accountViewModel: AccountViewModel = hiltViewModel(),
    onLogin: () -> Unit,
    backButtonAction: () -> Unit
) {
    val accountUIState by accountViewModel.accountUIState.collectAsStateWithLifecycle()
    val accountRedirectionUIState = accountViewModel.accountRedirectionUIState
    val lifecycleOwner = LocalLifecycleOwner.current

    AccountScreen(
        modifier = modifier,
        accountUIState = accountUIState,
        accountRedirectionUIState = accountRedirectionUIState,
        lifecycleOwner = lifecycleOwner,
        onLogin = { onLogin() },
        onLogout = {
            accountViewModel.logout()
        },
        backButtonAction = { backButtonAction() }
    )
}