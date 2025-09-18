/*
 * Created by Backbase R&D B.V. on 01/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.overlay

import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.android.core.utils.BBLogger
import com.backbase.engagementchannels.banners.overlays.navigation.OverlaysDeepRouter
import com.backbase.engagementchannels.banners.overlays.usecase.dto.Interaction
import com.backbase.engagementchannels.banners.overlays.usecase.dto.Routing
import java.util.UUID

/**
 * A deep router implementation for handling overlays deep links.
 *
 * @property notificationRouter The router for handling notifications.
 */
internal class OverlaysDeepRouterImpl(
    private val notificationRouter: NotificationRouter,
) : OverlaysDeepRouter {

    override fun navigateTo(routing: Routing) {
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

    /**
     * A deep router implementation for handling overlays external apis.
     * @param engagementId A unique identifier (UUID) representing the engagement.
     * @param url A string representing the external URL.
     */
    override fun callExternalApi(engagementId: UUID, url: String) {
        BBLogger.debug("OverlaysDeepRouterImpl", "engagementId=$engagementId, url=$url")
    }
}
