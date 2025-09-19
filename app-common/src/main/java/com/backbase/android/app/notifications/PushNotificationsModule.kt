/*
 * Created by Backbase R&D B.V. on 05/07/2024.
 */
package com.backbase.android.app.notifications

import com.backbase.android.app.apiRoot
import com.backbase.mobilenotifications.core.NotificationsFramework
import com.backbase.mobilenotifications.core.component.InAppNotificationPresenter
import com.backbase.mobilenotifications.core.component.NotificationHandlerProvider
import com.backbase.mobilenotifications.core.component.PushNotificationService
import com.backbase.mobilenotifications.core.component.TokenSynchronizerClient
import com.backbase.mobilenotifications.core.component.devicemanagement.DeviceManagementTokenSynchronizer
import com.backbase.mobilenotifications.core.metricusecase.PushCampaignMetricCapture
import com.backbase.mobilenotifications.core.metricusecase.PushNotificationInteractionsUseCase
import com.backbase.mobilenotifications.core.model.NotificationSettings
import com.backbase.mobilenotifications.gen_2_metric_client_1_push_notification_interactions_usecase.Gen2MetricClient1PushNotificationInteractionsUseCaseImpl
import org.koin.android.ext.koin.androidApplication
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module

enum class PushNotificationPlatform(val platformName: String) {
    /**
     * Platform identifier which can be configured to [pushNotificationServicePlatform] for Google devices. This
     * is the default value passed to the Notification SDK.
     */
    FIREBASE("android"),

    /**
     * Platform identifier which can be configured to [pushNotificationServicePlatform] for Huawei devices.
     */
    HUAWEI("huawei"),
}

/**
 * Configures and registers dependencies for the push notifications module.
 *
 * This function sets up the required dependencies for handling push notifications
 * within the application using a [Module]. It allows for
 * customization of the platform, service, handler provider, presenter, settings,
 * router, and icon resolver through a lambda block that initializes the
 * [PushNotificationDependenciesScope].
 *
 * Example usage:
 * ```
 * val myModule = pushNotificationsModule {
 *     platform = PushNotificationPlatform.FIREBASE
 *     service = { FirebasePushNotificationService(...) }
 *     handlerProvider = { DefaultNotificationHandlerProvider(...) }
 *     inAppNotificationPresenter = { NudgePresenterImpl(...) }
 *     notificationSettings = { NotificationSettings(...) }
 *     router = { PushNotificationRouterImpl(...) }
 *     iconResolver = { PushNotificationIconResolver(...) }
 * }
 * ```
 *
 * @param block A lambda with [PushNotificationDependenciesScope] as its receiver to configure
 *              custom definitions for push notification dependencies.
 * @return A configured DI [Module] containing the push notification components.
 */
fun pushNotificationsModule(
    block: PushNotificationDependenciesScope.() -> Unit
): Module = module {
    val dependencies = PushNotificationDependenciesScope().apply(block)

    single<PushNotificationPlatform> {
        dependencies.platform
    }

    single {
        DeviceManagementTokenSynchronizer(
            context = get(),
            apiUrl = "${apiRoot()}/device-management-service",
            platform = dependencies.platform.platformName
        )
    }

    single(definition = dependencies.handlerProvider)

    single(definition = dependencies.notificationSettings)

    single<InAppNotificationPresenter>(definition = dependencies.inAppNotificationPresenter)

    single<PushNotificationService>(definition = dependencies.service)

    single<NotificationRouter>(definition = dependencies.router)

    single<PushNotificationIconResolver>(definition = dependencies.iconResolver)

    single<PushNotificationInteractionsUseCase> {
        Gen2MetricClient1PushNotificationInteractionsUseCaseImpl(get())
    }

    single<PushCampaignMetricCapture> {
        PushCampaignMetricCapture(get())
    }

    single {
        NotificationsFramework {
            context = androidApplication()
            handlerProvider = get()
            appStateProvider = get<PushNotificationsAppStateProvider>()
            tokenSynchronizerClient = get()
            inAppNotificationPresenter = get()
            notificationSettings = get()
            systemNotificationManager = get()
            pushNotificationService = get()
            campaignMetricCapture = get()
        }
    }

    single<TokenSynchronizerClient> {
        object : TokenSynchronizerClient {
            override fun onDeviceTokenReceived(token: String) {
                get<DeviceManagementTokenSynchronizer>().token = token
            }
        }
    }

    single {
        PushNotificationsAppStateProvider().apply {
            listenToSessionState()
        }
    }

    single {
        NotificationsFramework.newDefaultSystemNotificationManager(
            get(),
            get(),
            NotificationsFramework.newDefaultRemoteMessageParser()
        )
    }

    single {
        NotificationStore()
    }
}

/**
 * A scope for defining dependencies required by the push notifications module.
 *
 * This class holds the definitions for various components necessary for handling
 * push notifications, including the platform, service, handler provider, in-app
 * notification presenter, notification settings, router, and icon resolver. These
 * definitions are intended to be set via a lambda block passed to the
 * [pushNotificationsModule] function.
 */
class PushNotificationDependenciesScope internal constructor() {
    /**
     * The definition for the [PushNotificationPlatform] used for handling push notifications
     * specific to the platform (e.g., Android, iOS).
     */
    lateinit var platform: PushNotificationPlatform

    /**
     * The definition for the [PushNotificationService] responsible for managing
     * push notification operations.
     */
    lateinit var service: Definition<PushNotificationService>

    /**
     * The definition for the [NotificationHandlerProvider] which supplies
     * handlers for processing incoming notifications.
     */
    lateinit var handlerProvider: Definition<NotificationHandlerProvider>

    /**
     * The definition for the [InAppNotificationPresenter] used for
     * presenting notifications within the app.
     */
    lateinit var inAppNotificationPresenter: Definition<InAppNotificationPresenter>

    /**
     * The definition for the [NotificationSettings] that configure notification behavior and preferences.
     */
    var notificationSettings: Definition<NotificationSettings> = {
        NotificationSettings()
    }

    /**
     * The definition for the [NotificationRouter] used for navigating as a
     * result of notification actions.
     */
    lateinit var router: Definition<NotificationRouter>

    /**
     * The definition for the [PushNotificationIconResolver] for resolving notification
     * icons based on different states and types.
     */
    lateinit var iconResolver: Definition<PushNotificationIconResolver>
}
