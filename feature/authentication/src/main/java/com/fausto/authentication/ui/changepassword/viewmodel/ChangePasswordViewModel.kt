package com.fausto.authentication.ui.changepassword.viewmodel

import androidx.lifecycle.ViewModel
import com.fausto.authentication.domain.usecase.UpdatePasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ChangePasswordViewModel @Inject constructor(private val updatePasswordUseCase: UpdatePasswordUseCase) :
    ViewModel()