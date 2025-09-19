package com.backbase.android.app.inactivity

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Before
import org.junit.Test

class AppLifecycleObserverTest {
    private val lifecycleOwner: LifecycleOwner = mockk()

    private val inactivityObserver: InactivityObserver = mockk()

    private val appLifecycleObserver = AppLifecycleObserver(inactivityObserver)

    @Before
    fun setup() {
        every { inactivityObserver.updateLifecycleState(any()) } just Runs
    }

    @Test
    fun `lifecycle state should be updated when the app resumed`() {
        appLifecycleObserver.onStateChanged(lifecycleOwner, Lifecycle.Event.ON_RESUME)
        verify { inactivityObserver.updateLifecycleState(true) }
    }

    @Test
    fun `lifecycle state should be updated when the app paused`() {
        appLifecycleObserver.onStateChanged(lifecycleOwner, Lifecycle.Event.ON_PAUSE)
        verify { inactivityObserver.updateLifecycleState(false) }
    }

    @Test
    fun `lifecycle state should not be updated when the state is unknown`() {
        appLifecycleObserver.onStateChanged(lifecycleOwner, Lifecycle.Event.ON_ANY)
        verify(exactly = 0) { inactivityObserver.updateLifecycleState(any()) }
    }
}
