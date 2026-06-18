package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.account.screen.AccountScreen
import com.fausto.authentication.ui.account.viewmodel.AccountViewModel
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountRedirectionUIChannel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.consumeAsFlow

@Composable
fun AccountRoute(
    modifier: Modifier = Modifier,
    accountViewModel: AccountViewModel = hiltViewModel(),
    onLogin: () -> Unit,
    onBackButtonAction: () -> Unit
) {
    val accountUIState by accountViewModel.accountUIState.collectAsStateWithLifecycle()
    val accountRedirectionUIChannel = accountViewModel.accountRedirectionUIChannel.consumeAsFlow()

    LaunchedEffect(
        accountRedirectionUIChannel,
    ) {
        accountRedirectionUIChannel.collectLatest { event ->
            when (event) {
                AccountRedirectionUIChannel.NavigateToLoginScreen -> onLogin()
            }
        }
    }

    AccountScreen(
        modifier = modifier,
        accountUIState = accountUIState,
        onLogout = {
            accountViewModel.logout()
        }, onBackButtonAction = { onBackButtonAction() })
}