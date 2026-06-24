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
import com.fausto.common.state.FormState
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
        clearFormFieldError(PASSWORD_FIELD)
        _resetPasswordUIState.update {
            it.copy(passwordInput = input)
        }
    }

    fun updateConfirmPasswordInput(input: String) {
        clearFormFieldError(CONFIRM_PASSWORD_FIELD)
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

    private fun clearFormFieldError(field: String) {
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
                    tokenRepository.saveToken(response.data.accessToken)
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
            var countdown = _resetPasswordUIState.value.countdownStartsAt
            while (_resetPasswordUIState.value.countdownEndsAt < _resetPasswordUIState.value.countdownStartsAt) {
                delay(1000)
                _resetPasswordUIState.update { it.copy(countdownStartsAt = countdown) }
                countdown--
            }
            _resetPasswordUIState.value.resetPasswordUIChannel.send(
                ResetPasswordUIChannel.DisplayResetPasswordNotification
            )
        }
    }
}