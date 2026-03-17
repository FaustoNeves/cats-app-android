package com.fausto.catalog.ui.viewmodel.viewstate

import com.fausto.details.domain.model.SectionModel

sealed class BreedsViewState {
    data object InitialState : BreedsViewState()
    data object Loading : BreedsViewState()
    data class Success(val breedsList: List<SectionModel>) : BreedsViewState()
    data object NoResultsFound : BreedsViewState()
    data class Error(
        val errorMessage: String
    ) :
        BreedsViewState()
}