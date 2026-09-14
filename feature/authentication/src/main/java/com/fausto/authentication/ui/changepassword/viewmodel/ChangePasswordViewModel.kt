package com.fausto.authentication.ui.changepassword.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.UpdatePasswordUseCase
import com.fausto.authentication.ui.changepassword.viewmodel.viewstate.AccountErrorType
import com.fausto.authentication.ui.changepassword.viewmodel.viewstate.ChangePasswordUIChannel
import com.fausto.authentication.ui.changepassword.viewmodel.viewstate.ChangePasswordUIState
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FINISH_COUNTDOWN
import com.fausto.common.state.FormState
import com.fausto.common.state.ONE_SECOND_IN_MILLISECONDS
import com.fausto.common.state.SCREEN_REDIRECTION_TIME_IN_SECONDS
import com.fausto.common.state.TimerState
import com.fausto.network.cats.constants.CONFIRM_NEW_PASSWORD_FIELD
import com.fausto.network.cats.constants.CURRENT_PASSWORD_FIELD
import com.fausto.network.cats.constants.INVALID_PASSWORD
import com.fausto.network.cats.constants.NEW_PASSWORD_FIELD
import com.fausto.network.cats.constants.PASSWORD_MISMATCH
import com.fausto.network.cats.constants.TOKEN_EXPIRED
import com.fausto.network.cats.constants.USER_NOT_FOUND
import com.fausto.network.cats.constants.VALIDATION_ERROR
import com.fausto.persistence.repository.TokenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChangePasswordViewModel @Inject constructor(
    private val updatePasswordUseCase: UpdatePasswordUseCase,
    private val tokenRepository: TokenRepository
) : ViewModel() {

    private val _changePasswordUIState: MutableStateFlow<ChangePasswordUIState> =
        MutableStateFlow(ChangePasswordUIState())

    val changePasswordUIState: StateFlow<ChangePasswordUIState> = _changePasswordUIState

    fun updateInput(input: String, field: String) {
        clearFormError(field)
        when (field) {
            CURRENT_PASSWORD_FIELD -> _changePasswordUIState.update { it.copy(currentPasswordInput = input) }
            NEW_PASSWORD_FIELD -> _changePasswordUIState.update { it.copy(newPasswordInput = input) }
            CONFIRM_NEW_PASSWORD_FIELD -> _changePasswordUIState.update {
                it.copy(
                    confirmNewPasswordInput = input
                )
            }
        }
    }

    fun togglePasswordVisibility(field: String) {
        when (field) {
            CURRENT_PASSWORD_FIELD -> _changePasswordUIState.update {
                it.copy(
                    isCurrentPasswordVisible = !it.isCurrentPasswordVisible
                )
            }

            NEW_PASSWORD_FIELD -> _changePasswordUIState.update { it.copy(isNewPasswordVisible = !it.isNewPasswordVisible) }
            CONFIRM_NEW_PASSWORD_FIELD -> _changePasswordUIState.update {
                it.copy(
                    isConfirmNewPasswordVisible = !it.isConfirmNewPasswordVisible
                )
            }
        }
    }

    private fun clearFormError(field: String) {
        _changePasswordUIState.update {
            it.copy(
                errorMessageId = null, formState = FormState(
                    formFieldErrors = it.formState.clearFormError(
                        field
                    )
                )
            )
        }
    }

    fun changePassword() {
        _changePasswordUIState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            when (val response = updatePasswordUseCase.updatePassword(
                currentPassword = _changePasswordUIState.value.currentPasswordInput,
                newPassword = _changePasswordUIState.value.newPasswordInput,
                confirmNewPassword = _changePasswordUIState.value.confirmNewPasswordInput
            )) {
                is ResultWrapper.Success -> {
                    _changePasswordUIState.update {
                        it.copy(
                            isLoading = false,
                            successMessageId = response.data.messageId,
                            errorType = null,
                            errorMessageId = null,
                        )
                    }
                    startCountdown().join()
                    _changePasswordUIState.value.changePasswordUIChannel.send(
                        ChangePasswordUIChannel.NavigateToAccountScreen
                    )
                }

                is ResultWrapper.Error -> {
                    _changePasswordUIState.update { it.copy(isLoading = false) }
                    when (response.code) {
                        TOKEN_EXPIRED, USER_NOT_FOUND -> {
                            _changePasswordUIState.update {
                                it.copy(
                                    errorType = if (response.code == TOKEN_EXPIRED) AccountErrorType.TOKEN_EXPIRED else AccountErrorType.USER_NOT_FOUND,
                                    errorMessageId = response.messageId,
                                    errorDialogVisible = true
                                )
                            }
                        }

                        INVALID_PASSWORD, VALIDATION_ERROR -> {
                            _changePasswordUIState.update {
                                it.copy(
                                    errorType = if (response.code == INVALID_PASSWORD) AccountErrorType.INVALID_PASSWORD else AccountErrorType.VALIDATION_ERROR,
                                    errorMessageId = response.messageId,
                                    formState = FormState(
                                        formFieldErrors = response.formFieldErrorMessage.associate { formFieldErrorMessage -> formFieldErrorMessage.field to formFieldErrorMessage.description })
                                )
                            }
                        }

                        PASSWORD_MISMATCH -> {
                            _changePasswordUIState.update {
                                it.copy(
                                    errorType = AccountErrorType.PASSWORD_MISMATCH,
                                    errorMessageId = response.messageId,
                                    formState = FormState(formFieldErrors = response.formFieldErrorMessage.associate { formFieldErrorMessage -> formFieldErrorMessage.field to formFieldErrorMessage.description })
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    fun startCountdown(): Job = viewModelScope.launch {
        var currentCooldown = SCREEN_REDIRECTION_TIME_IN_SECONDS
        _changePasswordUIState.value.timerState.currentCountdown = currentCooldown
        while (currentCooldown > FINISH_COUNTDOWN) {
            _changePasswordUIState.update {
                it.copy(timerState = TimerState(currentCountdown = currentCooldown))
            }
            currentCooldown--
            delay(ONE_SECOND_IN_MILLISECONDS)
        }
    }

    fun clearSession() {
        viewModelScope.launch {
            tokenRepository.clearToken()
        }
    }
}