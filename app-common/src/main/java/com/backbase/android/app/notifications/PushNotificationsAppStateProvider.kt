/*
 * Created by Backbase R&D B.V. on 05/07/2024.
 */
package com.backbase.android.app.notifications

import com.backbase.android.modules.SessionState
import com.backbase.android.retail.journey.SessionEmitter
import com.backbase.mobilenotifications.core.component.AppStateProvider
import org.koin.java.KoinJavaComponent.getKoin

/**
 * Provides information if the push notification received can be displayed in the application.
 * Use this by providing implementation to
 * [com.backbase.mobilenotifications.core.NotificationsFramework].
 *
 * Note: application lifecycle is already being taken care of, this is merely for business logic,
 * e.g. user authentication status or blocking in-app notifications during certain critical flows.
 */
class PushNotificationsAppStateProvider : AppStateProvider {
    private var loggedIn = false

    override fun canDisplayInApp() = loggedIn

    /**
     * In order to show pushes as in-app notifications,
     * Notifications framework must know whether the app is logged in.
     */
    fun listenToSessionState() {
        val sessionEmitter = getKoin().get<SessionEmitter>()
        sessionEmitter.registerSessionListener { state, _ ->
            loggedIn = state == SessionState.VALID
        }
    }
}
