package com.backbase.android.app.splash

import com.backbase.android.app.appupdater.VersionState
import com.backbase.android.app.remoteconfig.RemoteConfigInitializer
import com.backbase.android.remoteconfig.Status
import com.backbase.android.updater.usecase.AppUpdaterUseCase
import com.backbase.android.updater.usecase.CallState
import com.backbase.android.utils.net.response.Response
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@ExperimentalCoroutinesApi
class SplashViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private val testScope = TestScope(testDispatcher)

    private val mockRemoteConfigInitializer = mockk<RemoteConfigInitializer>(relaxed = true)
    private val mockAppUpdaterUseCase = mockk<AppUpdaterUseCase>()
    private val mockSplashRouter = mockk<SplashRouter>(relaxed = true)

    private lateinit var viewModel: SplashViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel =
            SplashViewModel(mockRemoteConfigInitializer, mockAppUpdaterUseCase, mockSplashRouter)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initializeApp triggers remote config initialization and fetches app version status`() =
        testScope.runTest {
            coEvery { mockAppUpdaterUseCase.fetchAppVersionStatus() } returns CallState.Success(
                Status.OK
            )

            viewModel.initializeApp()

            advanceUntilIdle()

            coVerify { mockRemoteConfigInitializer.execute() }
            coVerify { mockAppUpdaterUseCase.fetchAppVersionStatus() }
        }

    @Test
    fun `initializeApp sets version state to UpToDate when status is OK`() = testScope.runTest {
        coEvery { mockAppUpdaterUseCase.fetchAppVersionStatus() } returns CallState.Success(Status.OK)

        viewModel.initializeApp()
        advanceUntilIdle()

        assertEquals(VersionState.UpToDate, viewModel.versionState.value)
    }

    @Test
    fun `initializeApp sets version state to CanBeUpdated when status is DEPRECATED`() =
        testScope.runTest {
            coEvery { mockAppUpdaterUseCase.fetchAppVersionStatus() } returns CallState.Success(
                Status.DEPRECATED
            )

            viewModel.initializeApp()
            advanceUntilIdle()

            assertEquals(VersionState.CanBeUpdated, viewModel.versionState.value)
        }

    @Test
    fun `initializeApp sets version state to NeedMandatoryUpdate when status is OBSOLETE`() =
        testScope.runTest {
            coEvery { mockAppUpdaterUseCase.fetchAppVersionStatus() } returns CallState.Success(
                Status.OBSOLETE
            )

            viewModel.initializeApp()
            advanceUntilIdle()

            assertEquals(VersionState.NeedMandatoryUpdate, viewModel.versionState.value)
        }

    @Test
    fun `initializeApp sets version state to Error when fetching app version status fails`() =
        testScope.runTest {
            coEvery { mockAppUpdaterUseCase.fetchAppVersionStatus() } returns CallState.Error(
                Response(Exception("Test error"))
            )

            viewModel.initializeApp()
            advanceUntilIdle()

            assertEquals(VersionState.Error, viewModel.versionState.value)
        }

    @Test
    fun `navigateToApp navigates to app when version state is UpToDate`() = testScope.runTest {
        coEvery { mockAppUpdaterUseCase.fetchAppVersionStatus() } returns CallState.Success(Status.OK)

        viewModel.initializeApp()
        viewModel.isAnimationRunning = false

        advanceUntilIdle()

        verify { mockSplashRouter.navigateToApp() }
    }

    @Test
    fun `navigateToApp navigates to app updater when version state is CanBeUpdated`() =
        testScope.runTest {
            coEvery { mockAppUpdaterUseCase.fetchAppVersionStatus() } returns CallState.Success(
                Status.DEPRECATED
            )

            viewModel.initializeApp()
            viewModel.isAnimationRunning = false

            advanceUntilIdle()

            verify { mockSplashRouter.navigateToAppUpdater(false) }
        }

    @Test
    fun `navigateToApp navigates to app updater with mandatory flag when version state is NeedMandatoryUpdate`() =
        testScope.runTest {
            coEvery { mockAppUpdaterUseCase.fetchAppVersionStatus() } returns CallState.Success(
                Status.OBSOLETE
            )

            viewModel.initializeApp()
            viewModel.isAnimationRunning = false

            advanceUntilIdle()

            verify { mockSplashRouter.navigateToAppUpdater(true) }
        }

    @Test
    fun `navigateToApp does not navigate when the app is not initialized`() = testScope.runTest {
        viewModel.isAnimationRunning = false

        verify(inverse = true) { mockSplashRouter.navigateToApp() }
    }

    @Test
    fun `navigateToApp does not navigate when isAnimationRunning is true`() = testScope.runTest {
        coEvery { mockAppUpdaterUseCase.fetchAppVersionStatus() } returns CallState.Success(Status.OK)

        viewModel.initializeApp()
        viewModel.isAnimationRunning = true

        advanceUntilIdle()

        verify(inverse = true) { mockSplashRouter.navigateToApp() }
    }
}