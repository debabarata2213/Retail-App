/*
 * Created by Backbase R&D B.V. on 12/07/2024.
 */
package com.backbase.modelbank.retailbankingapp.pushnotifications

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationStore
import com.backbase.android.app.notifications.PushNotificationPlatform
import com.backbase.android.app.notifications.PushNotificationsAppStateProvider
import com.backbase.android.app.notifications.pushNotificationsModule
import com.backbase.android.app.notifications.toNotificationRoutingData
import com.backbase.android.identity.journey.authentication.AuthenticationConfiguration
import com.backbase.mobilenotifications.firebase.FirebasePushNotificationService
import com.backbase.mobilenotifications.presentation.NudgePresenterImpl
import com.backbase.mobilenotifications.presentation.handler.DefaultNotificationHandlerProvider
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.RetailPushNotificationRouter
import org.koin.core.module.Module

/**
 * Extension function to configure the push notification module for the retail application.
 */
internal fun Application.pushNotificationModule(): Module =
    pushNotificationsModule {
        platform = PushNotificationPlatform.FIREBASE
        service = {
            FirebasePushNotificationService()
        }
        handlerProvider = {
            DefaultNotificationHandlerProvider(
                captureClick = get(),
                route = {
                    get<NotificationRouter>().routeNotification(
                        it.toNotificationRoutingData()
                    )
                },
                resolveIcon = get(),
                handlers = listOf(
                    RetailNoRoutingNotificationHandler(resolveIcon = get(), captureClick = get())
                )
            )
        }
        inAppNotificationPresenter = {
            NudgePresenterImpl(this@pushNotificationModule)
        }
        router = {
            RetailPushNotificationRouter(
                appRouting = get<AppRouting>(),
                appStateProvider = get<PushNotificationsAppStateProvider>(),
                notificationStore = get<NotificationStore>(),
                authenticationConfiguration = get<AuthenticationConfiguration>()
            )
        }
        iconResolver = {
            RetailPushNotificationIconResolver()
        }
    }
