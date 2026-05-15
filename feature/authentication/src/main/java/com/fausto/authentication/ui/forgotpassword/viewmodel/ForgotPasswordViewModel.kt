package com.fausto.authentication.ui.forgotpassword.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.ForgotPasswordUseCase
import com.fausto.authentication.ui.forgotpassword.viewmodel.viewstate.ForgotPasswordUIState
import com.fausto.common.result.ResultWrapper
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
    private val _uiState = MutableStateFlow(ForgotPasswordUIState())
    val uiState: StateFlow<ForgotPasswordUIState> = _uiState

    fun updateUserEmailInput(input: String) {
        _uiState.update {
            it.copy(emailUserInput = input)
        }
    }

    fun startCooldown() {
        viewModelScope.launch {
            var cooldown = _uiState.value.cooldownLimit
            while (cooldown >= _uiState.value.cooldownReset) {
                _uiState.update {
                    it.copy(
                        cooldownLimit = cooldown,
                        isSendPasswordResetEmailAvailable = cooldown == _uiState.value.cooldownReset
                    )
                }
                delay(1000)
                cooldown--
            }
        }
    }

    fun sendPasswordEmailVerification() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            when (val response =
                forgotPasswordUseCase.forgotPassword(_uiState.value.emailUserInput)) {
                is ResultWrapper.Error -> {
                    _uiState.update { it.copy(isLoading = false, errorMessage = response.message) }
                }

                is ResultWrapper.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = null,
                            successMessage = response.data.message
                        )
                    }
                    startCooldown()
                }
            }
        }
    }
}