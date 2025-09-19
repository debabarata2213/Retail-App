/*
 * Created by Backbase R&D B.V. on 07/07/2024.
 */
package com.backbase.android.app.auth.session

/**
 * Interface that notifies listeners when session is ended.
 */
interface SessionEndedRouter {

    /**
     * Called when session is ended.
     * Do your logic of the situation in your own implementation.
     */
    fun onSessionEnded()
}
