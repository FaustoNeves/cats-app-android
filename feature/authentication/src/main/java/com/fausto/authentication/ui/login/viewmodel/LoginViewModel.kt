package com.fausto.authentication.ui.login.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.LoginUseCase
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginUIChannel
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginUIState
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FormState
import com.fausto.deeplink.LoginKey
import com.fausto.network.BuildConfig.AUTHORIZATION_SERVER_BASE_URL
import com.fausto.network.cats.constants.EMAIL_FIELD
import com.fausto.network.cats.constants.PASSWORD_FIELD
import com.fausto.oauth.domain.usecase.AuthorizationCodeUseCase
import com.fausto.oauth.domain.usecase.TokenExchangeUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = LoginViewModel.Factory::class)
class LoginViewModel @AssistedInject constructor(
    private val loginUseCase: LoginUseCase,
    private val authorizationCodeUseCase: AuthorizationCodeUseCase,
    private val tokenExchangeUseCase: TokenExchangeUseCase,
    @Assisted private val navKey: LoginKey,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(navKey: LoginKey): LoginViewModel
    }

    private val _loginUIState: MutableStateFlow<LoginUIState> = MutableStateFlow(LoginUIState())
    val loginUIState: StateFlow<LoginUIState> = _loginUIState

    init {
        viewModelScope.launch {
//            if (!navKey.authorizationCode.isNullOrEmpty()) requestAccessCode()
            if (navKey.accountVerified) _loginUIState.value.loginUIChannel.send(LoginUIChannel.DisplayAccountVerifiedSnackbar)
            if (navKey.emailChangeSuccess) _loginUIState.value.loginUIChannel.send(LoginUIChannel.DisplayEmailChangeSuccessSnackbar)
        }
    }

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
            _loginUIState.update { it.copy(errorMessageId = null) }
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
                            isLoading = false, isAuthenticated = true, errorMessageId = null
                        )
                    }
                    _loginUIState.value.loginUIChannel.send(LoginUIChannel.NavigateToAccountScreen)
                }

                is ResultWrapper.Error -> {
                    _loginUIState.update {
                        it.copy(
                            isLoading = false, errorMessageId = response.messageId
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

    fun onLoginOAuth() {
        viewModelScope.launch {
            when (val response = authorizationCodeUseCase.authorizationCode(
                AUTHORIZATION_SERVER_BASE_URL
            )) {
                is ResultWrapper.Success -> {
                    _loginUIState.value.loginUIChannel.send(
                        LoginUIChannel.OpenOAuthBrowser(
                            response.data
                        )
                    )
                }

                is ResultWrapper.Error -> {
                    _loginUIState.update { it.copy(errorMessageId = response.messageId) }
                }
            }
        }
    }

//    private fun requestAccessCode(uri: Uri) {
//        val authorizationCode: String? = uri.getQueryParameter("code")
//        val state: String? = uri.getQueryParameter("state")
//        viewModelScope.launch {
//            when (val response =
//                tokenExchangeUseCase.tokenExchange(
//                    authorizationCode = navKey.authorizationCode,
//                    state = navKey.state
//                )) {
//                is ResultWrapper.Success -> {
//                    _loginUIState.update { it.copy(emailInput = "SUCCESSOW!") }
//                }
//
//                is ResultWrapper.Error -> {
//                    _loginUIState.update { it.copy(errorMessageId = response.messageId) }
//                }
//            }
//        }
//    }
}