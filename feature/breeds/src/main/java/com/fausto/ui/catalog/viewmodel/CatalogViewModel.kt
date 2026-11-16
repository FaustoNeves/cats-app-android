package com.fausto.ui.catalog.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.common.result.ErrorEvent
import com.fausto.common.result.ResultWrapper
import com.fausto.domain.model.SectionModel
import com.fausto.domain.usecase.GetBreedsBySearchUseCase
import com.fausto.domain.usecase.GetBreedsUseCase
import com.fausto.ui.catalog.viewmodel.viewstate.CatalogUINotificationChannel
import com.fausto.ui.catalog.viewmodel.viewstate.CatalogUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val getBreedsUseCase: GetBreedsUseCase,
    private val getBreedBySearchUseCase: GetBreedsBySearchUseCase,
) : ViewModel() {

    private val _catalogUIState = MutableLiveData(CatalogUIState())
    val catalogUIState: LiveData<CatalogUIState> = _catalogUIState

    init {
        getBreedsWithinCoroutines()
    }

    fun updateSearchInput(input: String) {
        _catalogUIState.value = _catalogUIState.value?.copy(searchInput = input)
    }

    private var searchBreedJob: Job? = null

    private fun getBreedsWithinCoroutines() {
        viewModelScope.launch {
            _catalogUIState.value = _catalogUIState.value?.copy(
                isLoading = true,
            )
            when (val response = getBreedsUseCase.getBreedsWithinCoroutines()) {
                is ResultWrapper.Success -> {
                    val sectionModelsList =
                        SectionModel(breedsList = response.data).buildAllSections()
                    _catalogUIState.value =
                        _catalogUIState.value?.copy(isLoading = false, catalog = sectionModelsList)
                }

                is ResultWrapper.Error -> {
                    _catalogUIState.value = _catalogUIState.value?.copy(
                        isLoading = false, errorEvent = response.messageId?.let {
                            ErrorEvent(
                                id = UUID.randomUUID().mostSignificantBits, errorMessageId = it
                            )
                        })
                }
            }
        }
    }

    internal fun getBreeds() {
        val searchInput = _catalogUIState.value?.searchInput
        if (searchBreedJob?.isActive == true) searchBreedJob?.cancel()
        _catalogUIState.value?.displayNoBreedsFoundNotification?.cancel()
        searchBreedJob = viewModelScope.launch {
            delay(500)
            _catalogUIState.value = _catalogUIState.value?.copy(
                isLoading = true,
                catalog = null,
                errorEvent = null,
                noResultsEventId = null,
            )
            if (searchInput?.isNotBlank() == true) {
                when (val response = getBreedBySearchUseCase.getBreedsBySearch(searchInput)) {
                    is ResultWrapper.Success -> {
                        _catalogUIState.value = _catalogUIState.value?.copy(
                            isLoading = false,
                        )
                        if (response.data.isNotEmpty()) {
                            val sectionModelsList =
                                SectionModel(breedsList = response.data).buildAllSections(
                                    searchInput
                                )
                            _catalogUIState.value = _catalogUIState.value?.copy(
                                catalog = sectionModelsList
                            )
                        } else {
                            _catalogUIState.value?.displayNoBreedsFoundNotification = Channel()
                            _catalogUIState.value?.displayNoBreedsFoundNotification?.send(
                                CatalogUINotificationChannel.DisplayNoBreedsFoundNotification
                            )
                        }
                    }

                    is ResultWrapper.Error -> _catalogUIState.value = response.messageId?.let {
                        _catalogUIState.value?.copy(
                            isLoading = false, catalog = null, errorEvent = ErrorEvent(
                                id = UUID.randomUUID().mostSignificantBits, errorMessageId = it
                            )
                        )
                    }
                }
            } else {
                getBreedsWithinCoroutines()
            }
        }
    }
}