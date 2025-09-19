/*
 * Created by Backbase R&D B.V. on 27/09/2024.
 */
package com.backbase.modelbank.businessbankingapp.journey.notifications

import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.engagementchannels.notifications.dto.Notification
import com.backbase.engagementchannels.notifications.dto.Routing
import com.backbase.engagementchannels.notifications.screen.notification_list.NotificationListScreenOnNotificationSelected

internal class NotificationListScreenOnNotificationSelectedImpl(
    private val notificationRouter: NotificationRouter,
) : NotificationListScreenOnNotificationSelected {

    override fun navigate(notification: Notification) {
        notificationRouter.routeNotification(
            NotificationRoutingData(
                id = notification.id,
                routing = notification.routing.toRouting()
            )
        )
    }

    private fun Routing.toRouting(): com.backbase.mobilenotifications.core.model.Routing =
        com.backbase.mobilenotifications.core.model.Routing(
            whereTo = this.whereTo,
            data = this.data
        )
}
