package com.backbase.android.app.inactivity

import io.mockk.Ordering
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.time.Duration
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class InactivityCountDownTimerTest {

    private lateinit var userStateListener: UserStateListener
    private lateinit var timer: InactivityCountDownTimer

    private val dispatcher = StandardTestDispatcher()
    private val testScope = TestScope(dispatcher)

    @Before
    fun setup() {
        userStateListener = mockk(relaxed = true)

        timer = InactivityCountDownTimer(userStateListener, testScope)
    }

    @Test
    fun `startTimer sets state to ACTIVE and starts countdown`() = testScope.runTest {
        timer.startTimer()

        assertTrue(timer.isTimerRunning)

        advanceUntilIdle()

        // Verify that the user state is set to ACTIVE initially
        verify { userStateListener.onStateChanged(InactivityState.ACTIVE) }

        // Advance time to simulate timeout completion (default 5 minutes)
        advanceTimeBy(Duration.ofMinutes(5).toMillis())

        // Verify that after the timeout, the state changes to INACTIVE
        verify { userStateListener.onStateChanged(InactivityState.INACTIVE) }

        // Timer should stop after reaching INACTIVE
        assertFalse(timer.isTimerRunning)
    }

    @Test
    fun `stop cancels timer and sets state to IDLE by default`() = testScope.runTest {
        timer.startTimer()

        // Simulate user stops the timer
        timer.stop()

        // Verify that the user state is set to IDLE by default
        verify { userStateListener.onStateChanged(InactivityState.IDLE) }

        // Ensure the timer is not running anymore
        assertFalse(timer.isTimerRunning)
    }

    @Test
    fun `stop cancels timer and sets provided state`() = testScope.runTest {
        timer.startTimer()

        // Stop the timer and set the state to INACTIVE
        timer.stop(InactivityState.INACTIVE)

        // Verify that the user state is set to INACTIVE
        verify { userStateListener.onStateChanged(InactivityState.INACTIVE) }

        // Ensure the timer is not running
        assertFalse(timer.isTimerRunning)
    }

    @Test
    fun `restart stops and restarts the timer`() = testScope.runTest {
        timer.startTimer()

        // Simulate restarting the timer
        timer.restart()

        assertTrue(timer.isTimerRunning)

        advanceUntilIdle()

        verify(ordering = Ordering.ORDERED) {
            userStateListener.onStateChanged(InactivityState.IDLE)
            userStateListener.onStateChanged(InactivityState.ACTIVE)
        }
    }

    @Test
    fun `updating timeout while timer is running restarts the timer`() = testScope.runTest {
        // Start the timer initially
        timer.startTimer()

        // Set a new timeout (e.g., 10 minutes)
        val newTimeout = Duration.ofMinutes(10)
        timer.timeout = newTimeout

        // Advance time and verify that the timer now follows the new timeout
        advanceTimeBy(newTimeout.toMillis() + 10)

        verify(ordering = Ordering.SEQUENCE) {
            userStateListener.onStateChanged(InactivityState.IDLE) // timer stopped
            userStateListener.onStateChanged(InactivityState.ACTIVE) // timer restarted
            userStateListener.onStateChanged(InactivityState.INACTIVE) // timer expired
        }

        assertFalse(timer.isTimerRunning)
    }

    @Test
    fun `timeout does not trigger if timer is stopped before delay`() = testScope.runTest {
        // Start the timer
        timer.startTimer()

        // Stop the timer before the timeout completes
        timer.stop()

        // Advance time by the default timeout
        advanceTimeBy(Duration.ofMinutes(5).toMillis())

        // Verify that INACTIVE state is never triggered since the timer was stopped
        verify(exactly = 0) { userStateListener.onStateChanged(InactivityState.INACTIVE) }

        assertFalse(timer.isTimerRunning)
    }
}
