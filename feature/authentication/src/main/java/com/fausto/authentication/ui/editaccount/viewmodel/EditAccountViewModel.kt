package com.fausto.authentication.ui.editaccount.viewmodel

import androidx.lifecycle.ViewModel
import com.fausto.deeplink.EditAccountKey
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel(assistedFactory = EditAccountViewModel.Factory::class)
class EditAccountViewModel @AssistedInject constructor(
    @Assisted private val navKey: EditAccountKey,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(navKey: EditAccountKey): EditAccountViewModel
    }
}