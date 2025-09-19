package com.backbase.android.app.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationManagerCompat
import com.backbase.android.app.COMMON_API_ROOT_QUALIFIER
import com.backbase.android.app.auth.CompositeSessionListener
import com.backbase.android.retail.journey.SessionEmitter
import com.backbase.mobilenotifications.core.component.InAppNotificationPresenter
import com.backbase.mobilenotifications.core.component.NotificationHandlerProvider
import com.backbase.mobilenotifications.core.component.PushNotificationService
import com.backbase.mobilenotifications.core.component.SystemNotificationManager
import com.backbase.mobilenotifications.core.component.TokenSynchronizerClient
import com.backbase.mobilenotifications.core.component.devicemanagement.DeviceManagementTokenSynchronizer
import com.backbase.mobilenotifications.core.model.NotificationSettings
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkClass
import org.junit.Rule
import org.junit.Test
import org.koin.core.component.get
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules
import org.koin.test.mock.MockProviderRule

class PushNotificationsModuleKtTest : AutoCloseKoinTest() {

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz ->
        mockkClass(clazz)
    }

    private val notificationManager = mockk<NotificationManager>().apply {
        every { createNotificationChannel(any()) } just Runs
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            module {
                single(qualifier = COMMON_API_ROOT_QUALIFIER) { "https://www.trabzonspor.org.tr/en" }
                single {
                    mockk<Context>().apply {
                        every { getSystemService(Context.NOTIFICATION_SERVICE) } returns notificationManager
                    }
                }
                single {
                    notificationManager
                }
                single<SessionEmitter> { CompositeSessionListener }
            },
            pushNotificationsModule {
                platform = PushNotificationPlatform.FIREBASE
                service = { mockk() }
                handlerProvider = { mockk() }
                inAppNotificationPresenter = { mockk() }
                notificationSettings = {
                    NotificationSettings(
                        notificationChannel = NotificationChannel(
                            "61",
                            "android-banking-apps",
                            NotificationManagerCompat.IMPORTANCE_HIGH
                        )
                    )
                }
                router = { mockk() }
                iconResolver = { mockk() }
            }
        )
    }

    @Test
    fun `verify pushNotificationsModule configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `check dependencies are available`() {
        get<PushNotificationPlatform>()
        get<DeviceManagementTokenSynchronizer>()
        get<NotificationHandlerProvider>()
        get<NotificationSettings>()
        get<InAppNotificationPresenter>()
        get<PushNotificationService>()
        get<NotificationRouter>()
        get<PushNotificationIconResolver>()
        get<TokenSynchronizerClient>()
        get<PushNotificationsAppStateProvider>()
        get<SystemNotificationManager>()
    }
}