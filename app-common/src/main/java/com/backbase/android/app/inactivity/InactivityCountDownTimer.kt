/*
 * Created by Backbase R&D B.V. on 15/10/2024.
 */
package com.backbase.android.app.inactivity

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.Duration

/**
 * A timer class responsible for tracking user inactivity and transitioning between
 * active and inactive states based on a specified timeout duration. The timer
 * operates using coroutines and can be started, stopped, or restarted.
 *
 * @property userStateListener The listener that will be notified of state changes, such as when
 * the user becomes active or inactive.
 * @property coroutineScope The [CoroutineScope] within which the timer operates. This scope determines
 * the lifecycle of the coroutine managing the timer.
 */
class InactivityCountDownTimer(
    private val userStateListener: UserStateListener,
    private val coroutineScope: CoroutineScope
) {

    /**
     * A boolean indicating whether the timer is currently running.
     * If `true`, the timer is active and counting down towards inactivity.
     */
    var isTimerRunning: Boolean = false
        private set

    /**
     * The timeout duration after which inactivity is detected. If no user interaction
     * occurs within this duration, the state transitions to [InactivityState.INACTIVE].
     */
    var timeout: Duration = defaultTimeout
        set(value) {
            field = value
            if (isTimerRunning) {
                restart() // Restart the timer when timeout is updated.
            }
        }

    /**
     * A reference to the currently running coroutine job that manages the timer.
     * This job is canceled when the timer is stopped or restarted.
     */
    private var timerJob: Job? = null

    /**
     * Starts the inactivity timer. If the timer is already running, this method will
     * restart it to reset the countdown. If the timer is not running, it will start a new
     * coroutine to track inactivity.
     *
     * The timer begins by notifying the [userStateListener] that the user is in the
     * [InactivityState.ACTIVE] state, then waits for the specified [timeout]. If no events
     * restart the timer before the timeout elapses, the user state is updated to [InactivityState.INACTIVE].
     */
    fun startTimer() {
        if (isTimerRunning) {
            restart() // Restart the timer if it's already running.
        } else {
            timerJob?.cancel() // Cancel any existing job.
            timerJob = coroutineScope.launch {
                // Notify that the user is now active.
                userStateListener.onStateChanged(InactivityState.ACTIVE)

                // Wait for the timeout duration.
                delay(timeout.toMillis())

                // After the timeout, set the state to inactive.
                userStateListener.onStateChanged(InactivityState.INACTIVE)
                isTimerRunning = false
            }
            isTimerRunning = true
        }
    }

    /**
     * Stops the timer and optionally updates the user state to a given [InactivityState].
     * If no state is provided, the default state is [InactivityState.IDLE].
     *
     * @param withState The state to transition to when stopping the timer (default is [InactivityState.IDLE]).
     */
    fun stop(withState: InactivityState = InactivityState.IDLE) {
        timerJob?.cancel() // Cancel the current job.
        isTimerRunning = false
        userStateListener.onStateChanged(withState) // Notify the listener of the state change.
    }

    /**
     * Restarts the inactivity timer by first stopping it and then starting it again.
     * This effectively resets the countdown duration.
     */
    fun restart() {
        stop() // Stop the existing timer.
        startTimer() // Start a new timer.
    }

    companion object {
        /**
         * The default timeout duration used when no custom timeout is provided.
         * The default is set to 5 minutes.
         */
        private val defaultTimeout: Duration = Duration.ofMinutes(5)
    }
}
