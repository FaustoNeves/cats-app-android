package com.fausto.ui.details.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.common.result.ErrorEvent
import com.fausto.common.result.ResultWrapper
import com.fausto.domain.usecase.GetBreedDetailsUseCase
import com.fausto.ui.details.viewmodel.viewstate.DetailsUIState
import com.fausto.ui.details.viewmodel.viewstate.DetailsViewState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getBreedByIdUseCase: GetBreedDetailsUseCase,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val _detailsUIState = MutableLiveData(DetailsUIState())
    val detailsUIState: LiveData<DetailsUIState> = _detailsUIState

    init {
        if (savedStateHandle.contains(breedIdEntry) && savedStateHandle.contains(
                referenceImageIdEntry
            )
        ) {
            val breedId = checkNotNull(savedStateHandle.get<String>(breedIdEntry))
            val referenceImageId = checkNotNull(savedStateHandle.get<String>(referenceImageIdEntry))
            getBreedDetail(referenceImageId, breedId)
        }
    }

    fun getBreedDetail(referenceImageId: String, breedId: String) {
        viewModelScope.launch {
            _detailsUIState.value = _detailsUIState.value?.copy(isLoading = true)
            when (val response = getBreedByIdUseCase.getBreedById(breedId, referenceImageId)) {
                is ResultWrapper.Success -> _detailsUIState.value =
                    _detailsUIState.value?.copy(isLoading = false, details = response.data)

                is ResultWrapper.Error -> _detailsUIState.value = _detailsUIState.value?.copy(
                    isLoading = false, details = null, errorEvent = ErrorEvent(
                        id = UUID.randomUUID().mostSignificantBits, message = response.message
                    )
                )
            }
        }
    }

    fun setStateToDismissed() {
        _detailsUIState.value = null
    }
}

const val breedIdEntry = "breedId"
const val referenceImageIdEntry = "referenceImageId"