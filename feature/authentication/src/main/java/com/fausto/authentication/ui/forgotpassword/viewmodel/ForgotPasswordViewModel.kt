package com.fausto.authentication.ui.forgotpassword.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.ForgotPasswordUseCase
import com.fausto.authentication.ui.forgotpassword.viewmodel.viewstate.ForgotPasswordUIState
import com.fausto.network.cats.constants.EMAIL_FIELD
import com.fausto.network.cats.constants.VALIDATION_ERROR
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
class ForgotPasswordViewModel @Inject constructor(private val forgotPasswordUseCase: ForgotPasswordUseCase) :
    ViewModel() {
    private val _forgotPasswordUIState = MutableStateFlow(ForgotPasswordUIState())
    val forgotPasswordUIState: StateFlow<ForgotPasswordUIState> = _forgotPasswordUIState

    fun updateEmailInput(input: String) {
        clearFormError(EMAIL_FIELD)
        _forgotPasswordUIState.update {
            it.copy(emailInput = input)
        }
    }

    fun startCountdown() {
        viewModelScope.launch {
            var currentCooldown = RESEND_EMAIL_VERIFICATION_IN_SECONDS
            while (currentCooldown >= FINISH_COUNTDOWN) {
                _forgotPasswordUIState.update {
                    it.copy(
                        timerState = TimerState(currentCountdown = currentCooldown),
                    )
                }
                currentCooldown--
                delay(ONE_SECOND_IN_MILLISECONDS)
            }
            _forgotPasswordUIState.update {
                it.copy(isSendPasswordResetEmailEnabled = true)
            }
        }
    }

    fun clearFormError(field: String) {
        if (_forgotPasswordUIState.value.formState.hasError(field)) _forgotPasswordUIState.update {
            it.copy(
                formState = FormState()
            )
        }
    }

    fun sendPasswordEmailVerification() {
        viewModelScope.launch {
            _forgotPasswordUIState.update { it.copy(isLoading = true) }
            when (val response =
                forgotPasswordUseCase.forgotPassword(_forgotPasswordUIState.value.emailInput)) {
                is ResultWrapper.Error -> {
                    _forgotPasswordUIState.update {
                        it.copy(
                            isLoading = false,
                            errorMessageId = if (response.code != VALIDATION_ERROR) response.messageId else null,
                            formState = FormState(formFieldErrors = response.formFieldErrorMessage.associate { formFieldErrorMessage -> formFieldErrorMessage.field to formFieldErrorMessage.description })
                        )
                    }
                }

                is ResultWrapper.Success -> {
                    _forgotPasswordUIState.update {
                        it.copy(
                            isLoading = false,
                            errorMessageId = null,
                            successMessageId = response.data.messageId
                        )
                    }
                    startCountdown()
                }
            }
        }
    }
}