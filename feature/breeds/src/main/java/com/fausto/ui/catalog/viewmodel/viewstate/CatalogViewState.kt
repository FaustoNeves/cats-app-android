package com.fausto.ui.catalog.viewmodel.viewstate

import com.fausto.domain.model.SectionModel

sealed class CatalogViewState {
    data object InitialState : CatalogViewState()
    data object Loading : CatalogViewState()
    data class Success(val breedsList: List<SectionModel>) : CatalogViewState()
    data object NoResultsFound : CatalogViewState()
    data class Error(
        val errorMessage: String
    ) :
        CatalogViewState()
}