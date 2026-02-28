package com.fausto.data.cats.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class BreedsResponse(
    @SerialName("id") val queryBreedId: String? = null,
    @SerialName("reference_image_id") val referenceImageId: String? = null,
    val name: String? = null
) : Parcelable