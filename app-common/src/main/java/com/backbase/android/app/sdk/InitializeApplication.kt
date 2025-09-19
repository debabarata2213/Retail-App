/*
* Created by Backbase R&D B.V. on 05/07/2024.
*/
package com.backbase.android.app.sdk

import android.app.Application
import android.util.Log
import com.backbase.android.Backbase
import com.backbase.android.app.auth.session.InvalidSessionResolver
import com.backbase.android.app.auth.session.SessionEndedRouter
import com.backbase.android.clients.auth.AuthClient
import com.backbase.android.clients.auth.oauth2.BBOAuth2AuthClient
import com.backbase.android.core.networking.error.ErrorResponseResolver
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.client.BBIdentityAuthClient
import com.backbase.android.identity.journey.authentication.utils.TAG
import com.backbase.android.listeners.SessionListener
import com.backbase.android.retail.journey.SessionEmitter
import org.koin.android.ext.android.get
import org.koin.android.ext.android.getKoin
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin

fun Application.startKoinIfNotStarted() {
    if (GlobalContext.getOrNull() == null) {
        startKoin { androidContext(applicationContext) }
    }
}

fun Application.initializeAuthClient(sessionEmitter: SessionEmitter) {
    val backbase = checkNotNull(Backbase.getInstance()) {
        "Backbase must be initialized before initializeAuthClient is called"
    }

    val authClient = BBIdentityAuthClient(get<Application>())
    Log.d("AuthInit", "AuthClient initialized: ${authClient.usernameProvider}")
    backbase.registerAuthClient(authClient)

    check(sessionEmitter is SessionListener) {
        "Provided SessionEmitter should also implement SessionListener."
    }
    authClient.startSessionObserver(sessionEmitter)
}

fun Application.createAuthErrorResponseResolvers(
    authClient: AuthClient,
    errorResponseResolvers: List<ErrorResponseResolver>? = null
): List<ErrorResponseResolver> {

    val authErrorResponseResolvers = mutableListOf<ErrorResponseResolver>()

    if (authClient is BBOAuth2AuthClient) {
        authErrorResponseResolvers.add(
            InvalidSessionResolver(authClient, onSessionRefreshFailure = {
                val sessionEndedRouter = getKoin().getOrNull<SessionEndedRouter>()
                sessionEndedRouter?.onSessionEnded()
                    ?: BBLogger.warning(
                        TAG,
                        "Session has expired but no SessionEndedRouter is available"
                    )
            })
        )
    }

    errorResponseResolvers?.let { authErrorResponseResolvers.addAll(it) }
    return authErrorResponseResolvers
}
