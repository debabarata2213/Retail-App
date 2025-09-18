/*
 * Created by Backbase R&D B.V. on 02/07/2024.
 */
package com.backbase.modelbank.retailbankingapp

import android.app.Application
import android.os.Bundle
import androidx.test.espresso.idling.CountingIdlingResource
import androidx.test.platform.app.InstrumentationRegistry
import com.backbase.android.Backbase
import com.backbase.android.app.COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER
import com.backbase.android.app.apprating.AppRatingHandler
import com.backbase.android.app.auth.CompositeSessionListener
import com.backbase.android.app.sdk.createAuthErrorResponseResolvers
import com.backbase.android.app.sdk.initializeAuthClient
import com.backbase.android.app.sdk.initializeBackbase
import com.backbase.android.app.sdk.startKoinIfNotStarted
import com.backbase.android.clients.auth.AuthClient
import com.backbase.android.core.networking.error.BBChainErrorResponseResolver
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.fido.FidoUafFacetUtils
import com.backbase.android.identity.journey.authentication.initAuthenticationJourney
import com.backbase.android.identity.journey.authentication.stopAuthenticationJourney
import com.backbase.android.identity.journey.authentication.utils.TAG
import com.backbase.android.observability.Tracker
import com.backbase.android.observability.event.ScreenViewEvent
import com.backbase.android.observability.event.UserActionEvent
import com.backbase.android.uitest.screen.common.IdlingResourceRule
import com.backbase.modelbank.retailbankingapp.journey.contacts.injectBusinessContactsManagerJourney
import com.backbase.modelbank.retailbankingapp.journey.setupJourneys
import com.backbase.modelbank.retailbankingapp.workspaces.injectWorkspacesJourney
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.analytics
import com.google.firebase.analytics.logEvent
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.CoroutineScope
import org.koin.android.ext.android.get
import org.koin.android.ext.android.getKoin
import org.koin.android.ext.android.inject
import org.koin.core.context.loadKoinModules
import java.net.HttpURLConnection

class RetailApplication : Application() {

    private val scope: CoroutineScope by inject(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER)

    private val tracker: Tracker by inject()
    private val appRatingHandler: AppRatingHandler by inject()
    private val initializationResource = CountingIdlingResource("App initialized").apply {
        increment()
    }

    override fun onCreate() {
        super.onCreate()
        BBLogger.setLogLevel(
            if (BuildConfig.DEBUG) {
                BBLogger.LogLevel.DEBUG
            } else {
                BBLogger.LogLevel.ERROR
            }
        )

        BBLogger.debug(TAG, "Facet ID: <${FidoUafFacetUtils.getFacetID(this)}>")

        startKoinIfNotStarted()

        initializeBackbase()
        initializeAuthClient(CompositeSessionListener)

        setupDependencies()
        setupAnalytics()

        initAuthenticationJourney()

        val authErrorResolvers = createAuthErrorResponseResolvers(get(), getKoin().getOrNull())
        if (authErrorResolvers.isNotEmpty()) {
            Backbase.requireInstance().registerErrorResponseResolver(
                HttpURLConnection.HTTP_UNAUTHORIZED,
                BBChainErrorResponseResolver(*authErrorResolvers.toTypedArray())
            )
        } else {
            BBLogger.warning(
                TAG,
                "No session expiration handling available for <${get<AuthClient>().javaClass.name}>"
            )
        }

        setupJourneys()

        initializationResource.decrement()
    }

    override fun onTerminate() {
        stopAuthenticationJourney()
        super.onTerminate()
    }

    private fun setupDependencies() {
        loadKoinModules(
            getDependenciesDeclaration(),
        )
        injectWorkspacesJourney()
        injectBusinessContactsManagerJourney()
    }


    private fun setupAnalytics() {
        tracker.subscribe(this, ScreenViewEvent::class, scope) { event ->
            // In this code block we can start receiving events from the analytics framework.
            // After that, you can start forwarding it to the Analytics tools of your choice.
            // Here we receive the Screen View Events.

            // Samples (Actual method call could be different, please refer to the actual Analytics tools documentation)
            Firebase.analytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW) {
                param(FirebaseAnalytics.Param.SCREEN_NAME, event.name)
            }
            // Adjust.screen(${event.name})
            BBLogger.debug("Tracker", "Tracked screen view: ${event.name}")
            appRatingHandler.handleEvent(event.name)

        }
        tracker.subscribe(this, UserActionEvent::class, scope) { event ->
            // Same can be done with the User Action Events.

            val bundle = Bundle().apply {
                putString("Journey", event.journey)
                putString("Event", event.name)
            }
            Firebase.analytics.logEvent("user_action", bundle)

            BBLogger.debug("Tracker", "UserActionEvent: ${event.name}")
            appRatingHandler.handleEvent(event.name)
        }
    }

    internal companion object {
        /**
         * Test rule that allows waiting for the given [instance] to be initialized before continuing. Should be applied
         * as an [org.junit.Rule].
         */
        @Suppress("FunctionName") // Factory
        internal fun InitializationRule(
            instance: RetailApplication =
                InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as RetailApplication
        ) = IdlingResourceRule(instance.initializationResource)
    }
}
