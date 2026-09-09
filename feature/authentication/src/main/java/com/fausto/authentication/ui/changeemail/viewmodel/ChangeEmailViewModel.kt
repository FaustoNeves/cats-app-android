package com.fausto.authentication.ui.changeemail.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.UpdateEmailUseCase
import com.fausto.authentication.ui.changeemail.viewmodel.viewstate.AccountErrorType
import com.fausto.authentication.ui.changeemail.viewmodel.viewstate.ChangeEmailUIState
import com.fausto.network.cats.constants.CURRENT_PASSWORD_FIELD
import com.fausto.network.cats.constants.INVALID_PASSWORD
import com.fausto.network.cats.constants.NEW_EMAIL_FIELD
import com.fausto.network.cats.constants.TOKEN_EXPIRED
import com.fausto.network.cats.constants.USER_NOT_FOUND
import com.fausto.network.cats.constants.VALIDATION_ERROR
import com.fausto.common.result.ResultWrapper
import com.fausto.common.state.FINISH_COUNTDOWN
import com.fausto.common.state.FormState
import com.fausto.common.state.ONE_SECOND_IN_MILLISECONDS
import com.fausto.common.state.RESEND_EMAIL_VERIFICATION_IN_SECONDS
import com.fausto.common.state.TimerState
import com.fausto.deeplink.ChangeEmailKey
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

@HiltViewModel(assistedFactory = ChangeEmailViewModel.Factory::class)
class ChangeEmailViewModel @AssistedInject constructor(
    private val updateEmailUseCase: UpdateEmailUseCase,
    private val tokenRepository: TokenRepository,
    @Assisted private val navKey: ChangeEmailKey
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(navKey: ChangeEmailKey): ChangeEmailViewModel
    }

    private val _changeEmailUIState: MutableStateFlow<ChangeEmailUIState> =
        MutableStateFlow(ChangeEmailUIState())

    val changeEmailUIState: StateFlow<ChangeEmailUIState> = _changeEmailUIState

    init {
        _changeEmailUIState.update { it.copy(currentEmail = navKey.userEmail) }
    }

    fun updateEmailInput(input: String) {
        clearFormError(NEW_EMAIL_FIELD)
        _changeEmailUIState.update { it.copy(emailInput = input) }
    }

    fun updatePasswordInput(input: String) {
        clearFormError(CURRENT_PASSWORD_FIELD)
        _changeEmailUIState.update { it.copy(passwordInput = input) }
    }

    fun togglePasswordVisibility() {
        _changeEmailUIState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    private fun clearFormError(field: String) {
        _changeEmailUIState.update {
            it.copy(
                formState = FormState(
                    formFieldErrors = it.formState.clearFormError(
                        field
                    )
                )
            )
        }
    }

    private fun startCountdown() {
        viewModelScope.launch {
            var currentCountdown = RESEND_EMAIL_VERIFICATION_IN_SECONDS
            while (currentCountdown > FINISH_COUNTDOWN) {
                _changeEmailUIState.update {
                    it.copy(
                        timerState = TimerState(currentCountdown = currentCountdown)
                    )
                }
                currentCountdown--
                delay(ONE_SECOND_IN_MILLISECONDS)
            }
            _changeEmailUIState.update { it.copy(requestAgainAvailable = true) }
        }
    }

    fun changeEmail() {
        viewModelScope.launch {
            _changeEmailUIState.update { it.copy(isLoading = true) }
            val response = updateEmailUseCase.updateEmail(
                newEmail = _changeEmailUIState.value.emailInput,
                currentPassword = _changeEmailUIState.value.passwordInput,
            )
            when (response) {
                is ResultWrapper.Success -> {
                    _changeEmailUIState.update {
                        it.copy(
                            isLoading = false,
                            successMessageId = response.data.messageId,
                            errorMessageId = null,
                            requestAgainAvailable = false
                        )
                    }
                    startCountdown()
                }

                is ResultWrapper.Error -> {
                    _changeEmailUIState.update {
                        it.copy(
                            isLoading = false,
                            successMessageId = null,
                        )
                    }
                    when (response.code) {
                        TOKEN_EXPIRED -> {
                            _changeEmailUIState.update {
                                it.copy(
                                    errorType = AccountErrorType.TOKEN_EXPIRED,
                                    errorMessageId = response.messageId,
                                    errorDialogVisible = true,
                                    formState = FormState()
                                )
                            }
                        }

                        USER_NOT_FOUND -> {
                            _changeEmailUIState.update {
                                it.copy(
                                    errorType = AccountErrorType.USER_NOT_FOUND,
                                    errorMessageId = response.messageId,
                                    errorDialogVisible = true,
                                    formState = FormState()
                                )
                            }
                        }

                        INVALID_PASSWORD -> {
                            _changeEmailUIState.update {
                                it.copy(
                                    errorType = AccountErrorType.INVALID_PASSWORD,
                                    errorMessageId = response.messageId,
                                    errorDialogVisible = false,
                                    formState = FormState()
                                )
                            }
                        }

                        VALIDATION_ERROR -> {
                            _changeEmailUIState.update {
                                it.copy(
                                    errorType = AccountErrorType.VALIDATION_ERROR,
                                    errorMessageId = response.messageId,
                                    errorDialogVisible = false,
                                    formState = FormState(
                                        formFieldErrors = response.formFieldErrorMessage.associate { formFieldErrorMessage ->
                                            formFieldErrorMessage.field to formFieldErrorMessage.description
                                        })
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    fun clearSession() {
        viewModelScope.launch {
            tokenRepository.clearToken()
        }
    }
}