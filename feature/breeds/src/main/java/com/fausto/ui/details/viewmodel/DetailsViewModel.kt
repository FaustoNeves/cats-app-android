package com.fausto.ui.details.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.common.result.ErrorEvent
import com.fausto.common.result.ResultWrapper
import com.fausto.deeplink.DetailsKey
import com.fausto.domain.usecase.GetBreedDetailsUseCase
import com.fausto.ui.details.viewmodel.viewstate.DetailsUIState
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.UUID

@HiltViewModel(assistedFactory = DetailsViewModel.Factory::class)
class DetailsViewModel @AssistedInject constructor(
    @Assisted private val navKey: DetailsKey,
    private val getBreedByIdUseCase: GetBreedDetailsUseCase,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(navKey: DetailsKey): DetailsViewModel
    }

    private val _detailsUIState = MutableLiveData(DetailsUIState())
    val detailsUIState: LiveData<DetailsUIState> = _detailsUIState

    init {
        getBreedDetail()
    }

    fun getBreedDetail(
    ) {
        viewModelScope.launch {
            _detailsUIState.value = _detailsUIState.value?.copy(isLoading = true)
            when (val response =
                getBreedByIdUseCase.getBreedById(navKey.breedId, navKey.referenceImageId)) {
                is ResultWrapper.Success -> _detailsUIState.value = _detailsUIState.value?.copy(
                    isLoading = false, details = response.data, errorEvent = null
                )

                is ResultWrapper.Error -> _detailsUIState.value = _detailsUIState.value?.copy(
                    isLoading = false, details = null, errorEvent = response.messageId?.let {
                        ErrorEvent(
                            id = UUID.randomUUID().mostSignificantBits, errorMessageId = it
                        )
                    })
            }
        }
    }

    fun setStateToDismissed() {
        _detailsUIState.value = null
    }
}