package com.fausto.authentication.ui.changeemail.viewmodel

import androidx.lifecycle.ViewModel
import com.fausto.authentication.domain.usecase.UpdateCredentialsUseCase
import com.fausto.authentication.ui.changeemail.viewmodel.viewstate.ChangeEmailUIState
import com.fausto.deeplink.ChangeEmailKey
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

@HiltViewModel(assistedFactory = ChangeEmailViewModel.Factory::class)
class ChangeEmailViewModel @AssistedInject constructor(
    private val updateCredentialsUseCase: UpdateCredentialsUseCase,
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
}