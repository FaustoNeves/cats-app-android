package com.fausto.authentication.ui.changepassword.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.UpdatePasswordUseCase
import com.fausto.authentication.ui.changepassword.viewmodel.viewstate.ChangePasswordUIState
import com.fausto.common.constants.CONFIRM_PASSWORD_FIELD
import com.fausto.common.constants.CURRENT_PASSWORD_FIELD
import com.fausto.common.constants.NEW_PASSWORD_FIELD
import com.fausto.common.constants.TOKEN_EXPIRED
import com.fausto.common.constants.USER_NOT_FOUND
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FINISH_COUNTDOWN
import com.fausto.common.state.FormState
import com.fausto.common.state.ONE_SECOND_IN_MILLISECONDS
import com.fausto.common.state.SCREEN_REDIRECTION_TIME_IN_SECONDS
import com.fausto.common.state.TimerState
import com.fausto.persistence.repository.TokenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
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
            CONFIRM_PASSWORD_FIELD -> _changePasswordUIState.update {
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
            CONFIRM_PASSWORD_FIELD -> _changePasswordUIState.update {
                it.copy(
                    isConfirmNewPasswordVisible = !it.isConfirmNewPasswordVisible
                )
            }
        }
    }

    private fun clearFormError(field: String) {
        _changePasswordUIState.update {
            it.copy(
                formState = FormState(
                    formFieldErrors = it.formState.clearFormError(
                        field
                    )
                )
            )
        }
    }

    fun changePassword() {
        viewModelScope.launch {
            when (val response = updatePasswordUseCase.updatePassword(
                currentPassword = _changePasswordUIState.value.currentPasswordInput,
                newPassword = _changePasswordUIState.value.newPasswordInput,
                confirmNewPassword = _changePasswordUIState.value.confirmNewPasswordInput
            )) {
                is ResultWrapper.Success -> {
                    _changePasswordUIState.update { it.copy(successMessage = response.data.message) }
                }

                is ResultWrapper.Error -> {
                    when (response.code) {
                        TOKEN_EXPIRED, USER_NOT_FOUND -> {
                            _changePasswordUIState.update {
                                it.copy(
                                    errorMessage = response.message, errorDialogVisible = true
                                )
                            }
                        }

                        else -> {
                            _changePasswordUIState.update {
                                it.copy(
                                    errorMessage = response.message
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    fun startCountdown() {
        viewModelScope.launch {
            _changePasswordUIState.update {
                it.copy(
                    timerState = TimerState(
                        currentCountdown = SCREEN_REDIRECTION_TIME_IN_SECONDS
                    )
                )
            }
            while (_changePasswordUIState.value.timerState.currentCountdown > FINISH_COUNTDOWN) {
                _changePasswordUIState.update {
                    it.copy(timerState = TimerState(currentCountdown = it.timerState.currentCountdown--))
                }
                delay(ONE_SECOND_IN_MILLISECONDS)
            }
        }
    }

    fun clearSession() {
        viewModelScope.launch {
            tokenRepository.clearToken()
        }
    }
}