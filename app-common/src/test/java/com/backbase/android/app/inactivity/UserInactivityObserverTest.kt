package com.backbase.android.app.inactivity

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.time.Duration
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class UserInactivityObserverTest {

    private lateinit var inactivityObserver: UserInactivityObserver

    private val dispatcher = StandardTestDispatcher()
    private val testScope = TestScope(dispatcher)

    @Before
    fun setup() {
        inactivityObserver = UserInactivityObserver(testScope)
    }

    @Test
    fun `inactivity observer initializes with IDLE state`() = testScope.runTest {
        assertEquals(InactivityState.IDLE, inactivityObserver.inactivityStateFlow.first())
    }

    @Test
    fun `updating timeout changes the timer timeout`() = testScope.runTest {
        val newTimeout = Duration.ofMinutes(10)
        inactivityObserver.updateTimeout(newTimeout)

        // Start the observer to ensure the new timeout is applied
        inactivityObserver.start()
        assertEquals(newTimeout, inactivityObserver.timer.timeout)
    }

    @Test
    fun `state changes to INACTIVE after timeout`() = testScope.runTest {
        inactivityObserver.start()

        // Simulate passage of time (5 minutes is the default)
        advanceTimeBy(Duration.ofMinutes(5).toMillis())

        // The state should now be INACTIVE
        val newState = inactivityObserver.inactivityStateFlow.drop(1).take(1).first()
        assertEquals(InactivityState.INACTIVE, newState)
    }

    @Test
    fun `lifecycle updates correctly check timeout on resume`() = testScope.runTest {
        inactivityObserver.start()

        // Simulate the app going to the background
        inactivityObserver.updateLifecycleState(false)

        // Simulate time passing while in the background
        advanceTimeBy(Duration.ofMinutes(6).toMillis())

        // Bring the app back to the foreground
        inactivityObserver.updateLifecycleState(true)

        // Verify that the state changed to INACTIVE
        assertEquals(InactivityState.INACTIVE, inactivityObserver.inactivityStateFlow.first())
    }

    @Test
    fun `timer stops when stop is called`() = testScope.runTest {
        assertEquals(InactivityState.IDLE, inactivityObserver.inactivityStateFlow.value)

        inactivityObserver.start()
        inactivityObserver.stop(false)

        assertEquals(InactivityState.IDLE, inactivityObserver.inactivityStateFlow.value)
    }

    @Test
    fun `inactivity detects when stop is called with inactivity state`() = testScope.runTest {
        inactivityObserver.start()
        inactivityObserver.stop(true)

        assertEquals(InactivityState.INACTIVE, inactivityObserver.inactivityStateFlow.value)
    }
}
