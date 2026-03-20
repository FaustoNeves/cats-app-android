package com.fausto.ui.catalog.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.domain.model.SectionModel
import com.fausto.domain.result.ResultWrapper
import com.fausto.domain.usecase.GetBreedsBySearchUseCase
import com.fausto.domain.usecase.GetBreedsUseCase
import com.fausto.ui.catalog.viewmodel.viewstate.CatalogViewState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val getBreedsUseCase: GetBreedsUseCase,
    private val getBreedBySearchUseCase: GetBreedsBySearchUseCase,
) : ViewModel() {

    var userInput by mutableStateOf("")
        private set

    fun updateUserInput(input: String) {
        userInput = input
    }

    private var searchBreedJob: Job? = null

    private val _breedsViewState = MutableLiveData<CatalogViewState>()
    val breedsViewState: LiveData<CatalogViewState> get() = _breedsViewState

    init {
        _breedsViewState.value = CatalogViewState.InitialState
    }

    internal fun getBreedsWithinCoroutines() {
        viewModelScope.launch {
            _breedsViewState.value = CatalogViewState.Loading
            when (val response = getBreedsUseCase.getBreedsWithinCoroutines()) {
                is ResultWrapper.Success -> {
                    val sectionModelsList =
                        SectionModel(breedsList = response.data).buildAllSections()
                    _breedsViewState.value = CatalogViewState.Success(sectionModelsList)
                }

                is ResultWrapper.Error -> {
                    _breedsViewState.value =
                        CatalogViewState.Error(response.exception?.message.toString())
                }
            }
        }
    }

    internal fun getBreeds() {
        if (searchBreedJob?.isActive == true) searchBreedJob?.cancel()
        searchBreedJob = viewModelScope.launch {
            _breedsViewState.value = CatalogViewState.Loading
            if (userInput.isNotBlank()) {
                when (val response = getBreedBySearchUseCase.getBreedsBySearch(userInput)) {
                    is ResultWrapper.Success -> {
                        if (response.data.isNotEmpty()) {
                            val sectionModelsList =
                                SectionModel(breedsList = response.data).buildAllSections(
                                    userInput
                                )
                            _breedsViewState.value = CatalogViewState.Success(sectionModelsList)
                        } else {
                            _breedsViewState.value = CatalogViewState.NoResultsFound
                        }
                    }

                    is ResultWrapper.Error -> _breedsViewState.value =
                        CatalogViewState.Error(response.exception?.message.toString())
                }
            } else {
                getBreedsWithinCoroutines()
            }
        }
    }
}