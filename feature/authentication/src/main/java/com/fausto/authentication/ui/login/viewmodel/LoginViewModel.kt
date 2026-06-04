package com.fausto.authentication.ui.login.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.LoginUseCase
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginRedirectionUIState
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginUIState
import com.fausto.common.constants.EMAIL_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FormState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _loginUIState: MutableStateFlow<LoginUIState> = MutableStateFlow(LoginUIState())
    val loginUIState: StateFlow<LoginUIState> = _loginUIState

    private val _loginRedirectionUIState = Channel<LoginRedirectionUIState>()
    val loginRedirectionUIState = _loginRedirectionUIState.receiveAsFlow()

    fun updateEmailInput(input: String) {
        clearFormError(EMAIL_FIELD)
        _loginUIState.update { it.copy(emailInput = input) }
    }

    fun updatePasswordInput(input: String) {
        clearFormError(PASSWORD_FIELD)
        _loginUIState.update { it.copy(passwordInput = input) }
    }

    private fun clearFormError(field: String) {
        if (_loginUIState.value.formState.hasError(field)) {
            _loginUIState.update {
                it.copy(
                    formState = FormState(
                        formFieldErrors = it.formState.clearFormError(
                            field
                        )
                    )
                )
            }
            _loginUIState.update { it.copy(errorMessage = null) }
        }
    }

    fun togglePasswordVisibility() {
        _loginUIState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun login() {
        viewModelScope.launch {
            _loginUIState.update { it.copy(isLoading = true) }
            val email = _loginUIState.value.emailInput
            val password = _loginUIState.value.passwordInput
            when (val response = loginUseCase.login(email, password)) {
                is ResultWrapper.Success -> {
                    _loginUIState.update {
                        it.copy(
                            isLoading = false, isAuthenticated = true, errorMessage = null
                        )
                    }
                    _loginRedirectionUIState.send(LoginRedirectionUIState.NavigateToAccountScreen)
                }

                is ResultWrapper.Error -> {
                    _loginUIState.update {
                        it.copy(
                            isLoading = false, errorMessage = response.message
                        )
                    }
                    if (response.formFieldErrorMessage.isNotEmpty()) {
                        _loginUIState.update {
                            it.copy(formState = FormState(formFieldErrors = response.formFieldErrorMessage.associate { formFieldErrorMessage ->
                                formFieldErrorMessage.field to formFieldErrorMessage.description
                            }))
                        }
                    }
                }
            }
        }
    }
}