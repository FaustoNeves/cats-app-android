package com.fausto.authentication.ui.resetpassword.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.ResetPasswordUseCase
import com.fausto.authentication.ui.resetpassword.viewmodel.viewstate.ResetPasswordUIChannel
import com.fausto.authentication.ui.resetpassword.viewmodel.viewstate.ResetPasswordUIState
import com.fausto.common.constants.CONFIRM_PASSWORD_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.constants.VALIDATION_ERROR
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FINISH_COUNTDOWN
import com.fausto.common.state.FormState
import com.fausto.common.state.ONE_SECOND_IN_MILLISECONDS
import com.fausto.common.state.SCREEN_REDIRECTION_TIME_IN_SECONDS
import com.fausto.common.state.TimerState
import com.fausto.deeplink.ResetPasswordKey
import com.fausto.persistence.repository.TokenRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = ResetPasswordViewModel.Factory::class)
class ResetPasswordViewModel @AssistedInject constructor(
    @Assisted private val navKey: ResetPasswordKey,
    private val resetPasswordUseCase: ResetPasswordUseCase,
    private val tokenRepository: TokenRepository
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(resetPasswordKey: ResetPasswordKey): ResetPasswordViewModel
    }

    private val _resetPasswordUIState: MutableStateFlow<ResetPasswordUIState> = MutableStateFlow(
        ResetPasswordUIState()
    )
    val resetPasswordUIState: StateFlow<ResetPasswordUIState> = _resetPasswordUIState

    fun updatePasswordInput(input: String) {
        clearFormError(PASSWORD_FIELD)
        _resetPasswordUIState.update {
            it.copy(passwordInput = input)
        }
    }

    fun updateConfirmPasswordInput(input: String) {
        clearFormError(CONFIRM_PASSWORD_FIELD)
        _resetPasswordUIState.update {
            it.copy(confirmPasswordInput = input)
        }
    }

    fun togglePasswordVisibility() {
        _resetPasswordUIState.update {
            it.copy(isPasswordVisible = !it.isPasswordVisible)
        }
    }

    fun toggleConfirmPasswordVisibility() {
        _resetPasswordUIState.update {
            it.copy(isConfirmPasswordVisible = !it.isConfirmPasswordVisible)
        }
    }

    private fun clearFormError(field: String) {
        if (_resetPasswordUIState.value.formState.hasError(field)) {
            _resetPasswordUIState.update {
                it.copy(
                    formState = FormState(
                        it.formState.clearFormError(
                            field
                        )
                    )
                )
            }
            _resetPasswordUIState.update { it.copy(errorMessage = null) }
        }
    }

    fun resetPassword() {
        viewModelScope.launch {
            _resetPasswordUIState.update { it.copy(isLoading = true) }
            when (val response = resetPasswordUseCase.resetPassword(
                token = navKey.token,
                newPassword = _resetPasswordUIState.value.passwordInput,
                confirmPassword = _resetPasswordUIState.value.confirmPasswordInput
            )) {
                is ResultWrapper.Error -> {
                    _resetPasswordUIState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = null,
                            errorMessage = response.message
                        )
                    }
                    if (response.code.equals(VALIDATION_ERROR) && response.formFieldErrorMessage.isNotEmpty()) {
                        _resetPasswordUIState.update {
                            it.copy(
                                formState = FormState(response.formFieldErrorMessage.associate { formFieldErrorMessage ->
                                    formFieldErrorMessage.field to formFieldErrorMessage.description
                                })
                            )
                        }
                    }
                }

                is ResultWrapper.Success -> {
//                    tokenRepository.saveToken(response.data.accessToken)
                    _resetPasswordUIState.update {
                        it.copy(
                            isLoading = false, successMessage = response.data.message
                        )
                    }
                    startCountdownToRedirectToAccount()
                }
            }
        }
    }

    private fun startCountdownToRedirectToAccount() {
        viewModelScope.launch {
            var currentCooldown = SCREEN_REDIRECTION_TIME_IN_SECONDS
            while (currentCooldown >= FINISH_COUNTDOWN) {
                _resetPasswordUIState.update { it.copy(timerState = TimerState(currentCountdown = currentCooldown)) }
                currentCooldown--
                delay(ONE_SECOND_IN_MILLISECONDS)
            }
            _resetPasswordUIState.value.resetPasswordUIChannel.send(
                ResetPasswordUIChannel.DisplayResetPasswordNotification
            )
        }
    }
}