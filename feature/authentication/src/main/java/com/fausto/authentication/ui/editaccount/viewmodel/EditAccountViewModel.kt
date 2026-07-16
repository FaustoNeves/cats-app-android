package com.fausto.authentication.ui.editaccount.viewmodel

import androidx.lifecycle.ViewModel
import com.fausto.authentication.ui.editaccount.viewmodel.viewstate.EditAccountUIState
import com.fausto.deeplink.EditAccountKey
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

@HiltViewModel(assistedFactory = EditAccountViewModel.Factory::class)
class EditAccountViewModel @AssistedInject constructor(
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
}