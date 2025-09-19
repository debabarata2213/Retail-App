package com.backbase.android.app.notifications

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

internal class NotificationStoreTest {

    private lateinit var notificationStore: NotificationStore

    @Before
    fun setUp() {
        notificationStore = NotificationStore()
    }

    @Test
    fun `storeNotification - should store the notification`() {
        // Arrange
        val notification = NotificationRoutingData(id = "1", routing = null)

        // Act
        notificationStore.storeNotification(notification)

        // Assert
        assertEquals(notification, notificationStore.getPendingNotification())
    }

    @Test
    fun `getPendingNotification - should return null when no notification is stored`() {
        // Act
        val pendingNotification = notificationStore.getPendingNotification()

        // Assert
        assertNull(pendingNotification)
    }

    @Test
    fun `getPendingNotification - should return the stored notification`() {
        // Arrange
        val notification = NotificationRoutingData(id = "2", routing = null)
        notificationStore.storeNotification(notification)

        // Act
        val pendingNotification = notificationStore.getPendingNotification()

        // Assert
        assertEquals(notification, pendingNotification)
    }

    @Test
    fun `clearNotification - should clear the stored notification`() {
        // Arrange
        val notification = NotificationRoutingData(id = "3", routing = null)
        notificationStore.storeNotification(notification)

        // Act
        notificationStore.clearNotification()

        // Assert
        assertNull(notificationStore.getPendingNotification())
    }

    @Test
    fun `clearNotification - should not affect other notifications`() {
        // Arrange
        val notification1 = NotificationRoutingData(id = "4", routing = null)
        val notification2 = NotificationRoutingData(id = "5", routing = null)
        notificationStore.storeNotification(notification1)

        // Act
        notificationStore.clearNotification()
        notificationStore.storeNotification(notification2)

        // Assert
        assertEquals(notification2, notificationStore.getPendingNotification())
    }
}
