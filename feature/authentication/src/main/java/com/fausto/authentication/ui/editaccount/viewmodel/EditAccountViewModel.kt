package com.fausto.authentication.ui.editaccount.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.UpdateCredentialsUseCase
import com.fausto.authentication.ui.editaccount.viewmodel.viewstate.EditAccountUIState
import com.fausto.common.constants.CONFIRM_NEW_PASSWORD
import com.fausto.common.constants.CURRENT_PASSWORD_FIELD
import com.fausto.common.constants.NEW_EMAIL_FIELD
import com.fausto.common.constants.NEW_PASSWORD_FIELD
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FormState
import com.fausto.deeplink.EditAccountKey
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = EditAccountViewModel.Factory::class)
class EditAccountViewModel @AssistedInject constructor(
    private val updateCredentialsUseCase: UpdateCredentialsUseCase,
    @Assisted private val navKey: EditAccountKey,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(navKey: EditAccountKey): EditAccountViewModel
    }

    private val _editAccountUIState = MutableStateFlow(EditAccountUIState())
    val editAccountUIState: StateFlow<EditAccountUIState> = _editAccountUIState

    init {
        _editAccountUIState.update { it.copy(currentEmail = navKey.userEmail) }
    }

    fun updateCurrentEmailInput(emailInput: String) {
        clearFormError(NEW_EMAIL_FIELD)
        _editAccountUIState.update { it.copy(inputNewEmail = emailInput) }
    }

    fun updateCurrentPasswordInput(currentPasswordInput: String) {
        clearFormError(CURRENT_PASSWORD_FIELD)
        _editAccountUIState.update { it.copy(inputCurrentPassword = currentPasswordInput) }
    }

    fun changeCurrentPasswordVisibility() {
        _editAccountUIState.update { it.copy(isCurrentPasswordVisible = !it.isCurrentPasswordVisible) }
    }

    fun updateNewPasswordInput(newPasswordInput: String) {
        clearFormError(NEW_PASSWORD_FIELD)
        _editAccountUIState.update { it.copy(inputNewPassword = newPasswordInput) }
    }

    fun changeNewPasswordVisibility() {
        _editAccountUIState.update { it.copy(isNewPasswordVisible = !it.isNewPasswordVisible) }
    }

    fun updateConfirmNewPasswordInput(confirmNewPasswordInput: String) {
        clearFormError(CONFIRM_NEW_PASSWORD)
        _editAccountUIState.update { it.copy(inputConfirmNewPassword = confirmNewPasswordInput) }
    }

    fun changeConfirmNewPasswordVisibility() {
        _editAccountUIState.update { it.copy(isConfirmNewPasswordVisible = !it.isConfirmNewPasswordVisible) }
    }

    fun clearFormError(field: String) {
        if (_editAccountUIState.value.formState.hasError(field)) {
            _editAccountUIState.update {
                it.copy(
                    formState = FormState(
                        formFieldErrors = it.formState.clearFormError(
                            field
                        )
                    )
                )
            }
        }
    }

    fun setShowConfirmDialog() {
        _editAccountUIState.update { it.copy(showConfirmDialog = !it.showConfirmDialog) }
    }

    fun updateCredentials() {
        viewModelScope.launch {
            _editAccountUIState.update { it.copy(isLoading = true) }
            when (val response = updateCredentialsUseCase.updateCredentials(
                newEmail = _editAccountUIState.value.inputNewEmail.ifBlank { null },
                currentPassword = _editAccountUIState.value.inputCurrentPassword,
                newPassword = _editAccountUIState.value.inputNewPassword.ifBlank { null },
                confirmNewPassword = _editAccountUIState.value.inputConfirmNewPassword.ifBlank { null },
            )) {
                is ResultWrapper.Success -> {
                    _editAccountUIState.update {
                        it.copy(
                            isLoading = false, isSuccess = true, dialogErrorMessage = ""
                        )
                    }
                }

                is ResultWrapper.Error -> {
                    _editAccountUIState.update {
                        it.copy(
                            isLoading = false,
                            dialogErrorMessage = response.message,
                            formState = FormState(formFieldErrors = response.formFieldErrorMessage.associate { formFieldErrorMessage -> formFieldErrorMessage.field to formFieldErrorMessage.description })
                        )
                    }
                }
            }
        }
    }
}