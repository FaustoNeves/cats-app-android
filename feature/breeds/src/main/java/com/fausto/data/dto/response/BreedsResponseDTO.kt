package com.fausto.data.dto.response

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class BreedsResponseDTO(
    @SerialName("id") val queryBreedId: String? = null,
    @SerialName("reference_image_id") val referenceImageId: String? = null,
    val name: String? = null
) : Parcelable