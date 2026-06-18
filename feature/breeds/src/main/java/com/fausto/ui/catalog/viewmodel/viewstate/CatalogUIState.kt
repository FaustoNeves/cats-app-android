package com.fausto.ui.catalog.viewmodel.viewstate

import com.fausto.common.result.ErrorEvent
import com.fausto.domain.model.SectionModel
import kotlinx.coroutines.channels.Channel

data class CatalogUIState(
    val isLoading: Boolean = false,
    val catalog: List<SectionModel>? = null,
    val searchInput: String = "",
    val errorEvent: ErrorEvent? = null,
    val noResultsEventId: Long? = null,
    var displayNoBreedsFoundNotification: Channel<CatalogUINotificationChannel>? = Channel()
)

sealed interface CatalogUINotificationChannel {
    data object DisplayNoBreedsFoundNotification : CatalogUINotificationChannel
}