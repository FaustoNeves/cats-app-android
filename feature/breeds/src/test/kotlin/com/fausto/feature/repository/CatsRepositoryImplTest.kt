//package com.fausto.feature.repository
//
//import com.fausto.data.cats.mapper.toModel
//import com.fausto.data.cats.repository.CatsRepositoryImpl
//import com.fausto.data.cats.rest.CatsService
//import com.fausto.feature.utils.mockBreedImageModel
//import com.fausto.feature.utils.mockBreedImageDTO
//import com.fausto.feature.utils.mockBreedModel
//import com.fausto.feature.utils.mockBreedDTO
//import com.fausto.feature.utils.mockBreedsModel
//import com.fausto.feature.utils.mockBreedsDTO
//import com.fausto.feature.utils.mockImageId
//import com.fausto.feature.utils.mockQuerybreedId
//import io.mockk.coEvery
//import io.mockk.coVerify
//import io.mockk.mockk
//import kotlinx.coroutines.test.runTest
//import org.assertj.core.api.Assertions.assertThat
//import org.hamcrest.MatcherAssert.assertThat
//import org.junit.Before
//import org.junit.Test
//
//class CatsRepositoryImplTest {
//    /**
//     * These tests ensure that the repository layer correctly maps the incoming network response
//     * from the service layer to it's corresponding model class
//     *
//     * All tests following the same structure:
//     * Assigns mock for both incoming responses and respective model
//     * Mocks service methods
//     * Fetches result
//     * Ensure that toModel is correctly parsing the response class to model class
//     * Ensure that repository layers correctly calls it's corresponding service method and parses it's result to the respective model
//     * Check if that service was called inside a coroutine
//     * */
//    private lateinit var service: CatsService
//    private lateinit var repository: CatsRepositoryImpl
//
//    @Before
//    fun setUp() {
//        service = mockk()
//        repository = CatsRepositoryImpl(service)
//    }
//    @Test
//    fun `getBreeds should map BreedsResponseDTO list into BreedsModel list`() = runTest {
//        val mockResponse = mockBreedsDTO
//        val expectedModels = mockBreedsModel
//
//        coEvery { service.getBreeds() } returns mockResponse
//
//        val result = repository.getBreeds()
//
//        assertThat(mockResponse.map { it.toModel() }).isEqualTo(expectedModels)
//        assertThat(result).isEqualTo(expectedModels)
//        coVerify { service.getBreeds() }
//    }
//
//    @Test
//    fun `getBreedsBySearch should map BreedsResponseDTO list into BreedsModel list`() = runTest {
//        val mockResponse = mockBreedsDTO
//        val expectedModels = mockBreedsModel
//
//        coEvery { service.getBreedsBySearch(mockQuerybreedId) } returns mockResponse
//
//        val result = repository.getBreedsBySearch(mockQuerybreedId)
//
//        assertThat(mockResponse.map { it.toModel() }).isEqualTo(expectedModels)
//        assertThat(result).isEqualTo(expectedModels)
//        coVerify { service.getBreedsBySearch(mockQuerybreedId) }
//    }
//
//    @Test
//    fun `getBreedById should map BreedResponseDTO into BreedModel`() = runTest {
//        val mockResponse = mockBreedDTO
//        val expectedModels = mockBreedModel
//
//        coEvery { service.getBreedById(imageId = mockImageId) } returns mockResponse
//
//        val result = repository.getBreedById(mockImageId)
//
//        assertThat(mockResponse.toModel()).isEqualTo(expectedModels)
//        assertThat(result).isEqualTo(expectedModels)
//        coVerify { service.getBreedById(mockImageId) }
//    }
//
//    @Test
//    fun `getImagesById should map BreedImageResponseDTO into BreedImageModel`() = runTest {
//        val mockResponse = mockBreedImageDTO
//        val expectedModels = mockBreedImageModel
//
//        coEvery { service.getImagesById(breedId = mockQuerybreedId) } returns mockResponse
//
//        val result = repository.getImagesById(mockQuerybreedId)
//
//        assertThat(mockResponse.map { it.toModel() }).isEqualTo(expectedModels)
//        assertThat(result).isEqualTo(expectedModels)
//        coVerify { service.getImagesById(breedId = mockQuerybreedId) }
//    }
//}
