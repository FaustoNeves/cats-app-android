package com.fausto.ui.catalog.viewmodel.viewstate

import com.fausto.common.result.ErrorEvent
import com.fausto.domain.model.SectionModel

data class CatalogUIState(
    val isLoading: Boolean = false,
    val catalog: List<SectionModel>? = null,
    val searchInput: String = "",
    val errorEvent: ErrorEvent? = null,
    val noResultsEventId: Long? = null,
)