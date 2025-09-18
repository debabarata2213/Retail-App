/*
* Created by Backbase R&D B.V. on 12/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.notifications

import com.backbase.android.app.notifications.PushNotificationIconResolver
import com.backbase.mobilenotifications.core.component.NotificationHandler
import com.backbase.mobilenotifications.core.metricusecase.PushCampaignMetricCapture
import com.backbase.mobilenotifications.core.model.PushNotification
import com.backbase.mobilenotifications.core.model.Routing
import com.backbase.mobilenotifications.core.model.UINotification
import com.backbase.mobilenotifications.presentation.UINotificationSimple

/**
 * To consider a notification as an in-app notification, there are certain conditions to match.
 * Even though they match,  a notification sometimes can not be shown as an in-app notification.
 * For example; if there is no routing(@see [PushNotification.routing]) info in the payload of the notification, it won't be
 * an in-app notification as there is no proper [NotificationHandler] to handle that type of notification.
 * And this would cause issues or even crashes.
 * To avoid this may happen, this default [NotificationHandler] for notifications without routing is added.
 *
 * What this class does is simply to create an in-app notification and there will be nothing when tapped,
 * as there is no routing related to that notification.
 */
internal class BusinessNoRoutingNotificationHandler(
    private val resolveIcon: PushNotificationIconResolver = { _, _ -> 0 },
    private val campaignMetricCapture: PushCampaignMetricCapture
) : NotificationHandler {

    override fun canHandle(routing: Routing?): Boolean = routing == null

    override fun createUINotification(
        notification: PushNotification,
        callback: (UINotification?) -> Unit
    ) {
        callback(
            UINotificationSimple(
                title = notification.title,
                body = notification.body,
                icon = resolveIcon(notification.level, notification.routing),
                onTap = {
                    campaignMetricCapture.invoke(notification.campaign)
                }
            )
        )
    }
}
