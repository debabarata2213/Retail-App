/*
 * Created by Backbase R&D B.V. on 27/09/2024.
 */
package com.backbase.android.app.notifications

/**
 * Interface for handling notification routing data.
 */
interface NotificationRoutingStrategy {

    val isLoginRequired: Boolean
        get() = true

    /**
     * Routes to the appropriate screen based on the given notification data.
     *
     * @param notificationRoutingData The data from the notification that is used to determine the screen.
     */
    fun route(notificationRoutingData: NotificationRoutingData)
}
