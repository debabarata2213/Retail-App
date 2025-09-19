package com.backbase.modelbank.retailbankingapp.journey.banner

import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationStore
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import com.backbase.modelbank.retailbankingapp.engagement.engagementModule
import com.backbase.modelbank.retailbankingapp.journey.pockets.pocketsModule
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.RetailPushNotificationRouter
import io.mockk.mockk
import org.junit.Test
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.test.check.checkModules

internal class RetailBannerModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(
            module {
                single<AppRouting> {
                    mockk<AppRouting>()
                }
                single<NotificationRouter> {
                    RetailPushNotificationRouter(
                        mockk(),
                        mockk(),
                        NotificationStore(),
                        mockk()
                    )
                }
            },
            pocketsModule(),
            engagementModule(),
            carouselBannerModule(),
        )
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}