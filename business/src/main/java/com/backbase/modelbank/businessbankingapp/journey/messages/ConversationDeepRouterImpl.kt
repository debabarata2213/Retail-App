/*
 * Created by Backbase R&D B.V. on 01/10/2024.
 */
package com.backbase.modelbank.businessbankingapp.journey.messages

import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.engagementchannels.messages.conversation.routers.ConversationDeepRouter
import com.backbase.engagementchannels.messages.dto.DeepRouting

/**
 * A deep router implementation for handling overlays deep links.
 *
 * @property notificationRouter The router for handling notifications.
 */
internal class ConversationDeepRouterImpl(
    private val notificationRouter: NotificationRouter,
) : ConversationDeepRouter {

    override fun navigateTo(routing: DeepRouting) {
        notificationRouter.routeNotification(
            NotificationRoutingData(
                id = routing.hashCode().toString(),
                routing = com.backbase.mobilenotifications.core.model.Routing(
                    whereTo = routing.whereTo,
                    data = routing.data
                )
            )
        )
    }
}
