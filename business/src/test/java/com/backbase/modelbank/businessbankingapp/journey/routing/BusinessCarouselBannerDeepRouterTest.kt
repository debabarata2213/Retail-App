package com.backbase.modelbank.businessbankingapp.journey.routing

import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.engagementchannels.banners.usecase.dto.CarouselDeepRouting
import com.backbase.modelbank.businessbankingapp.journey.BusinessCarouselBannerDeepRouter
import io.mockk.mockk
import io.mockk.slot
import io.mockk.verify
import org.junit.Before
import org.junit.Test

class BusinessCarouselBannerDeepRouterTest {

    private lateinit var notificationRouter: NotificationRouter
    private lateinit var businessCarouselBannerDeepRouter: BusinessCarouselBannerDeepRouter

    @Before
    fun setUp() {
        notificationRouter = mockk<NotificationRouter>(relaxed = true)
        businessCarouselBannerDeepRouter = BusinessCarouselBannerDeepRouter(notificationRouter)
    }

    @Test
    fun `test navigateTo calls routeNotification with correct data`() {
        // Arrange
        val deepRouting = CarouselDeepRouting {
            whereTo = "someDestination"
            data = mapOf("key" to "value")
        }

        val slot = slot<NotificationRoutingData>()

        // Act
        businessCarouselBannerDeepRouter.navigateTo(deepRouting)

        // Assert
        verify { notificationRouter.routeNotification(capture(slot)) }
        val capturedData = slot.captured

        assert(capturedData.id == deepRouting.hashCode().toString())
        assert(capturedData.routing?.whereTo == deepRouting.whereTo)
        assert(capturedData.routing?.data == deepRouting.data)
    }
}