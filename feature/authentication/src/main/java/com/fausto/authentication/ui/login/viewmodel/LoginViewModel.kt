package com.fausto.authentication.ui.login.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.LoginUseCase
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginUIState
import com.fausto.common.result.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(private val loginUseCase: LoginUseCase) : ViewModel() {

    private val _loginUIState: MutableStateFlow<LoginUIState> = MutableStateFlow(LoginUIState())
    val loginUIState: StateFlow<LoginUIState> = _loginUIState

    fun updateEmailInput(input: String) {
        _loginUIState.update { it.copy(emailInput = input) }
    }

    fun updatePasswordInput(input: String) {
        _loginUIState.update { it.copy(passwordInput = input) }
    }

    fun togglePasswordVisibility() {
        _loginUIState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun login() {
        _loginUIState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val email = _loginUIState.value.emailInput
            val password = _loginUIState.value.passwordInput
            when (val response = loginUseCase.login(email, password)) {
                is ResultWrapper.Success -> {
                    _loginUIState.update {
                        it.copy(
                            isLoading = false,
                        )
                    }
                }

                is ResultWrapper.Error -> {
                    _loginUIState.update {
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

    /**Method to validate token, remove later*/
    fun getToken() {
        viewModelScope.launch {
            loginUseCase.displayAccessToken().collect { accessToken ->
                _loginUIState.update {
                    it.copy(successMessage = accessToken)
                }
            }
        }
    }
}