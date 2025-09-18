/*
 * Created by Backbase R&D B.V. on 15/10/2024.
 */
package com.backbase.android.app.inactivity

import androidx.annotation.VisibleForTesting
import com.backbase.mobilenotifications.core.component.AppLifecycleObserver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.Duration

/**
 * An interface for observing and managing user inactivity within an application. The observer
 * tracks user interaction events, handles lifecycle changes, and updates the inactivity state accordingly.
 * It also provides mechanisms to start and stop the inactivity timer and restart it when user events occur.
 */
interface InactivityObserver : UserStateListener {

    /**
     * A [StateFlow] that holds the current state of inactivity in the app.
     * This flow emits values of type [InactivityState], indicating whether the app is idle,
     * active, or inactive based on user activity.
     *
     * @see [InactivityState]
     */
    val inactivityStateFlow: StateFlow<InactivityState>

    /**
     * Updates the timeout duration used by the inactivity timer.
     * This timeout determines how long the app must remain inactive before transitioning to the
     * inactive state.
     *
     * By default, the timeout is set to 5 minutes. This method allows you to override that default.
     *
     * @param timeout The new timeout [Duration] after which inactivity is considered.
     * @see [InactivityCountDownTimer.defaultTimeout]
     */
    fun updateTimeout(timeout: Duration)

    /**
     * Starts the inactivity timer. Once started, the timer begins counting down based on the set timeout.
     * If the user interacts with the app, the timer will be restarted via [onEvent].
     */
    fun start()

    /**
     * Stops the inactivity timer, either due to the session ending or the user becoming active again.
     * If the session has already ended, the timer will force the state to [InactivityState.INACTIVE].
     *
     * @param isSessionAlreadyEnded If `true`, stops the timer and sets the state to inactive.
     */
    fun stop(isSessionAlreadyEnded: Boolean)

    /**
     * Restarts the inactivity timer when the user interacts with the app (such as a tap, click, or scroll).
     * This ensures that the app doesn't mistakenly detect inactivity while the user is interacting.
     *
     * @return `true` if the timer was successfully restarted, `false` if the timer is not running or inactivity has already occurred.
     */
    fun onEvent(): Boolean

    /**
     * Updates the inactivity timer state based on the app's lifecycle state.
     * This method should be called when the app goes into the background or comes back into the foreground.
     * For example, when the app resumes from the background, the observer can check whether inactivity
     * occurred while the app was not in use.
     *
     * @param isForeground `true` if the app is in the foreground, `false` if it is in the background.
     * @see [AppLifecycleObserver]
     */
    fun updateLifecycleState(isForeground: Boolean)
}

/**
 * A class that implements the [InactivityObserver] interface to observe and manage user inactivity
 * within an application. This observer tracks user interaction events and app lifecycle state,
 * and triggers appropriate state transitions based on inactivity.
 *
 * @property coroutineScope A [CoroutineScope] used to run coroutines for managing the inactivity timer.
 */
class UserInactivityObserver(
    private val coroutineScope: CoroutineScope
) : InactivityObserver {

    @Volatile
    private var hasInactivity: Boolean = false
        @Synchronized set

    /**
     * [InactivityCountDownTimer] to manage inactivity timer events and transitions.
     */
    @VisibleForTesting
    var timer = InactivityCountDownTimer(this, coroutineScope)

    /**
     * A [MutableStateFlow] that holds the current state of inactivity.
     * The state is initially set to [InactivityState.IDLE].
     */
    private var _inactivityStateFlow = MutableStateFlow(InactivityState.IDLE)

    /**
     * [StateFlow] exposing the inactivity state to observers.
     */
    override val inactivityStateFlow: StateFlow<InactivityState>
        get() = _inactivityStateFlow.asStateFlow()

    /**
     * Updates the timeout duration for the inactivity countdown timer.
     *
     * @param timeout The new timeout [Duration] after which inactivity is considered.
     */
    override fun updateTimeout(timeout: Duration) {
        timer.timeout = timeout
    }

    /**
     * Starts the inactivity observer and begins tracking inactivity. Resets any previous
     * inactivity state and records the current time as the last interaction.
     */
    override fun start() {
        hasInactivity = false
        timer.startTimer()
    }

    /**
     * Stops the inactivity timer. If the session is already considered ended, it forces the
     * state to [InactivityState.INACTIVE].
     *
     * @param isSessionAlreadyEnded Whether the session has already ended before stopping the timer.
     */
    override fun stop(isSessionAlreadyEnded: Boolean) {
        if (isSessionAlreadyEnded) {
            timer.stop(InactivityState.INACTIVE)
        } else {
            timer.stop()
        }
    }

    /**
     * Handles user events like clicks or scrolls. Restarts the inactivity timer and records
     * the last interaction time.
     *
     * @return `true` if the event successfully restarts the timer, `false` otherwise.
     */
    override fun onEvent(): Boolean {
        if (!timer.isTimerRunning || hasInactivity) {
            return false
        }

        timer.restart()
        return true
    }

    /**
     * Updates the observer with the app lifecycle state, such as foreground or background transitions.
     *
     * @param isForeground `true` if the app is in the foreground, `false` if in the background.
     */
    override fun updateLifecycleState(isForeground: Boolean) {
        if (isForeground && timer.isTimerRunning) {
            timer.restart()
        }
    }

    /**
     * Called when the inactivity state changes. Updates the local inactivity state and the
     * [inactivityStateFlow].
     *
     * @param state The new [InactivityState].
     */
    override fun onStateChanged(state: InactivityState) {
        hasInactivity = state == InactivityState.INACTIVE
        _inactivityStateFlow.value = state
    }
}
