package com.fausto.details.ui.viewmodel.viewstate

import com.fausto.details.domain.model.BreedImageModel
import com.fausto.details.domain.model.BreedModel

sealed class BreedDetailViewState {
    data object InitialState : BreedDetailViewState()
    data object Loading : BreedDetailViewState()
    data class Success(val breed: BreedModel, val breedImages: List<BreedImageModel>) :
        BreedDetailViewState()
    data class Error(val errorMessage: String) : BreedDetailViewState()
}
