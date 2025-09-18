/*
 * Created by Backbase R&D B.V. on 15/10/2024.
 */
package com.backbase.android.app.inactivity

/**
 * Represents the different states of user inactivity in the app.
 */
enum class InactivityState {
    /**
     * Default state indicating that no activity or inactivity is being tracked.
     */
    IDLE,

    /**
     * Indicates that the user is actively interacting with the app.
     */
    ACTIVE,

    /**
     * Indicates that the user has been inactive for a specified timeout duration.
     */
    INACTIVE
}

/**
 * A listener interface used to observe changes in user inactivity state.
 * Implementers of this interface will be notified when the user's inactivity
 * state transitions between [InactivityState] values.
 */
fun interface UserStateListener {
    /**
     * Called when the user's inactivity state changes.
     *
     * @param state The new state of inactivity, represented by [InactivityState].
     */
    fun onStateChanged(state: InactivityState)
}
