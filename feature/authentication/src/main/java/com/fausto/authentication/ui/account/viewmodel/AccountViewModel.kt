package com.fausto.authentication.ui.account.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.DeleteUserProfileUseCase
import com.fausto.authentication.domain.usecase.UpdateUserProfileUseCase
import com.fausto.authentication.domain.usecase.UserProfileUseCase
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIChannel
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIState
import com.fausto.common.constants.CURRENT_PASSWORD_FIELD
import com.fausto.common.constants.NAME_FIELD
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FormState
import com.fausto.persistence.repository.TokenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val userProfileUseCase: UserProfileUseCase,
    private val updateUserProfileUseCase: UpdateUserProfileUseCase,
    private val deleteUserProfileUseCase: DeleteUserProfileUseCase,
    private val tokenRepository: TokenRepository
) : ViewModel() {

    private val _accountUIState = MutableStateFlow(AccountUIState())
    val accountUIState: StateFlow<AccountUIState> = _accountUIState

    init {
        loadUserProfile()
    }

    fun updateNameInput(input: String) {
        clearFormError(NAME_FIELD)
        _accountUIState.update { it.copy(inputUserName = input) }
    }

    fun updatePasswordInput(input: String) {
        clearFormError(CURRENT_PASSWORD_FIELD)
        _accountUIState.update { it.copy(inputPassword = input) }
    }

    fun setShowAlertDialogForNamingSetState() {
        _accountUIState.update { it.copy(alertDialogForNamingSetState = !it.alertDialogForNamingSetState) }
    }

    fun setShowDialogForDeleteAccountState() {
        _accountUIState.update { it.copy(dialogForDeleteAccountState = !it.dialogForDeleteAccountState) }
    }

    fun togglePasswordVisibility() {
        _accountUIState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun clearNameInput() {
        _accountUIState.update { it.copy(inputUserName = it.userName ?: "") }
    }

    fun clearPasswordInput() {
        _accountUIState.update { it.copy(inputPassword = "") }
    }

    private fun clearFormError(field: String) {
        if (_accountUIState.value.formState.hasError(field)) {
            _accountUIState.update {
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

    fun loadUserProfile() {
        viewModelScope.launch {
            _accountUIState.update { it.copy(isLoading = true) }
            when (val response = userProfileUseCase.userProfile()) {
                is ResultWrapper.Success -> {
                    _accountUIState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = null,
                            isSuccess = true,
                            userEmail = response.data.email,
                            userName = response.data.name,
                            inputUserName = response.data.name ?: ""
                        )
                    }
                }

                is ResultWrapper.Error -> {
                    _accountUIState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = response.message,
                            isSuccess = false,
                            userEmail = null,
                            userName = null
                        )
                    }
                }
            }
        }
    }

    fun updateUserProfile() {
        viewModelScope.launch {
            _accountUIState.update {
                it.copy(
                    isDialogDisabled = true, formState = FormState(), errorMessageInDialog = null
                )
            }
            when (val response =
                updateUserProfileUseCase.updateUserProfileUseCase(_accountUIState.value.inputUserName)) {
                is ResultWrapper.Success -> {
                    _accountUIState.update {
                        it.copy(
                            isDialogDisabled = false, alertDialogForNamingSetState = false
                        )
                    }
                    loadUserProfile()
                }

                is ResultWrapper.Error -> {
                    if (response.formFieldErrorMessage.isNotEmpty()) _accountUIState.update {
                        it.copy(
                            isDialogDisabled = false, formState = FormState(
                                formFieldErrors = response.formFieldErrorMessage.associate { formFieldErrorMessage -> formFieldErrorMessage.field to formFieldErrorMessage.description })
                        )
                    }
                    else _accountUIState.update { it.copy(errorMessageInDialog = response.message) }
                }
            }
        }
    }

    fun deleteAccount() {
        viewModelScope.launch {
            _accountUIState.update {
                it.copy(
                    isDialogDisabled = true, formState = FormState(), errorMessageInDialog = null
                )
            }
            when (val response =
                deleteUserProfileUseCase.deleteUserProfile(currentPassword = _accountUIState.value.inputPassword)) {
                is ResultWrapper.Success -> {
                    tokenRepository.clearToken()
                    _accountUIState.value.accountUIChannel.send(AccountUIChannel.NavigateToLoginScreen)
                }

                is ResultWrapper.Error -> {
                    _accountUIState.update { it.copy(isDialogDisabled = false) }
                    if (response.formFieldErrorMessage.isNotEmpty()) _accountUIState.update {
                        it.copy(
                            formState = FormState(formFieldErrors = response.formFieldErrorMessage.associate { formFieldErrorMessage ->
                                formFieldErrorMessage.field to formFieldErrorMessage.description
                            })
                        )
                    }
                    else _accountUIState.update { it.copy(errorMessageInDialog = response.message) }
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            tokenRepository.clearToken()
            _accountUIState.value.accountUIChannel.send(AccountUIChannel.NavigateToLoginScreen)
        }
    }
}