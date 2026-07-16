package com.fausto.authentication.ui.editaccount.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.editaccount.viewmodel.viewstate.EditAccountUIState
import com.fausto.common.constants.CURRENT_PASSWORD_FIELD
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.designsystem.components.SectionCard
import com.fausto.designsystem.components.TextFieldDialog
import com.fausto.texts.R

@Composable
fun EditAccountScreen(
    modifier: Modifier = Modifier,
    uiState: EditAccountUIState,
    onBackButtonAction: () -> Unit,
    setShowConfirmDialog: () -> Unit,
    onUpdateCredentials: () -> Unit,
    updateCurrentEmailInput: (String) -> Unit,
    updateCurrentPasswordInput: (String) -> Unit,
    changeCurrentPasswordVisibility: () -> Unit,
    updateNewPasswordInput: (String) -> Unit,
    changeNewPasswordVisibility: () -> Unit,
    updateConfirmNewPasswordInput: (String) -> Unit,
    changeConfirmNewPasswordVisibility: () -> Unit,
) {
    LoadingOverlay(
        isContentDisabled = uiState.isLoading
    ) {
        Column(modifier = modifier.padding(8.dp)) {
            IconBackButton(backButtonAction = onBackButtonAction)
            Text("Update your data")
            Spacer(modifier.height(24.dp))
            if (uiState.isLoading) LoadingState()
            if (uiState.errorMessage.isNotBlank()) ErrorState(uiState.errorMessage)
            if (uiState.isSuccess == true) SuccessState(uiState.successMessage)
            SectionCard(
                onClick = {},
                primaryIcon = Icons.Default.Email,
                primaryIconContentDescription = stringResource(R.string.edit_account_email_icon),
                secondaryIcon = Icons.Default.ChevronRight,
                secondaryIconContentDescription = stringResource(R.string.edit_forward_navigation_account_icon),
                description = "Change email"
            )
            Spacer(modifier.height(12.dp))
            SectionCard(
                onClick = {},
                primaryIcon = Icons.Default.Lock,
                primaryIconContentDescription = stringResource(R.string.edit_account_password_icon),
                secondaryIcon = Icons.Default.ChevronRight,
                secondaryIconContentDescription = stringResource(R.string.edit_forward_navigation_account_icon),
                description = "Change password"
            )
//            SetForms(
//                setShowConfirmDialog = setShowConfirmDialog,
//                updateCurrentEmailInput = updateCurrentEmailInput,
//                currentEmail = uiState.currentEmail,
//                userEmailInput = uiState.inputNewEmail,
//                emailFormErrorMessage = uiState.formState.getErrorMessage(NEW_EMAIL_FIELD),
//                updateNewPasswordInput = updateNewPasswordInput,
//                userNewPasswordInput = uiState.inputNewPassword,
//                newPasswordFormErrorMessage = uiState.formState.getErrorMessage(
//                    NEW_PASSWORD_FIELD
//                ),
//                isNewPasswordVisible = uiState.isNewPasswordVisible,
//                changeNewPasswordVisibility = changeNewPasswordVisibility,
//                updateConfirmNewPasswordInput = updateConfirmNewPasswordInput,
//                userConfirmNewPasswordInput = uiState.inputConfirmNewPassword,
//                userConfirmNewPasswordFormErrorMessage = uiState.formState.getErrorMessage(
//                    CONFIRM_NEW_PASSWORD
//                ),
//                isConfirmNewPasswordVisible = uiState.isConfirmNewPasswordVisible,
//                changeConfirmNewPasswordVisibility = changeConfirmNewPasswordVisibility,
//            )
            if (uiState.showConfirmDialog) {
                TextFieldDialog(
                    onDismissRequest = {
                        setShowConfirmDialog()
                    },
                    userInput = uiState.inputCurrentPassword,
                    updateUserInput = updateCurrentPasswordInput,
                    message = "We need your password in order to proceed",
                    supportingText = uiState.formState.getErrorMessage(CURRENT_PASSWORD_FIELD),
                    confirmButtonAction = { onUpdateCredentials() },
                    dismissButtonAction = { setShowConfirmDialog() },
                    isPasswordTextField = true,
                    isPasswordVisible = uiState.isCurrentPasswordVisible,
                    togglePasswordVisibility = changeCurrentPasswordVisibility,
                    errorMessage = uiState.dialogErrorMessage,
                    isContentDisabled = uiState.isLoading,
                )
            }
        }
    }
}

@Composable
private fun LoadingState() {
    IndeterminateCircularIndicator()
}

@Composable
private fun ErrorState(errorMessage: String) {
    Text(errorMessage)
}

@Composable
private fun SuccessState(successMessage: String) {
    Text("Success")
    Text(successMessage)
}

@Composable
private fun SetForms(
    setShowConfirmDialog: () -> Unit,
    updateCurrentEmailInput: (String) -> Unit,
    currentEmail: String,
    userEmailInput: String,
    emailFormErrorMessage: String?,
    updateNewPasswordInput: (String) -> Unit,
    userNewPasswordInput: String,
    newPasswordFormErrorMessage: String?,
    isNewPasswordVisible: Boolean,
    changeNewPasswordVisibility: () -> Unit,
    updateConfirmNewPasswordInput: (String) -> Unit,
    userConfirmNewPasswordInput: String,
    userConfirmNewPasswordFormErrorMessage: String?,
    isConfirmNewPasswordVisible: Boolean,
    changeConfirmNewPasswordVisibility: () -> Unit,
) {
    Text("Your email:")
    Text(currentEmail)
    Spacer(Modifier.height(12.dp))
    RegularOutlinedTextField(
        onValueChange = { updateCurrentEmailInput(it) },
        userInput = userEmailInput,
        supportingText = emailFormErrorMessage
    )
    Spacer(Modifier.height(24.dp))
    Text("New password")
    PasswordOutlinedTextField(
        userInput = userNewPasswordInput,
        onValueChange = { updateNewPasswordInput(it) },
        supportingText = newPasswordFormErrorMessage,
        passwordVisible = isNewPasswordVisible,
    ) { changeNewPasswordVisibility() }
    Spacer(Modifier.height(12.dp))
    Text("Confirm new password")
    PasswordOutlinedTextField(
        onValueChange = { updateConfirmNewPasswordInput(it) },
        userInput = userConfirmNewPasswordInput,
        supportingText = userConfirmNewPasswordFormErrorMessage,
        passwordVisible = isConfirmNewPasswordVisible
    ) { changeConfirmNewPasswordVisibility() }
    Spacer(Modifier.height(24.dp))
    Button(onClick = {
        setShowConfirmDialog()
    }, content = { Text("Update, lets go!!") })
}