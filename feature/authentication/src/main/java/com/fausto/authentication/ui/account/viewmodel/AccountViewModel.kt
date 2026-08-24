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
import com.fausto.common.constants.INVALID_PASSWORD
import com.fausto.common.constants.NAME_FIELD
import com.fausto.common.constants.TOKEN_EXPIRED
import com.fausto.common.constants.USER_NOT_FOUND
import com.fausto.common.constants.VALIDATION_ERROR
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FINISH_COUNTDOWN
import com.fausto.common.state.FormState
import com.fausto.common.state.ONE_SECOND_IN_MILLISECONDS
import com.fausto.common.state.SCREEN_REDIRECTION_TIME_IN_SECONDS
import com.fausto.common.state.TimerState
import com.fausto.deeplink.AccountKey
import com.fausto.persistence.repository.TokenRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = AccountViewModel.Factory::class)
class AccountViewModel @AssistedInject constructor(
    private val userProfileUseCase: UserProfileUseCase,
    private val updateUserProfileUseCase: UpdateUserProfileUseCase,
    private val deleteUserProfileUseCase: DeleteUserProfileUseCase,
    private val tokenRepository: TokenRepository,
    @Assisted private val navKey: AccountKey
) : ViewModel() {

    @AssistedFactory
    fun interface Factory {
        fun create(navKey: AccountKey): AccountViewModel
    }

    private val _accountUIState = MutableStateFlow(AccountUIState())
    val accountUIState: StateFlow<AccountUIState> = _accountUIState

    init {
        loadUserProfile()
        viewModelScope.launch {
            if (navKey.emailChangeSuccess) _accountUIState.value.accountUIChannel.send(
                AccountUIChannel.DisplayEmailChangeSuccessSnackbar
            )
        }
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
        _accountUIState.update { it.copy(namingSetAlertDialogVisible = !it.namingSetAlertDialogVisible) }
    }

    fun setShowDialogForDeleteAccountState() {
        _accountUIState.update { it.copy(deleteAccountAlertDialogVisible = !it.deleteAccountAlertDialogVisible) }
    }

    fun togglePasswordVisibility() {
        _accountUIState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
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

    private fun loadUserProfile() {
        viewModelScope.launch {
            _accountUIState.update { it.copy(isLoading = true) }
            when (val response = userProfileUseCase.userProfile()) {
                is ResultWrapper.Success -> {
                    _accountUIState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = null,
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
                    isDialogEnabled = true, formState = FormState(), errorMessageInDialog = null
                )
            }
            when (val response =
                updateUserProfileUseCase.updateUserProfileUseCase(_accountUIState.value.inputUserName)) {
                is ResultWrapper.Success -> {
                    _accountUIState.update {
                        it.copy(
                            isDialogEnabled = false, namingSetAlertDialogVisible = false
                        )
                    }
                    loadUserProfile()
                }

                is ResultWrapper.Error -> {
                    _accountUIState.update {
                        it.copy(
                            isDialogEnabled = false,
                        )
                    }
                    when (response.code) {
                        TOKEN_EXPIRED -> {
                            _accountUIState.update {
                                it.copy(
                                    errorType = AccountErrorType.TOKEN_EXPIRED,
                                    errorMessage = response.message,
                                    namingSetAlertDialogVisible = false,
                                )
                            }
                        }

                        USER_NOT_FOUND -> {
                            _accountUIState.update {
                                it.copy(
                                    errorType = AccountErrorType.USER_NOT_FOUND,
                                    errorMessage = response.message,
                                    namingSetAlertDialogVisible = false
                                )
                            }
                        }

                        VALIDATION_ERROR -> {
                            _accountUIState.update {
                                it.copy(
                                    errorType = null,
                                    errorMessageInDialog = if (response.formFieldErrorMessage.isEmpty()) response.message else null,
                                    formState = FormState(formFieldErrors = response.formFieldErrorMessage.associate { formFieldErrorMessage ->
                                        formFieldErrorMessage.field to formFieldErrorMessage.description
                                    })
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    fun deleteAccount() {
        viewModelScope.launch {
            _accountUIState.update {
                it.copy(
                    isDialogEnabled = true, formState = FormState(), errorMessageInDialog = null
                )
            }
            when (val response =
                deleteUserProfileUseCase.deleteUserProfile(currentPassword = _accountUIState.value.inputPassword)) {
                is ResultWrapper.Success -> {
                    _accountUIState.update {
                        it.copy(
                            isProfileAvailable = false,
                            isAccountDeleted = true,
                            deleteAccountAlertDialogVisible = false
                        )
                    }
                    startCountdown().join()
                    tokenRepository.clearToken()
                }

                is ResultWrapper.Error -> {
                    _accountUIState.update { it.copy(isDialogEnabled = false) }
                    when (response.code) {
                        TOKEN_EXPIRED -> {
                            _accountUIState.update {
                                it.copy(
                                    errorType = AccountErrorType.TOKEN_EXPIRED,
                                    errorMessage = response.message,
                                    deleteAccountAlertDialogVisible = false,
                                )
                            }
                        }

                        USER_NOT_FOUND -> {
                            _accountUIState.update {
                                it.copy(
                                    errorType = AccountErrorType.USER_NOT_FOUND,
                                    errorMessage = response.message,
                                    deleteAccountAlertDialogVisible = false,
                                )
                            }
                        }

                        VALIDATION_ERROR -> {
                            _accountUIState.update {
                                it.copy(
                                    errorType = null,
                                    formState = FormState(formFieldErrors = response.formFieldErrorMessage.associate { formFieldErrorMessage ->
                                        formFieldErrorMessage.field to formFieldErrorMessage.description
                                    }),
                                )
                            }
                        }

                        INVALID_PASSWORD -> {
                            _accountUIState.update {
                                it.copy(
                                    errorType = null, errorMessageInDialog = response.message
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    fun startCountdown(): Job {
        return viewModelScope.launch {
            var currentCountdown = SCREEN_REDIRECTION_TIME_IN_SECONDS
            _accountUIState.value.timerState.currentCountdown = currentCountdown
            while (currentCountdown > FINISH_COUNTDOWN) {
                _accountUIState.update { it.copy(timerState = TimerState(currentCountdown = currentCountdown)) }
                currentCountdown--
                delay(ONE_SECOND_IN_MILLISECONDS)
            }
        }
    }

    fun onLogout() {
        viewModelScope.launch {
            tokenRepository.clearToken()
        }
    }

    fun onCloseDialog() {
        _accountUIState.update {
            it.copy(
                errorType = null,
                errorMessage = null,
                errorMessageInDialog = null,
                inputUserName = it.userName ?: "",
                inputPassword = "",
                formState = FormState(),
            )
        }
    }
}