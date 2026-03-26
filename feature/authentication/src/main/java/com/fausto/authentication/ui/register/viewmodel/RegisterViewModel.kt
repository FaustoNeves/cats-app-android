package com.fausto.authentication.ui.register.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.RegisterUseCase
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterViewState
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterViewState.*
import com.fausto.common.result.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(private val registerUseCase: RegisterUseCase) :
    ViewModel() {

    private val _registerViewState: MutableStateFlow<RegisterViewState> = MutableStateFlow(Initial)
    val registerViewState: StateFlow<RegisterViewState> = _registerViewState

    var emailInput by mutableStateOf("")
        private set

    fun updateEmailInput(input: String) {
        emailInput = input
    }

    var passwordInput by mutableStateOf("")
        private set

    fun updatePasswordInput(input: String) {
        passwordInput = input
    }

    var passwordVisible by mutableStateOf(false)
        private set

    fun togglePasswordVisibility(isPasswordVisible: Boolean) {
        passwordVisible = !isPasswordVisible
    }

    fun register(email: String, password: String) {
        _registerViewState.value = Loading
        viewModelScope.launch {
            when (val response = registerUseCase.register(email, password)) {
                is ResultWrapper.Success -> {
                    _registerViewState.value = Success(response.data.message)
                }

                is ResultWrapper.Error -> {
                    _registerViewState.value = Error(response.message)
                }
            }
        }
    }
}