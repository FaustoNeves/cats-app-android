package com.fausto.authentication.route

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.account.screen.AccountScreen
import com.fausto.authentication.ui.account.viewmodel.AccountViewModel
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIChannel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow

@Composable
fun AccountRoute(
    modifier: Modifier = Modifier,
    accountViewModel: AccountViewModel = hiltViewModel(),
    onLogin: () -> Unit,
    onEditAccount: (String) -> Unit,
    onBackButtonAction: () -> Unit,
    snackbarHostState: SnackbarHostState
) {
    val accountUIState by accountViewModel.accountUIState.collectAsStateWithLifecycle()

    LaunchedEffect(
        accountUIState.accountUIChannel,
    ) {
        accountUIState.accountUIChannel.receiveAsFlow().collectLatest { event ->
            when (event) {
                AccountUIChannel.NavigateToLoginScreen -> {
                    snackbarHostState.showSnackbar(
                        message = "Account successfully deleted",
                        withDismissAction = true,
                        duration = SnackbarDuration.Short
                    )
                    onLogin()
                }
            }
        }
    }

    AccountScreen(
        modifier = modifier,
        uiState = accountUIState,
        onLogout = {
            accountViewModel.logout()
        },
        onEditAccount = { userEmail -> onEditAccount(userEmail) },
        onDeleteAccount = { accountViewModel.deleteAccount() },
        onBackButtonAction = { onBackButtonAction() },
        updateNameInput = { accountViewModel.updateNameInput(it) },
        clearNameInput = { accountViewModel.clearNameInput() },
        updateConfirmPasswordInput = { accountViewModel.updatePasswordInput(it) },
        clearPasswordInput = { accountViewModel.clearPasswordInput() },
        setShowAlertDialogForNamingSetState = { accountViewModel.setShowAlertDialogForNamingSetState() },
        setShowDialogForDeleteAccountState = { accountViewModel.setShowDialogForDeleteAccountState() },
        togglePasswordVisibility = { accountViewModel.togglePasswordVisibility() },
        onUpdateUserProfile = { accountViewModel.updateUserProfile() },
    )
}