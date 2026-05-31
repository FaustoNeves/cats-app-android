package com.fausto.authentication.ui.resetpassword.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.ResetPasswordUseCase
import com.fausto.authentication.route.ResetPasswordKey
import com.fausto.authentication.ui.resetpassword.viewmodel.viewstate.ResetPasswordUIState
import com.fausto.common.constants.CONFIRM_PASSWORD_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.constants.VALIDATION_ERROR
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FormState
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = ResetPasswordViewModel.Factory::class)
class ResetPasswordViewModel @AssistedInject constructor(
    @Assisted private val navKey: ResetPasswordKey,
    private val resetPasswordUseCase: ResetPasswordUseCase
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(resetPasswordKey: ResetPasswordKey): ResetPasswordViewModel
    }

    private

    val _resetPasswordUIState: MutableStateFlow<ResetPasswordUIState> = MutableStateFlow(
        ResetPasswordUIState()
    )
    val resetPasswordUIState: StateFlow<ResetPasswordUIState> = _resetPasswordUIState

    private val _formState: MutableStateFlow<FormState> = MutableStateFlow(FormState())
    val formState: StateFlow<FormState> = _formState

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
        if (_formState.value.hasError(field)) {
            _formState.update { FormState(it.clearFormError(field)) }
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
                        _formState.value = FormState(response.formFieldErrorMessage.associate {
                            it.field to it.description
                        })
                    }
                }

                is ResultWrapper.Success -> {
                    _resetPasswordUIState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = response.data.message,
                            errorMessage = null
                        )
                    }
                }
            }
        }
    }
}