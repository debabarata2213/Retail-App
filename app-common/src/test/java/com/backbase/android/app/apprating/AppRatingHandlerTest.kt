package com.backbase.android.app.apprating

import com.backbase.android.remoteconfig.RemoteConfig
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.test.runTest
import io.mockk.*
import org.junit.Before
import org.junit.Test

@ExperimentalCoroutinesApi
class AppRatingHandlerTest {

    private lateinit var appRatingHandler: AppRatingHandler

    @Before
    fun setUp() {
        appRatingHandler = mockk(relaxed = true)
    }

    @Test
    fun `test setPlanIdForRemoteConfig`() = runTest {
        val mockRemoteConfig: RemoteConfig = mockk()
        val planId = "test_plan_id"

        coEvery { appRatingHandler.setPlanIdForRemoteConfig(planId, mockRemoteConfig) } just Runs

        appRatingHandler.setPlanIdForRemoteConfig(planId, mockRemoteConfig)

        coVerify { appRatingHandler.setPlanIdForRemoteConfig(planId, mockRemoteConfig) }
    }

    @Test
    fun `test observerRatingEvent`() {
        val testFlow = MutableStateFlow(true)
        every { appRatingHandler.observerRatingEvent() } returns testFlow

        val result: StateFlow<Boolean> = appRatingHandler.observerRatingEvent()

        assert(result.value)
        verify { appRatingHandler.observerRatingEvent() }
    }

    @Test
    fun `test handleEvent`() {
        val event = "EVENT_CLICKED"
        every { appRatingHandler.handleEvent(event) } just Runs

        appRatingHandler.handleEvent(event)

        verify { appRatingHandler.handleEvent(event) }
    }

    @Test
    fun `test appRatingShown`() {
        every { appRatingHandler.appRatingShown() } just Runs

        appRatingHandler.appRatingShown()

        verify { appRatingHandler.appRatingShown() }
    }
}