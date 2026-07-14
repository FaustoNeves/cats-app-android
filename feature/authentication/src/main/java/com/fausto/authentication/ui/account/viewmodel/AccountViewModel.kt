package com.fausto.authentication.ui.account.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.DeleteUserProfileUseCase
import com.fausto.authentication.domain.usecase.UpdateUserProfileUseCase
import com.fausto.authentication.domain.usecase.UserProfileUseCase
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountErrorType
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIChannel
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIState
import com.fausto.common.constants.CURRENT_PASSWORD_FIELD
import com.fausto.common.constants.NAME_FIELD
import com.fausto.common.constants.TOKEN_EXPIRED
import com.fausto.common.constants.USER_NOT_FOUND
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FormState
import com.fausto.persistence.repository.TokenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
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
        _accountUIState.update { it.copy(alertDialogForDeleteAccountState = !it.alertDialogForDeleteAccountState) }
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
                            errorMessage = "",
                            isProfileAvailable = true,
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
                            isProfileAvailable = false,
                            userEmail = null,
                            userName = null
                        )
                    }
                    when (response.code) {
                        TOKEN_EXPIRED -> {
                            _accountUIState.update { it.copy(errorType = AccountErrorType.TOKEN_EXPIRED) }
                        }

                        USER_NOT_FOUND -> {
                            _accountUIState.update { it.copy(errorType = AccountErrorType.USER_NOT_FOUND) }
                        }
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
                    _accountUIState.update {
                        it.copy(
                            isProfileAvailable = false,
                            isAccountDeleted = true,
                            alertDialogForDeleteAccountState = false
                        )
                    }
                    startCountdown()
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

    fun startCountdown() {
        viewModelScope.launch {
            var currentCountdown = _accountUIState.value.accountDeletedCountdown
            while (currentCountdown > _accountUIState.value.accountDeletedCountdownEnd) {
                _accountUIState.update { it.copy(accountDeletedCountdown = currentCountdown) }
                delay(1000)
                currentCountdown--
            }
        }
    }

    fun navigateToLoginScreen() {
        viewModelScope.launch {
            tokenRepository.clearToken()
            _accountUIState.value.accountUIChannel.send(AccountUIChannel.NavigateToLoginScreen)
        }
    }
}