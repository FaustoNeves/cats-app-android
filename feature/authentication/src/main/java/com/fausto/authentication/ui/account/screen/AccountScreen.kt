package com.fausto.authentication.ui.account.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIState
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.texts.R

@Composable
internal fun AccountScreen(
    modifier: Modifier = Modifier,
    accountUIState: AccountUIState,
    onLogout: () -> Unit,
    onBackButtonAction: () -> Unit
) {
    Column(modifier = modifier.padding(8.dp)) {
        IconBackButton(backButtonAction = onBackButtonAction)
        Text(stringResource(R.string.account_title))
        Spacer(modifier = Modifier.height(18.dp))
        SetAuthenticatedState(onLogout = onLogout, userEmail = accountUIState.userEmail)
    }
}

@Composable
private fun SetAuthenticatedState(onLogout: () -> Unit, userEmail: String?) {
    Text("Edit my data")
    Spacer(modifier = Modifier.height(8.dp))
    Text("Delete account")
    Spacer(modifier = Modifier.height(8.dp))
    Button(onClick = {
        onLogout()
    }, content = {
        Text("Logout")
    })
    if (userEmail != null) {
        Text(userEmail)
    }
}

@Composable
private fun LoadingState() {
    IndeterminateCircularIndicator()
}

@Composable
private fun ErrorState() {

}

@Composable
private fun SuccessState() {

}