package com.fausto.ui.details.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.domain.result.ResultWrapper
import com.fausto.domain.usecase.GetBreedByIdUseCase
import com.fausto.domain.usecase.GetImagesByIdUseCase
import com.fausto.ui.details.viewmodel.viewstate.DetailsViewState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getBreedByIdUseCase: GetBreedByIdUseCase,
    private val getImagesByIdUseCase: GetImagesByIdUseCase,
) : ViewModel() {

    private val _breedDetailViewState = MutableLiveData<DetailsViewState?>()
    val breedDetailViewState: LiveData<DetailsViewState?> get() = _breedDetailViewState

    init {
        _breedDetailViewState.value = DetailsViewState.InitialState
    }

    fun setStateToDismissed() {
        _breedDetailViewState.value = null
    }

    fun getBreedDetail(referenceImageId: String, breedId: String) {
        viewModelScope.launch {
            _breedDetailViewState.value = DetailsViewState.Loading

            val getBreedByIdResponse =
                async { getBreedByIdUseCase.getBreedById(referenceImageId) }.await()
            val getImagesByIdResponse =
                async { getImagesByIdUseCase.getImagesById(breedId) }.await()

            if (getBreedByIdResponse is ResultWrapper.Success && getImagesByIdResponse is ResultWrapper.Success) _breedDetailViewState.value =
                DetailsViewState.Success(
                    getBreedByIdResponse.data, getImagesByIdResponse.data
                )
            else if (getBreedByIdResponse is ResultWrapper.Error) _breedDetailViewState.value =
                DetailsViewState.Error(getBreedByIdResponse.exception?.message.toString())
            else if (getImagesByIdResponse is ResultWrapper.Error) _breedDetailViewState.value =
                DetailsViewState.Error(getImagesByIdResponse.exception?.message.toString())
        }
    }
}