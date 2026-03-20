package com.fausto.ui.details.viewmodel.viewstate

import com.fausto.domain.model.BreedImageModel
import com.fausto.domain.model.BreedModel

sealed class DetailsViewState {
    data object InitialState : DetailsViewState()
    data object Loading : DetailsViewState()
    data class Success(val breed: BreedModel, val breedImages: List<BreedImageModel>) :
        DetailsViewState()
    data class Error(val errorMessage: String) : DetailsViewState()
}
