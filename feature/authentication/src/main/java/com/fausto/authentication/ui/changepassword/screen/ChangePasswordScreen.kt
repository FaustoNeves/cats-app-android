package com.fausto.authentication.ui.changepassword.screen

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
import com.fausto.authentication.ui.changepassword.viewmodel.viewstate.AccountErrorType
import com.fausto.authentication.ui.changepassword.viewmodel.viewstate.ChangePasswordUIState
import com.fausto.common.state.FormState
import com.fausto.common.state.TimerState
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularDialog
import com.fausto.network.cats.constants.CONFIRM_NEW_PASSWORD_FIELD
import com.fausto.network.cats.constants.CURRENT_PASSWORD_FIELD
import com.fausto.network.cats.constants.NEW_PASSWORD_FIELD
import com.fausto.texts.R

@Composable
fun ChangePasswordScreen(
    modifier: Modifier = Modifier,
    uiState: ChangePasswordUIState,
    updateInput: (String, String) -> Unit,
    togglePasswordVisibility: (String) -> Unit,
    changePassword: () -> Unit,
    onClearSession: () -> Unit,
    onBackButtonAction: () -> Unit
) {
    LoadingOverlay(
        isContentDisabled = uiState.isLoading
    ) {
        Column(modifier = modifier.padding(8.dp)) {
            IconBackButton {
                onBackButtonAction()
            }
            if (uiState.successMessageId == null) SetForms(
                newPasswordInput = uiState.newPasswordInput,
                confirmNewPasswordInput = uiState.confirmNewPasswordInput,
                currentPasswordInput = uiState.currentPasswordInput,
                isCurrentPasswordVisible = uiState.isCurrentPasswordVisible,
                isNewPasswordVisible = uiState.isNewPasswordVisible,
                isConfirmNewPasswordVisible = uiState.isConfirmNewPasswordVisible,
                updateInput = updateInput,
                togglePasswordVisibility = togglePasswordVisibility,
                changePassword = changePassword,
                formState = uiState.formState,
            )
            if (uiState.errorType != null) ErrorState(
                uiState.errorType,
                uiState.errorMessageId?.let { stringResource(it) },
                onClearSession
            )
            if (uiState.successMessageId != null) SuccessState(
                uiState.timerState, stringResource(uiState.successMessageId),
            )
            if (uiState.isLoading) LoadingState()
        }
    }
}

@Composable
private fun LoadingState() {
    IndeterminateCircularIndicator()
}

@Composable
private fun ErrorState(
    errorType: AccountErrorType, errorMessage: String?, onClearSession: () -> Unit
) {
    when (errorType) {
        AccountErrorType.TOKEN_EXPIRED, AccountErrorType.USER_NOT_FOUND -> {
            RegularDialog(
                confirmButtonAction = onClearSession,
                title = if (errorType == AccountErrorType.TOKEN_EXPIRED) stringResource(R.string.change_password_expired_session_title) else stringResource(
                    R.string.change_password_user_not_found_title
                ),
                message = errorMessage,
                confirmButtonText = stringResource(R.string.change_password_expired_session_confirm_button),
            )
        }

        AccountErrorType.INVALID_PASSWORD, AccountErrorType.VALIDATION_ERROR, AccountErrorType.PASSWORD_MISMATCH -> {
            errorMessage?.let { Text(it) }
        }
    }
}

@Composable
private fun SuccessState(
    timerState: TimerState, successMessage: String
) {
    Text(successMessage)
    Text(
        stringResource(
            R.string.change_password_redirect_to_account, timerState.currentCountdown.toString()
        )
    )
}

@Composable
private fun SetForms(
    newPasswordInput: String,
    confirmNewPasswordInput: String,
    currentPasswordInput: String,
    isCurrentPasswordVisible: Boolean,
    isNewPasswordVisible: Boolean,
    isConfirmNewPasswordVisible: Boolean,
    updateInput: (input: String, field: String) -> Unit,
    togglePasswordVisibility: (field: String) -> Unit,
    changePassword: () -> Unit,
    formState: FormState
) {
    PasswordOutlinedTextField(
        userInput = newPasswordInput,
        onValueChange = {
            updateInput(it, NEW_PASSWORD_FIELD)
        },
        label = {
            Text(
                text = stringResource(R.string.change_password_new_password),
            )
        },
        supportingText = formState.getErrorMessage(NEW_PASSWORD_FIELD),
        passwordVisible = isNewPasswordVisible,
        onPasswordVisibilityChange = {
            togglePasswordVisibility(NEW_PASSWORD_FIELD)
        })
    Spacer(modifier = Modifier.height(8.dp))
    PasswordOutlinedTextField(
        userInput = confirmNewPasswordInput,
        onValueChange = { updateInput(it, CONFIRM_NEW_PASSWORD_FIELD) },
        label = {
            Text(
                text = stringResource(R.string.change_password_confirm_new_password),
            )
        },
        supportingText = formState.getErrorMessage(CONFIRM_NEW_PASSWORD_FIELD),
        passwordVisible = isConfirmNewPasswordVisible,
        onPasswordVisibilityChange = { togglePasswordVisibility(CONFIRM_NEW_PASSWORD_FIELD) })
    Spacer(modifier = Modifier.height(8.dp))
    PasswordOutlinedTextField(
        userInput = currentPasswordInput,
        onValueChange = { updateInput(it, CURRENT_PASSWORD_FIELD) },
        label = {
            Text(
                text = stringResource(R.string.change_password_current_password),
            )
        },
        supportingText = formState.getErrorMessage(CURRENT_PASSWORD_FIELD),
        passwordVisible = isCurrentPasswordVisible,
        onPasswordVisibilityChange = { togglePasswordVisibility(CURRENT_PASSWORD_FIELD) })
    Spacer(modifier = Modifier.height(18.dp))
    Button(
        onClick = changePassword,
        content = { Text(stringResource(R.string.change_password_confirm_change)) })
}