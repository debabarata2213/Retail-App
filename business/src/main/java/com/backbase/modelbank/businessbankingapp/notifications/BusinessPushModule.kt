/*
* Created by Backbase R&D B.V. on 12/07/2024.
*/

package com.backbase.modelbank.businessbankingapp.notifications

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationStore
import com.backbase.android.app.notifications.PushNotificationPlatform
import com.backbase.android.app.notifications.PushNotificationsAppStateProvider
import com.backbase.android.app.notifications.pushNotificationsModule
import com.backbase.android.app.notifications.toNotificationRoutingData
import com.backbase.mobilenotifications.firebase.FirebasePushNotificationService
import com.backbase.mobilenotifications.presentation.NudgePresenterImpl
import com.backbase.mobilenotifications.presentation.handler.DefaultNotificationHandlerProvider
import org.koin.core.module.Module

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
                    BusinessNoRoutingNotificationHandler(
                        BusinessPushNotificationIconResolver(),
                        get()
                    )
                )
            )
        }
        inAppNotificationPresenter = {
            NudgePresenterImpl(this@pushNotificationModule)
        }
        router = {
            BusinessPushNotificationRouter(
                appRouting = get<AppRouting>(),
                appStateProvider = get<PushNotificationsAppStateProvider>(),
                notificationStore = get<NotificationStore>()
            )
        }
        iconResolver = {
            BusinessPushNotificationIconResolver()
        }
    }
