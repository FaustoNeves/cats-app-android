package com.fausto.authentication.ui.account.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.flowWithLifecycle
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountRedirectionUIState
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIState
import com.fausto.designsystem.components.IconBackButton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest

@Composable
internal fun AccountScreen(
    modifier: Modifier = Modifier,
    accountUIState: AccountUIState,
    accountRedirectionUIState: Flow<AccountRedirectionUIState>,
    lifecycleOwner: LifecycleOwner,
    onLogin: () -> Unit,
    onLogout: () -> Unit,
    backButtonAction: () -> Unit
) {
    Column(modifier = modifier.padding(8.dp)) {
        IconBackButton(backButtonAction = backButtonAction)
        if (accountUIState.authenticated) {
            SetAuthenticatedState(onLogout = onLogout)
        } else {
            SetUnauthenticatedState(
                accountRedirectionUIState = accountRedirectionUIState,
                lifecycleOwner = lifecycleOwner,
                onLogin = onLogin,
            )
        }
    }
}

@Composable
private fun SetAuthenticatedState(onLogout: () -> Unit) {
    Text("Edit my data")
    Spacer(modifier = Modifier.height(8.dp))
    Text("Delete account")
    Spacer(modifier = Modifier.height(8.dp))
    Button(onClick = {
        onLogout()
    }, content = {
        Text("Logout")
    })
}

@Composable
private fun SetUnauthenticatedState(
    accountRedirectionUIState: Flow<AccountRedirectionUIState>,
    lifecycleOwner: LifecycleOwner,
    onLogin: () -> Unit
) {
    LaunchedEffect(accountRedirectionUIState, lifecycleOwner) {
        accountRedirectionUIState.flowWithLifecycle(
            lifecycle = lifecycleOwner.lifecycle
        ).collectLatest { event ->
            when (event) {
                AccountRedirectionUIState.NavigateToLoginScreen -> onLogin()
            }
        }
    }
}