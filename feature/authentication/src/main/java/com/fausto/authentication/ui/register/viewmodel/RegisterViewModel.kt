package com.fausto.authentication.ui.register.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.RegisterUseCase
import com.fausto.authentication.domain.usecase.ResendVerificationUseCase
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterUIState
import com.fausto.common.constants.CONFIRM_PASSWORD_FIELD
import com.fausto.common.constants.EMAIL_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.constants.VALIDATION_ERROR
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FINISH_COUNTDOWN
import com.fausto.common.state.FormState
import com.fausto.common.state.ONE_SECOND_IN_MILLISECONDS
import com.fausto.common.state.RESEND_EMAIL_VERIFICATION_IN_SECONDS
import com.fausto.common.state.TimerState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    private val resendVerificationUseCase: ResendVerificationUseCase
) : ViewModel() {

    private val _registerViewState: MutableStateFlow<RegisterUIState> = MutableStateFlow(
        RegisterUIState()
    )
    val registerViewState: StateFlow<RegisterUIState> = _registerViewState

    fun updateEmailInput(input: String) {
        clearFormError(EMAIL_FIELD)
        _registerViewState.update { it.copy(emailInput = input) }
    }

    fun updatePasswordInput(input: String) {
        clearFormError(PASSWORD_FIELD)
        _registerViewState.update { it.copy(passwordInput = input) }
    }

    fun updateConfirmPasswordInput(input: String) {
        clearFormError(CONFIRM_PASSWORD_FIELD)
        _registerViewState.update { it.copy(confirmPasswordInput = input) }
    }

    private fun clearFormError(field: String) {
        if (_registerViewState.value.formState.hasError(field)) {
            _registerViewState.update {
                it.copy(
                    formState = FormState(
                        formFieldErrors = it.formState.clearFormError(
                            field
                        )
                    )
                )
            }
            _registerViewState.update { it.copy(errorMessage = null) }
        }
    }

    fun togglePasswordVisibility() {
        _registerViewState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun toggleConfirmPasswordVisibility() {
        _registerViewState.update { it.copy(isConfirmPasswordVisible = !it.isConfirmPasswordVisible) }
    }

    private fun startCountdown() {
        var currentCooldown = RESEND_EMAIL_VERIFICATION_IN_SECONDS
        viewModelScope.launch {
            while (currentCooldown >= FINISH_COUNTDOWN) {
                _registerViewState.update {
                    it.copy(
                        timerState = TimerState(currentCountdown = currentCooldown)
                    )
                }
                currentCooldown--
                delay(ONE_SECOND_IN_MILLISECONDS)
            }
            _registerViewState.update {
                it.copy(
                    isResendingAvailable = true
                )
            }
        }
    }

    fun register() {
        val email = _registerViewState.value.emailInput
        val password = _registerViewState.value.passwordInput
        val confirmPassword = _registerViewState.value.confirmPasswordInput
        _registerViewState.update {
            it.copy(
                isLoading = true, successMessage = null, errorMessage = null
            )
        }
        viewModelScope.launch {
            when (val response = registerUseCase.register(email, password, confirmPassword)) {
                is ResultWrapper.Success -> {
                    _registerViewState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = response.data.message,
                            isRegisteredSuccess = true,
                            errorMessage = null
                        )
                    }
                    startCountdown()
                }

                is ResultWrapper.Error -> {
                    _registerViewState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = null,
                            isRegisteredSuccess = false,
                            errorMessage = response.message

                        )
                    }
                    if (response.code.equals(VALIDATION_ERROR) && response.formFieldErrorMessage.isNotEmpty()) {
                        _registerViewState.update {
                            it.copy(formState = FormState(response.formFieldErrorMessage.associate { formFieldErrorMessage ->
                                formFieldErrorMessage.field to formFieldErrorMessage.description
                            }))
                        }
                    }
                }
            }
        }
    }

    fun resendVerificationEmail() {
        _registerViewState.update {
            it.copy(
                isLoading = true,
                errorMessage = null,
            )
        }
        viewModelScope.launch {
            when (val response =
                resendVerificationUseCase.resendVerification((_registerViewState.value.emailInput))) {
                is ResultWrapper.Success -> {
                    _registerViewState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = response.data.message,
                        )
                    }
                    startCountdown()
                }

                is ResultWrapper.Error -> {
                    _registerViewState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = null,
                            errorMessage = response.message
                        )
                    }
                }
            }
        }
    }
}