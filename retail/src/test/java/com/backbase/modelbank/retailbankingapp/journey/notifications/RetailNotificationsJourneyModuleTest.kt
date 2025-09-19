package com.backbase.modelbank.retailbankingapp.journey.notifications

import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationStore
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.engagementchannels.notifications.NotificationsConfiguration
import com.backbase.engagementchannels.notifications.NotificationsJourneyScope
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.RetailPushNotificationRouter
import com.google.common.truth.Truth.assertThat
import io.mockk.mockk
import org.junit.Test
import org.koin.core.component.getScopeId
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.test.check.checkModules

internal class RetailNotificationsJourneyModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(
            module {
                single<NotificationRouter> {
                    RetailPushNotificationRouter(
                        mockk(),
                        mockk(),
                        NotificationStore(),
                        mockk()
                    )
                }
            },
            notificationsJourneyModule(setOf(DefaultsUserEntitlementFeature.NOTIFICATIONS))
        )
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }

    @Test
    fun `check notificationSettingsEnabled is false when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                notificationsJourneyModule(emptySet())
            )
        )

        val configuration = koinTestRule.koin.getOrCreateScope<NotificationsJourneyScope>(
            NotificationsJourneyScope::class.java.getScopeId()
        ).get<NotificationsConfiguration>()

        assertThat(configuration.notificationSettingsEnabled).isEqualTo(
            DeferredBoolean.Constant(false)
        )
    }
}
