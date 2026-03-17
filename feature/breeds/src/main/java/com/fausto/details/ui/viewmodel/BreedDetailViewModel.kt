package com.fausto.details.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.details.tracking.trackScreenView
import com.fausto.details.ui.viewmodel.viewstate.BreedDetailViewState
import com.fausto.domain.result.ResultWrapper
import com.fausto.details.domain.usecase.GetBreedByIdUseCase
import com.fausto.details.domain.usecase.GetImagesByIdUseCase
import com.fausto.tracking.analytics.Analytics
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BreedDetailViewModel @Inject constructor(
    private val getBreedByIdUseCase: GetBreedByIdUseCase,
    private val getImagesByIdUseCase: GetImagesByIdUseCase,
    val analytics: Analytics
) : ViewModel() {

    private val _breedDetailViewState = MutableLiveData<BreedDetailViewState?>()
    val breedDetailViewState: LiveData<BreedDetailViewState?> get() = _breedDetailViewState

    init {
        _breedDetailViewState.value = BreedDetailViewState.InitialState
    }

    fun setStateToDismissed() {
        _breedDetailViewState.value = null
    }

    fun getBreedDetail(referenceImageId: String, breedId: String) {
        trackScreenView()
        viewModelScope.launch {
            _breedDetailViewState.value = BreedDetailViewState.Loading

            val getBreedByIdResponse =
                async { getBreedByIdUseCase.getBreedById(referenceImageId) }.await()
            val getImagesByIdResponse =
                async { getImagesByIdUseCase.getImagesById(breedId) }.await()

            if (getBreedByIdResponse is ResultWrapper.Success && getImagesByIdResponse is ResultWrapper.Success) _breedDetailViewState.value =
                BreedDetailViewState.Success(
                    getBreedByIdResponse.data, getImagesByIdResponse.data
                )
            else if (getBreedByIdResponse is ResultWrapper.Error) _breedDetailViewState.value =
                BreedDetailViewState.Error(getBreedByIdResponse.exception?.message.toString())
            else if (getImagesByIdResponse is ResultWrapper.Error) _breedDetailViewState.value =
                BreedDetailViewState.Error(getImagesByIdResponse.exception?.message.toString())
        }
    }
}