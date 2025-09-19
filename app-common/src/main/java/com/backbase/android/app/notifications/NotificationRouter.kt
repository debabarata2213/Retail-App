/*
* Created by Backbase R&D B.V. on 12/07/2024.
*/
package com.backbase.android.app.notifications

import com.backbase.mobilenotifications.core.model.PushNotification
import com.backbase.mobilenotifications.core.model.Routing

typealias PushNotificationIconResolver = (level: PushNotification.Level, routing: Routing?) -> Int

/**
 * NotificationRouter class that applies the appropriate routing strategy.
 */
interface NotificationRouter {

    /**
     * Decides which screen to navigate to based on the notification data.
     *
     * @param notificationData The notification data that contains routing information.
     */
    fun routeNotification(notificationData: NotificationRoutingData)

    /**
     * Selects the appropriate routing strategy based on the notification type.
     *
     * @param notificationData The notification data used to determine the strategy.
     *
     * @return The selected [NotificationRoutingStrategy].
     */
    fun selectRoutingStrategy(notificationData: NotificationRoutingData): NotificationRoutingStrategy
}
