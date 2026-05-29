package com.fausto.authentication.ui.resetpassword.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.ResetPasswordUseCase
import com.fausto.authentication.ui.resetpassword.viewmodel.viewstate.ResetPasswordUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ResetPasswordViewModel @Inject constructor(private val resetPasswordUseCase: ResetPasswordUseCase) :
    ViewModel() {

    private val _resetPasswordUIState: MutableStateFlow<ResetPasswordUIState> = MutableStateFlow(
        ResetPasswordUIState()
    )
    val resetPasswordUIState: StateFlow<ResetPasswordUIState> = _resetPasswordUIState

    fun updatePasswordInput(input: String) {
        _resetPasswordUIState.update {
            it.copy(passwordInput = input)
        }
    }

    fun updateConfirmPasswordInput(input: String) {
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

//    fun resetPassword() {
//        viewModelScope.launch {
//            resetPasswordUseCase.resetPassword(token =, newPassword =, confirmPassword =)
//        }
//    }
}