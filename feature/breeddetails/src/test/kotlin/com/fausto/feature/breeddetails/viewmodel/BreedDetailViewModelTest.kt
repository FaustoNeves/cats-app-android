package com.fausto.feature.breeddetails.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Observer
import com.fausto.breeddetails.viewmodel.BreedDetailViewModel
import com.fausto.breeddetails.viewmodel.viewstate.BreedDetailViewState
import com.fausto.domain.result.ResultWrapper
import com.fausto.domain.usecase.GetBreedByIdUseCase
import com.fausto.domain.usecase.GetImagesByIdUseCase
import com.fausto.feature.breeddetails.utils.mockBreedImageModel
import com.fausto.feature.breeddetails.utils.mockBreedModel
import com.fausto.feature.breeddetails.utils.mockErrorMessage
import com.fausto.feature.breeddetails.utils.mockException
import com.fausto.feature.breeddetails.utils.mockImageId
import com.fausto.feature.breeddetails.utils.mockQueryBreedId
import com.fausto.tracking.analytics.Analytics
import io.mockk.coEvery
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class BreedDetailViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private val mockGetBreedByIdUseCase: GetBreedByIdUseCase = mockk()
    private val mockGetImagesByIdUseCase: GetImagesByIdUseCase = mockk()
    private val mockAnalytics: Analytics = mockk(relaxed = true)

    private lateinit var viewModel: BreedDetailViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = BreedDetailViewModel(
            getBreedByIdUseCase = mockGetBreedByIdUseCase,
            getImagesByIdUseCase = mockGetImagesByIdUseCase,
            analytics = mockAnalytics
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `test initial state is InitialState`() {
        val currentState = viewModel.breedDetailViewState.value

        assertEquals(BreedDetailViewState.InitialState, currentState)
    }

    @Test
    fun `testGetBreedDetail - success case - emits Loading then Success`() = runTest {
        coEvery { mockGetBreedByIdUseCase.getBreedById(mockImageId) } returns ResultWrapper.Success(
            mockBreedModel
        )
        coEvery { mockGetImagesByIdUseCase.getImagesById(mockQueryBreedId) } returns ResultWrapper.Success(
            mockBreedImageModel
        )

        viewModel.getBreedDetail(mockImageId, mockQueryBreedId)

        val capturedStates = mutableListOf<BreedDetailViewState>()
        val observer = Observer<BreedDetailViewState?> {
            if (it != null) {
                capturedStates.add(it)
            }
        }
        viewModel.breedDetailViewState.observeForever(observer)

        testDispatcher.scheduler.advanceUntilIdle()

        val expectedSuccess = BreedDetailViewState.Success(mockBreedModel, mockBreedImageModel)

        /**
         * We 3 states here: InitialState, Loading and then only one Success even though we have success for both getBreedById and getImagesById
         * That means, we only achieve BreedDetailViewState.Success when both getBreedById and getImagesById are successful
         * */
        assertEquals(3, capturedStates.size)
        assertEquals(BreedDetailViewState.InitialState, capturedStates[0])
        assertEquals(BreedDetailViewState.Loading, capturedStates[1])
        assertEquals(expectedSuccess, capturedStates[2])

        viewModel.breedDetailViewState.removeObserver(observer)
    }

    @Test
    fun `testGetBreedDetail - both fetch calls fail - emits Loading then Error`() = runTest {
        coEvery { mockGetBreedByIdUseCase.getBreedById(mockImageId) } returns ResultWrapper.Error(
            mockException
        )
        coEvery { mockGetImagesByIdUseCase.getImagesById(mockQueryBreedId) } returns ResultWrapper.Error(
            mockException
        )

        viewModel.getBreedDetail(mockImageId, mockQueryBreedId)

        val capturedStates = mutableListOf<BreedDetailViewState>()
        val observer = Observer<BreedDetailViewState?> {
            if (it != null) {
                capturedStates.add(it)
            }
        }
        viewModel.breedDetailViewState.observeForever(observer)

        testDispatcher.scheduler.advanceUntilIdle()

        val expectedError = BreedDetailViewState.Error(mockErrorMessage)

        /**
         * Here, we have 4 different states: InitialState, Loading, Error for getBreedById and Error for getImagesById
         * */
        assertEquals(4, capturedStates.size)
        assertEquals(BreedDetailViewState.InitialState, capturedStates[0])
        assertEquals(BreedDetailViewState.Loading, capturedStates[1])
        assertEquals(expectedError, capturedStates[2])

        viewModel.breedDetailViewState.removeObserver(observer)
    }

    @Test
    fun `testGetBreedDetail - breed detail fetch fails - emits Loading then Error`() = runTest {
        coEvery { mockGetBreedByIdUseCase.getBreedById(mockImageId) } returns ResultWrapper.Error(
            mockException
        )
        coEvery { mockGetImagesByIdUseCase.getImagesById(mockQueryBreedId) } returns ResultWrapper.Success(
            mockBreedImageModel
        )

        viewModel.getBreedDetail(mockImageId, mockQueryBreedId)

        val capturedStates = mutableListOf<BreedDetailViewState>()
        val observer = Observer<BreedDetailViewState?> {
            if (it != null) {
                capturedStates.add(it)
            }
        }
        viewModel.breedDetailViewState.observeForever(observer)

        testDispatcher.scheduler.advanceUntilIdle()

        val expectedError = BreedDetailViewState.Error(mockErrorMessage)

        /**
         * Expected states: InitialState, Loading, Error and Success
         * */
        assertEquals(3, capturedStates.size)
        assertEquals(BreedDetailViewState.InitialState, capturedStates[0])
        assertEquals(BreedDetailViewState.Loading, capturedStates[1])
        assertEquals(expectedError, capturedStates[2])

        viewModel.breedDetailViewState.removeObserver(observer)
    }

    @Test
    fun `testGetBreedDetail - images fetch fails - emits Loading then Error`() = runTest {
        coEvery { mockGetBreedByIdUseCase.getBreedById(mockImageId) } returns ResultWrapper.Success(
            mockBreedModel
        )
        coEvery { mockGetImagesByIdUseCase.getImagesById(mockQueryBreedId) } returns ResultWrapper.Error(
            mockException
        )

        viewModel.getBreedDetail(mockImageId, mockQueryBreedId)

        val capturedStates = mutableListOf<BreedDetailViewState>()
        val observer = Observer<BreedDetailViewState?> {
            if (it != null) {
                capturedStates.add(it)
            }
        }
        viewModel.breedDetailViewState.observeForever(observer)

        testDispatcher.scheduler.advanceUntilIdle()

        val expectedError = BreedDetailViewState.Error(mockErrorMessage)

        /**
         * Expected states: InitialState, Loading, Success and Error
         * */
        assertEquals(3, capturedStates.size)
        assertEquals(BreedDetailViewState.InitialState, capturedStates[0])
        assertEquals(BreedDetailViewState.Loading, capturedStates[1])
        assertEquals(expectedError, capturedStates[2])

        viewModel.breedDetailViewState.removeObserver(observer)
    }

    @Test
    fun `testGetBreedDetail - tracking is called`() = runTest {
        coEvery { mockGetBreedByIdUseCase.getBreedById(any()) } returns ResultWrapper.Success(
            mockBreedModel
        )
        coEvery { mockGetImagesByIdUseCase.getImagesById(any()) } returns ResultWrapper.Success(
            mockBreedImageModel
        )

        viewModel.getBreedDetail(mockImageId, mockQueryBreedId)
        testDispatcher.scheduler.advanceUntilIdle()

        verify(exactly = 1) { mockAnalytics.trackScreenView(any()) }
    }
}