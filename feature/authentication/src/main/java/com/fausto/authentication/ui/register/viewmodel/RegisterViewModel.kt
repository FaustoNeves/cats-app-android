package com.fausto.authentication.ui.register.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.RegisterUseCase
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterViewState
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterViewStateError
import com.fausto.common.constants.EMAIL_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.constants.VALIDATION_ERROR
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FormState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(private val registerUseCase: RegisterUseCase) :
    ViewModel() {

    private val _registerViewState: MutableStateFlow<RegisterViewState> = MutableStateFlow(
        RegisterViewState()
    )
    val registerViewState: StateFlow<RegisterViewState> = _registerViewState

    private val _formState: MutableStateFlow<FormState> = MutableStateFlow(FormState())
    val formState: StateFlow<FormState> = _formState

    var emailInput by mutableStateOf("")
        private set

    fun updateEmailInput(input: String) {
        clearFormError(EMAIL_FIELD)
        emailInput = input
    }

    var passwordInput by mutableStateOf("")
        private set

    fun updatePasswordInput(input: String) {
        clearFormError(PASSWORD_FIELD)
        passwordInput = input
    }

    var passwordVisible by mutableStateOf(false)
        private set

    fun togglePasswordVisibility(isPasswordVisible: Boolean) {
        passwordVisible = !isPasswordVisible
    }

    private fun clearFormError(field: String) {
        _formState.update { FormState(it.formFieldErrors.filter { formFieldError -> formFieldError.key != field }) }
        _registerViewState.update { it.copy(error = null) }
    }

    fun register(email: String, password: String) {
        _registerViewState.update { it.copy(isLoading = true, successMessage = null, error = null) }
        viewModelScope.launch {
            when (val response = registerUseCase.register(email, password)) {
                is ResultWrapper.Success -> {
                    _registerViewState.update {
                        it.copy(
                            isLoading = false, successMessage = response.data.message, error = null
                        )
                    }
                }

                is ResultWrapper.Error -> {
                    _registerViewState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = null,
                            error = RegisterViewStateError(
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
}