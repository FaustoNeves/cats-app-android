package com.fausto.authentication.ui.account.viewmodel.viewstate

import androidx.lifecycle.ViewModel
import com.fausto.authentication.domain.usecase.UpdateCredentialsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val updateCredentialsUseCase: UpdateCredentialsUseCase,
) : ViewModel() {

}