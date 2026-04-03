package com.fausto.ui.details.viewmodel.viewstate

import com.fausto.common.result.ErrorEvent
import com.fausto.domain.model.BreedDetailsAndImagesModel

sealed class DetailsViewState {
    data object InitialState : DetailsViewState()
    data object Loading : DetailsViewState()
    data class Success(val breedsDetailsAndImagesModel: BreedDetailsAndImagesModel) :
        DetailsViewState()

    data class Error(val errorMessage: String) : DetailsViewState()
}

data class DetailsUIState(
    val isLoading: Boolean = false,
    val details: BreedDetailsAndImagesModel? = null,
    val errorEvent: ErrorEvent? = null,
)
