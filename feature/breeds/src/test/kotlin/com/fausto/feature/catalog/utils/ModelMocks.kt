package com.fausto.feature.catalog.utils

import com.fausto.catalog.domain.model.BreedsModel
import com.fausto.details.domain.model.SectionModel

const val mockUserInput = "a"
val mockBreedsModel = listOf(
    BreedsModel(
        section = "A", queryBreedId = "abys", referenceImageId = "abys.com", name = "Abyssinian"
    )
)
val mockSectionModel = listOf(SectionModel(section = "A", breedsList = mockBreedsModel))
const val mockErrorMessage = "mockErrorMessage"
val mockException = Exception(
    mockErrorMessage
)