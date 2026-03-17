package com.fausto.catalog.tracking

import com.fausto.catalog.ui.viewmodel.BreedsViewModel
import com.fausto.tracking.constants.breeds.BreedsAnalyticsValues

internal fun BreedsViewModel.trackScreenView() {
    analytics.trackScreenView(BreedsAnalyticsValues.run {
        analytics.setBundle(SCREEN_TYPE, SCREEN_NAME)
    })
}

internal fun BreedsViewModel.trackSelectedItem(catBreed: String) {
    analytics.trackSelectItem(BreedsAnalyticsValues.run {
        analytics.setBundle(SCREEN_TYPE, catBreed)
    })
}
