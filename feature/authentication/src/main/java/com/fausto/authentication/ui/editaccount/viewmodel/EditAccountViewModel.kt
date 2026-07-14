package com.fausto.authentication.ui.editaccount.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.domain.usecase.UpdateCredentialsUseCase
import com.fausto.authentication.ui.editaccount.viewmodel.viewstate.EditAccountUIState
import com.fausto.deeplink.EditAccountKey
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = EditAccountViewModel.Factory::class)
class EditAccountViewModel @AssistedInject constructor(
    private val updateCredentialsUseCase: UpdateCredentialsUseCase,
    @Assisted private val navKey: EditAccountKey,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(navKey: EditAccountKey): EditAccountViewModel
    }

    private val _editAccountUIState = MutableStateFlow(EditAccountUIState())
    val editAccountUIState: StateFlow<EditAccountUIState> = _editAccountUIState

    init {
        _editAccountUIState.update { it.copy(currentEmail = navKey.userEmail) }
    }

    fun updateCurrentEmailInput(emailInput: String) {
        _editAccountUIState.update { it.copy(inputNewEmail = emailInput) }
    }

    fun updateCurrentPasswordInput(currentPasswordInput: String) {
        _editAccountUIState.update { it.copy(inputCurrentPassword = currentPasswordInput) }
    }

    fun changeCurrentPasswordVisibility() {
        _editAccountUIState.update { it.copy(isCurrentPasswordVisible = !it.isCurrentPasswordVisible) }
    }

    fun updateNewPasswordInput(newPasswordInput: String) {
        _editAccountUIState.update { it.copy(inputNewPassword = newPasswordInput) }
    }

    fun changeNewPasswordVisibility() {
        _editAccountUIState.update { it.copy(isNewPasswordVisible = !it.isNewPasswordVisible) }
    }


    fun updateCredentials() {
        viewModelScope.launch {

        }
    }
}