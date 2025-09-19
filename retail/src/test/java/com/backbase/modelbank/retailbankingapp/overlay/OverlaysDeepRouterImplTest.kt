package com.backbase.modelbank.retailbankingapp.overlay

import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.engagementchannels.banners.overlays.navigation.OverlaysDeepRouter
import com.backbase.engagementchannels.banners.overlays.usecase.dto.Routing
import com.google.common.truth.Truth.assertThat
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class OverlaysDeepRouterImplTest {

    private val notificationRouter: NotificationRouter = mockk(relaxed = true)
    private val deepRouter: OverlaysDeepRouter = OverlaysDeepRouterImpl(notificationRouter)

    @Test
    fun `navigateTo should call routeNotification with correct parameters`() {
        // Arrange
        val routing = Routing {
            whereTo = "some_destination"
            data = mapOf("key1" to "value1", "key2" to "value2")
        }

        // Act
        deepRouter.navigateTo(routing)

        // Assert
        verify {
            notificationRouter.routeNotification(
                withArg { notificationData ->
                    assertThat(notificationData.id).isEqualTo(routing.hashCode().toString())
                    assertThat(notificationData.routing?.whereTo).isEqualTo(routing.whereTo)
                    assertThat(notificationData.routing?.data).isEqualTo(routing.data)
                }
            )
        }
    }

    @Test
    fun `navigateTo should handle null data in routing`() {
        // Arrange
        val routing = Routing {
            whereTo = "some_destination"
            data = null
        }

        // Act
        deepRouter.navigateTo(routing)

        // Assert
        verify {
            notificationRouter.routeNotification(
                withArg { notificationData ->
                    assertThat(notificationData.id).isEqualTo(routing.hashCode().toString())
                    assertThat(notificationData.routing?.whereTo).isEqualTo(routing.whereTo)
                    assertThat(notificationData.routing?.data).isNull()
                }
            )
        }
    }
}
