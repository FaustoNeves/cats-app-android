package com.fausto.feature.catalog.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Observer
import com.fausto.ui.catalog.viewmodel.CatalogViewModel
import com.fausto.ui.catalog.viewmodel.viewstate.CatalogViewState
import com.fausto.common.result.ResultWrapper
import com.fausto.domain.usecase.GetBreedsBySearchUseCase
import com.fausto.domain.usecase.GetBreedsUseCase
import com.fausto.feature.catalog.utils.mockBreedsModel
import com.fausto.feature.catalog.utils.mockErrorMessage
import com.fausto.feature.catalog.utils.mockException
import com.fausto.feature.catalog.utils.mockSectionModel
import com.fausto.feature.catalog.utils.mockUserInput
import com.fausto.tracking.analytics.Analytics
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class CatalogViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private val mockGetBreedsUseCase: GetBreedsUseCase = mockk()
    private val mockGetBreedBySearchUseCase: GetBreedsBySearchUseCase = mockk()
    private val mockAnalytics: Analytics = mockk(relaxed = true)

    private lateinit var viewModel: CatalogViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = CatalogViewModel(
            getBreedsUseCase = mockGetBreedsUseCase,
            getBreedBySearchUseCase = mockGetBreedBySearchUseCase,
            analytics = mockAnalytics
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `test initial state is InitialState`() {
        val currentState = viewModel.breedsViewState.value

        assertEquals(CatalogViewState.InitialState, currentState)
    }

    @Test
    fun `getBreedsWithinCoroutines - success case - emits Loading then Success`() {
        coEvery { mockGetBreedsUseCase.getBreedsWithinCoroutines() } returns ResultWrapper.Success(
            mockBreedsModel
        )

        val capturedStates = mutableListOf<CatalogViewState>()
        val observer = Observer<CatalogViewState> { capturedStates.add(it) }
        viewModel.breedsViewState.observeForever(observer)
        viewModel.getBreedsWithinCoroutines()
        testDispatcher.scheduler.advanceUntilIdle()
        val expectedSuccess = CatalogViewState.Success(
            mockSectionModel
        )

        assertEquals(3, capturedStates.size)
        assertEquals(CatalogViewState.InitialState, capturedStates[0])
        assertEquals(CatalogViewState.Loading, capturedStates[1])
        assertEquals(expectedSuccess, capturedStates[2])

        viewModel.breedsViewState.removeObserver(observer)
    }

    @Test
    fun `getBreedsWithinCoroutines - error case - emits Loading then Error`() {
        coEvery { mockGetBreedsUseCase.getBreedsWithinCoroutines() } returns ResultWrapper.Error(
            mockException
        )

        val capturedStates = mutableListOf<CatalogViewState>()
        val observer = Observer<CatalogViewState> { capturedStates.add(it) }
        viewModel.breedsViewState.observeForever(observer)
        viewModel.getBreedsWithinCoroutines()
        testDispatcher.scheduler.advanceUntilIdle()
        val expectedError = CatalogViewState.Error(
            mockErrorMessage
        )

        assertEquals(3, capturedStates.size)
        assertEquals(CatalogViewState.InitialState, capturedStates[0])
        assertEquals(CatalogViewState.Loading, capturedStates[1])
        assertEquals(expectedError, capturedStates[2])

        viewModel.breedsViewState.removeObserver(observer)
    }

    @Test
    fun `getBreeds - success case - emits Loading then Success`() {
        coEvery { mockGetBreedBySearchUseCase.getBreedsBySearch(mockUserInput) } returns ResultWrapper.Success(
            mockBreedsModel
        )

        val capturedStates = mutableListOf<CatalogViewState>()
        val observer = Observer<CatalogViewState> { capturedStates.add(it) }
        viewModel.breedsViewState.observeForever(observer)
        viewModel.getBreeds()
        viewModel.updateSearchInput(mockUserInput)
        testDispatcher.scheduler.advanceUntilIdle()
        val expectedSuccess = CatalogViewState.Success(
            mockSectionModel
        )

        assertEquals(3, capturedStates.size)
        assertEquals(CatalogViewState.InitialState, capturedStates[0])
        assertEquals(CatalogViewState.Loading, capturedStates[1])
        assertEquals(expectedSuccess, capturedStates[2])

        viewModel.breedsViewState.removeObserver(observer)
    }

    @Test
    fun `getBreeds - no results found case - emits Loading then NoResultsFound`() {
        coEvery { mockGetBreedBySearchUseCase.getBreedsBySearch(mockUserInput) } returns ResultWrapper.Success(
            emptyList()
        )

        val capturedStates = mutableListOf<CatalogViewState>()
        val observer = Observer<CatalogViewState> { capturedStates.add(it) }
        viewModel.breedsViewState.observeForever(observer)
        viewModel.updateSearchInput(mockUserInput)
        viewModel.getBreeds()
        testDispatcher.scheduler.advanceUntilIdle()

        val expectedNoResultsFound = CatalogViewState.NoResultsFound

        assertEquals(3, capturedStates.size)
        assertEquals(CatalogViewState.InitialState, capturedStates[0])
        assertEquals(CatalogViewState.Loading, capturedStates[1])
        assertEquals(expectedNoResultsFound, capturedStates[2])

        viewModel.breedsViewState.removeObserver(observer)
    }

    @Test
    fun `getBreeds - resets user input - emits Loading then Success`() {
        coEvery { mockGetBreedsUseCase.getBreedsWithinCoroutines() } returns ResultWrapper.Success(
            mockBreedsModel
        )

        val capturedStates = mutableListOf<CatalogViewState>()
        val observer = Observer<CatalogViewState> { capturedStates.add(it) }
        viewModel.breedsViewState.observeForever(observer)
        viewModel.getBreeds()
        testDispatcher.scheduler.advanceUntilIdle()

        val expectedSuccess = CatalogViewState.Success(
            mockSectionModel
        )

        assertEquals(4, capturedStates.size)
        assertEquals(CatalogViewState.InitialState, capturedStates[0])
        assertEquals(CatalogViewState.Loading, capturedStates[1])
        assertEquals(CatalogViewState.Loading, capturedStates[2])
        assertEquals(expectedSuccess, capturedStates[3])

        viewModel.breedsViewState.removeObserver(observer)
    }

    fun `getBreeds - error case - emits Loading then Error`() {
        coEvery { mockGetBreedBySearchUseCase.getBreedsBySearch(mockUserInput) } returns ResultWrapper.Error(
            mockException
        )
        val capturedStates = mutableListOf<CatalogViewState>()
        val observer = Observer<CatalogViewState> { capturedStates.add(it) }
        viewModel.breedsViewState.observeForever(observer)
        viewModel.getBreeds()
        testDispatcher.scheduler.advanceUntilIdle()

        val expectedError = CatalogViewState.Error(
            mockErrorMessage
        )
        assertEquals(3, capturedStates.size)
        assertEquals(CatalogViewState.InitialState, capturedStates[0])
        assertEquals(CatalogViewState.Loading, capturedStates[1])
        assertEquals(expectedError, capturedStates[2])

        viewModel.breedsViewState.removeObserver(observer)
    }
}