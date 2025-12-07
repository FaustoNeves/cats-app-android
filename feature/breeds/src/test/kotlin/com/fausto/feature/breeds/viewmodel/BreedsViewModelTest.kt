package com.fausto.feature.breeds.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Observer
import com.fausto.breeds.viewmodel.BreedsViewModel
import com.fausto.breeds.viewmodel.viewstate.BreedsViewState
import com.fausto.domain.result.ResultWrapper
import com.fausto.domain.usecase.GetBreedsBySearchUseCase
import com.fausto.domain.usecase.GetBreedsUseCase
import com.fausto.feature.breeds.utils.mockBreedsModel
import com.fausto.feature.breeds.utils.mockSectionModel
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
class BreedsViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private val mockGetBreedsUseCase: GetBreedsUseCase = mockk()
    private val mockGetBreedBySearchUseCase: GetBreedsBySearchUseCase = mockk()
    private val mockAnalytics: Analytics = mockk(relaxed = true)

    private lateinit var viewModel: BreedsViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = BreedsViewModel(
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

        assertEquals(BreedsViewState.InitialState, currentState)
    }

    @Test
    fun `getBreedsWithinCoroutines - success case - emits Loading then Success`() {
        coEvery { mockGetBreedsUseCase.getBreedsWithinCoroutines() } returns ResultWrapper.Success(
            mockBreedsModel
        )

        val capturedStates = mutableListOf<BreedsViewState>()
        val observer = Observer<BreedsViewState> { capturedStates.add(it) }
        viewModel.breedsViewState.observeForever(observer)

        viewModel.getBreedsWithinCoroutines()

        testDispatcher.scheduler.advanceUntilIdle()

        val expectedSuccess = BreedsViewState.Success(mockSectionModel)

        assertEquals(3, capturedStates.size)
        assertEquals(BreedsViewState.InitialState, capturedStates[0])
        assertEquals(BreedsViewState.Loading, capturedStates[1])
        assertEquals(expectedSuccess, capturedStates[2])

        viewModel.breedsViewState.removeObserver(observer)
    }
}