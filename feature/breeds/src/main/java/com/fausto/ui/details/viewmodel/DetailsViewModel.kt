package com.fausto.ui.details.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.common.result.ResultWrapper
import com.fausto.domain.usecase.GetBreedDetailsCase
import com.fausto.ui.details.viewmodel.viewstate.DetailsViewState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getBreedByIdUseCase: GetBreedDetailsCase,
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
            when (val response = getBreedByIdUseCase.getBreedById(breedId, referenceImageId)) {
                is ResultWrapper.Success -> _breedDetailViewState.value =
                    DetailsViewState.Success(response.data)

                is ResultWrapper.Error -> _breedDetailViewState.value =
                    DetailsViewState.Error(response.exception.toString())
            }
        }
    }
}