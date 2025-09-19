/*
 * Created by Backbase R&D B.V. on 15/10/2024.
 */
package com.backbase.android.app.inactivity

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner

/**
 * A [LifecycleEventObserver] that monitors the app's lifecycle state changes and notifies the
 * [InactivityObserver] about foreground and background transitions.
 *
 * This class listens for [Lifecycle.Event.ON_RESUME] and [Lifecycle.Event.ON_PAUSE] events to
 * determine whether the app is in the foreground or background and updates the inactivity
 * observer accordingly.
 *
 * @param inactivityObserver The [InactivityObserver] responsible for handling inactivity-related
 * operations such as starting, stopping, or adjusting timers based on the app's lifecycle state.
 */
class AppLifecycleObserver(
    private val inactivityObserver: InactivityObserver
) : LifecycleEventObserver {

    /**
     * Called when the lifecycle state of the app changes.
     * Listens for the [Lifecycle.Event.ON_RESUME] and [Lifecycle.Event.ON_PAUSE] events to
     * determine if the app has come to the foreground or moved to the background.
     *
     * @param source The [LifecycleOwner] whose state has changed.
     * @param event The [Lifecycle.Event] that occurred.
     */
    override fun onStateChanged(source: LifecycleOwner, event: Lifecycle.Event) {
        when (event) {
            Lifecycle.Event.ON_RESUME -> inactivityObserver.updateLifecycleState(true)
            Lifecycle.Event.ON_PAUSE -> inactivityObserver.updateLifecycleState(false)
            else -> Unit
        }
    }
}

