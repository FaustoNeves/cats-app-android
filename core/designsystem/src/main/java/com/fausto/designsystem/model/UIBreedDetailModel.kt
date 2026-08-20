package com.fausto.designsystem.model

data class UIBreedDetailModel(
    val weight: UIWeightModel?,
    val id: String,
    val name: String,
    val temperament: String,
    val origin: String,
    val description: String,
    val lifeSpan: String,
)

data class UIWeightModel(
    val imperial: String,
    val metric: String
)