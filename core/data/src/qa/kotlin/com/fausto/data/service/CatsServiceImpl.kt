package com.fausto.data.service

import com.fausto.data.model.BreedDetailResponse
import com.fausto.data.model.BreedImageResponse
import com.fausto.data.model.BreedResponse
import com.fausto.data.model.BreedsResponse
import com.fausto.data.model.WeightResponse
import javax.inject.Inject

class CatsServiceImpl @Inject constructor() : CatsService {
    override suspend fun getBreeds(): List<BreedsResponse> = listOf(
        BreedsResponse(
            queryBreedId = "abys",
            referenceImageId = "0XYvRd7oD",
            name = "Abyssinian QA",
        ),
        BreedsResponse(
            queryBreedId = "buri",
            referenceImageId = "jvg3XfEdC",
            name = "Burmilla QA",
        ),
        BreedsResponse(
            queryBreedId = "cspa",
            referenceImageId = "B1ERTmgph",
            name = "California Spangled QA",
        ),
        BreedsResponse(
            queryBreedId = "emau",
            referenceImageId = "TuSyTkt2n",
            name = "Egyptian Mau QA",
        ),
        BreedsResponse(
            queryBreedId = "mcoo",
            referenceImageId = "OOD3VXAQn",
            name = "Maine Coon QA",
        ),
    )

    override suspend fun getBreedsBySearch(breedQuery: String): List<BreedsResponse> = listOf(
        BreedsResponse(
            queryBreedId = "abys",
            referenceImageId = "0XYvRd7oD",
            name = "Abyssinian",
        ),
    )

    override suspend fun getBreedById(breedId: String): BreedResponse =
        BreedResponse(
            id = "0XYvRd7oD",
            url = "https://cdn2.thecatapi.com/images/0XYvRd7oD.jpg",
            breeds = listOf(
                BreedDetailResponse(
                    weight = WeightResponse(imperial = "7  -  10", metric = "3 - 5"),
                    id = "0XYvRd7oD",
                    name = "Abyssinian",
                    temperament = "Active, Energetic, Independent, Intelligent, Gentle",
                    origin = "Egypt",
                    description = "The Abyssinian is easy to care for, and a joy to have in your home. They’re affectionate cats and love both people and other animals.",
                    lifeSpan = "14 - 15",
                )
            ),
        )

    override suspend fun getImagesById(breedId: String): List<BreedImageResponse> =
        listOf(
            BreedImageResponse(url = "https://cdn2.thecatapi.com/images/J2PmlIizw.jpg"),
            BreedImageResponse(url = "https://cdn2.thecatapi.com/images/LSaDk6OjY.jpg"),
            BreedImageResponse(url = "https://cdn2.thecatapi.com/images/8ciqdpaO5.jpg"),
        )
}