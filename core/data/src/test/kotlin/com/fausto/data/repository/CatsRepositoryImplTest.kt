package com.fausto.data.repository

import com.fausto.data.mapper.toModel
import com.fausto.data.repository.utils.mockBreedImageModel
import com.fausto.data.repository.utils.mockBreedImageResponse
import com.fausto.data.repository.utils.mockBreedModel
import com.fausto.data.repository.utils.mockBreedResponse
import com.fausto.data.repository.utils.mockBreedsModel
import com.fausto.data.repository.utils.mockBreedsResponse
import com.fausto.data.repository.utils.mockImageId
import com.fausto.data.repository.utils.mockQuerybreedId
import com.fausto.data.service.CatsService
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.Before
import org.junit.Test

class CatsRepositoryImplTest {

    private lateinit var service: CatsService
    private lateinit var repository: CatsRepositoryImpl

    @Before
    fun setUp() {
        service = mockk()
        repository = CatsRepositoryImpl(service)
    }

    /**
     * These tests ensure that the repository layer correctly maps the incoming network response
     * from the service layer to it's corresponding model class
     *
     * All tests following the same structure:
     * Assigns mock for both incoming responses and respective model
     * Mocks service methods
     * Fetches result
     * Ensure that toModel is correctly parsing the response class to model class
     * Ensure that repository layers correctly calls it's corresponding service method and parses it's result to the respective model
     * Check if that service was called inside a coroutine
     * */
    @Test
    fun `getBreeds should map BreedsResponse list into BreedsModel list`() = runTest {
        val mockResponse = mockBreedsResponse
        val expectedModels = mockBreedsModel

        coEvery { service.getBreeds() } returns mockResponse

        val result = repository.getBreeds()

        assertThat(mockResponse.map { it.toModel() }).isEqualTo(expectedModels)
        assertThat(result).isEqualTo(expectedModels)
        coVerify { service.getBreeds() }
    }

    @Test
    fun `getBreedsBySearch should map BreedsResponse list into BreedsModel list`() = runTest {
        val mockResponse = mockBreedsResponse
        val expectedModels = mockBreedsModel

        coEvery { service.getBreedsBySearch(mockQuerybreedId) } returns mockResponse

        val result = repository.getBreedsBySearch(mockQuerybreedId)

        assertThat(mockResponse.map { it.toModel() }).isEqualTo(expectedModels)
        assertThat(result).isEqualTo(expectedModels)
        coVerify { service.getBreedsBySearch(mockQuerybreedId) }
    }

    @Test
    fun `getBreedById should map BreedResponse into BreedModel`() = runTest {
        val mockResponse = mockBreedResponse
        val expectedModels = mockBreedModel

        coEvery { service.getBreedById(breedId = mockImageId) } returns mockResponse

        val result = repository.getBreedById(mockImageId)

        assertThat(mockResponse.toModel()).isEqualTo(expectedModels)
        assertThat(result).isEqualTo(expectedModels)
        coVerify { service.getBreedById(mockImageId) }
    }

    @Test
    fun `getImagesById should map BreedImageResponse into BreedImageModel`() = runTest {
        val mockResponse = mockBreedImageResponse
        val expectedModels = mockBreedImageModel

        coEvery { service.getImagesById(breedId = mockQuerybreedId) } returns mockResponse

        val result = repository.getImagesById(mockQuerybreedId)

        assertThat(mockResponse.map { it.toModel() }).isEqualTo(expectedModels)
        assertThat(result).isEqualTo(expectedModels)
        coVerify { service.getImagesById(breedId = mockQuerybreedId) }
    }
}
