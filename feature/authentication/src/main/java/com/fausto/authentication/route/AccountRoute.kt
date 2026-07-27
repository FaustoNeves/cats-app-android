package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.account.screen.AccountScreen
import com.fausto.authentication.ui.account.viewmodel.AccountViewModel

@Composable
fun AccountRoute(
    modifier: Modifier = Modifier,
    accountViewModel: AccountViewModel = hiltViewModel(),
    onEditAccount: (String) -> Unit,
    onBackButtonAction: () -> Unit,
) {
    val accountUIState by accountViewModel.accountUIState.collectAsStateWithLifecycle()

    AccountScreen(
        modifier = modifier,
        uiState = accountUIState,
        onNavigateToLoginScreen = {
            accountViewModel.navigateToLoginScreen()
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