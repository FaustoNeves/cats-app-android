package com.fausto.authentication.ui.register.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.RegisterUseCase
import com.fausto.authentication.domain.usecase.ResendVerificationUseCase
import com.fausto.authentication.ui.register.viewmodel.viewstate.RESEND_VERIFICATION_COOLDOWN
import com.fausto.authentication.ui.register.viewmodel.viewstate.RESEND_VERIFICATION_STARTS_AT
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterUIState
import com.fausto.authentication.ui.register.viewmodel.viewstate.ResendVerificationUIState
import com.fausto.common.constants.CONFIRM_PASSWORD_FIELD
import com.fausto.common.constants.EMAIL_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.constants.VALIDATION_ERROR
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FormState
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

    private fun startCooldown() {
        _registerViewState.update {
            it.copy(
                resendVerificationUIState = it.resendVerificationUIState.copy(
                    isResendingInProgress = true
                )
            )
        }
        var cooldown = _registerViewState.value.resendVerificationUIState.resendVerificationCooldown
        viewModelScope.launch {
            while (cooldown >= _registerViewState.value.resendVerificationUIState.resendVerificationStartsAt) {
                _registerViewState.update {
                    it.copy(
                        resendVerificationUIState = ResendVerificationUIState(
                            resendVerificationCooldown = cooldown
                        )
                    )
                }
                cooldown--
                delay(1000)
            }
            _registerViewState.update {
                it.copy(
                    resendVerificationUIState = it.resendVerificationUIState.copy(
                        isResendingInProgress = false
                    )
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
                    startCooldown()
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
                resendVerificationUIState = it.resendVerificationUIState.copy(
                    resendVerificationCooldown = RESEND_VERIFICATION_COOLDOWN,
                    resendVerificationStartsAt = RESEND_VERIFICATION_STARTS_AT
                )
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
                    startCooldown()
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