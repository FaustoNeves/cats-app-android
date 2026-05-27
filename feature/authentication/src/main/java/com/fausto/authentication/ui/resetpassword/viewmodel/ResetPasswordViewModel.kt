package com.fausto.authentication.ui.resetpassword.viewmodel

import androidx.lifecycle.ViewModel
import com.fausto.authentication.ui.resetpassword.viewmodel.viewstate.ResetPasswordUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

@HiltViewModel
class ResetPasswordViewModel : ViewModel() {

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
}