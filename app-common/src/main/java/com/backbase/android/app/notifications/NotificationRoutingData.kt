/*
 * Created by Backbase R&D B.V. on 27/09/2024.
 */
package com.backbase.android.app.notifications

import com.backbase.mobilenotifications.core.model.PushCampaign
import com.backbase.mobilenotifications.core.model.PushNotification
import com.backbase.mobilenotifications.core.model.Routing

/**
 * Data class representing the routing data for a notification.
 *
 * @property id The unique identifier of the notification.
 * @property routing The routing information for the notification.
 */
data class NotificationRoutingData(
    val id: String,
    val routing: Routing? = null,
    val campaign: PushCampaign? = null
)

/**
 * Extension function to convert a [PushNotification] to a [NotificationRoutingData].
 */
fun PushNotification.toNotificationRoutingData() = NotificationRoutingData(
    id = id,
    routing = routing,
    campaign = campaign,
)
