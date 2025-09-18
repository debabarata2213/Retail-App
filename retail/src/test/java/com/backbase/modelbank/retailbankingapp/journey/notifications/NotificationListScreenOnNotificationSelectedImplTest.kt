package com.backbase.modelbank.retailbankingapp.journey.notifications

import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.engagementchannels.notifications.dto.Level
import com.backbase.engagementchannels.notifications.dto.Notification
import com.backbase.engagementchannels.notifications.dto.Routing
import com.backbase.engagementchannels.notifications.screen.notification_list.NotificationListScreenOnNotificationSelected
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test
import java.util.Date

internal class NotificationListScreenOnNotificationSelectedImplTest {

    private val notificationRouter: NotificationRouter = mockk()

    // Create an instance of the class under test
    private val notificationListScreenOnNotificationSelected: NotificationListScreenOnNotificationSelected =
        NotificationListScreenOnNotificationSelectedImpl(notificationRouter)

    @Test
    fun `should route notification when navigate is called`() {
        // Arrange
        val notification = Notification.Builder()
            .setId("61")
            .setTitle("Test notification")
            .setMessage("this is a test message")
            .setLevel(Level.INFO)
            .setOrigin("origin")
            .setIsRead(false)
            .setCreatedOn(Date())
            .setRouting(
                Routing.Builder()
                    .setWhereTo("someDestination")
                    .setData(mapOf("key" to "value"))
                    .build()
            )
            .build()

        every { notificationRouter.routeNotification(any()) } just Runs

        // Act
        notificationListScreenOnNotificationSelected.navigate(notification)

        // Assert
        verify(exactly = 1) {
            notificationRouter.routeNotification(
                match { routingData ->
                    routingData.id == "61" &&
                            routingData.routing?.whereTo == "someDestination" &&
                            routingData.routing?.data == mapOf("key" to "value")
                }
            )
        }
    }

    @Test
    fun `should convert Routing to NotificationRoutingData correctly`() {
        // Arrange
        val routing = Routing.Builder()
            .setWhereTo("destination")
            .setData(mapOf("param" to "testValue"))
            .build()

        val notification = Notification.Builder()
            .setId("61")
            .setTitle("Test notification")
            .setMessage("this is a test message")
            .setLevel(Level.INFO)
            .setOrigin("origin")
            .setIsRead(false)
            .setCreatedOn(Date())
            .setRouting(routing)
            .build()

        every { notificationRouter.routeNotification(any()) } just Runs

        // Act
        notificationListScreenOnNotificationSelected.navigate(notification)

        // Assert
        verify {
            notificationRouter.routeNotification(
                match { routingData ->
                    routingData.id == "61" &&
                            routingData.routing?.whereTo == "destination" &&
                            routingData.routing?.data == mapOf("param" to "testValue")
                }
            )
        }
    }
}
