package com.fausto.authentication.ui.register.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.RegisterUseCase
import com.fausto.authentication.domain.usecase.ResendVerificationUseCase
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterUIState
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterUIStateError
import com.fausto.common.constants.EMAIL_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.constants.VALIDATION_ERROR
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FormState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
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

    private val _formState: MutableStateFlow<FormState> = MutableStateFlow(FormState())
    val formState: StateFlow<FormState> = _formState

    fun updateEmailInput(input: String) {
        clearFormError(EMAIL_FIELD)
        _registerViewState.update { it.copy(emailInput = input) }
    }

    fun updatePasswordInput(input: String) {
        clearFormError(PASSWORD_FIELD)
        _registerViewState.update { it.copy(passwordInput = input) }
    }

    fun togglePasswordVisibility() {
        _registerViewState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    private fun clearFormError(field: String) {
        _formState.update { FormState(it.formFieldErrors.filter { formFieldError -> formFieldError.key != field }) }
        _registerViewState.update { it.copy(error = null) }
    }

    private fun startCooldown() {
        var cooldown = _registerViewState.value.resendEmailCooldown
        viewModelScope.launch {
            while (cooldown >= 0) {
                async {
                    Log.e("cooldown", "$cooldown")
                    delay(1000)
                    _registerViewState.update {
                        it.copy(resendEmailCooldown = cooldown)
                    }
                    cooldown--
                }.await()
            }
            Log.e("cooldown", "finish")
        }
    }

    fun register(email: String, password: String) {
        _registerViewState.update {
            it.copy(
                isLoading = true, successMessage = null, error = null
            )
        }
        viewModelScope.launch {
            when (val response = registerUseCase.register(email, password)) {
                is ResultWrapper.Success -> {
                    _registerViewState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = response.data.message,
                            isRegisteredSuccess = true,
                            error = null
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
                            error = RegisterUIStateError(
                                response.code, response.message
                            )
                        )
                    }
                    if (response.code.equals(VALIDATION_ERROR) && response.formFieldErrorMessage.isNotEmpty()) {
                        _formState.value = FormState(response.formFieldErrorMessage.associate {
                            it.field to it.description
                        })
                    }
                }
            }
        }
    }

    fun resendVerificationEmail(email: String) {
        _registerViewState.update {
            it.copy(
                isLoading = true, successMessage = null, error = null
            )
        }
        viewModelScope.launch {
            when (val response = resendVerificationUseCase.resendVerification((email))) {
                is ResultWrapper.Success -> {
                    _registerViewState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = response.data.message,
                            isResendVerificationSuccess = false,
                        )
                    }
                }

                is ResultWrapper.Error -> {
                    _registerViewState.update {
                        it.copy(
                            isLoading = false,
                            isResendVerificationSuccess = false,
                            error = RegisterUIStateError(response.code, response.message)
                        )
                    }
                }
            }
        }
    }
}