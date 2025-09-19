/*
* Created by Backbase R&D B.V. on 08/04/2025.
*/
package com.backbase.modelbank.businessbankingapp.journey.banner.carousel

import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.engagementchannels.banners.routers.CarouselBannerDeepRouter
import com.backbase.engagementchannels.banners.usecase.dto.CarouselDeepRouting

/**
 * The deep router for the carousel banners.
 *
 * @property notificationRouter The notification router.
 */
class BusinessCarouselBannerDeepRouter(
    private val notificationRouter: NotificationRouter,
) : CarouselBannerDeepRouter {

    override fun navigateTo(deepRouting: CarouselDeepRouting) {
        notificationRouter.routeNotification(
            NotificationRoutingData(
                id = deepRouting.hashCode().toString(),
                routing = com.backbase.mobilenotifications.core.model.Routing(
                    whereTo = deepRouting.whereTo,
                    data = deepRouting.data
                )
            )
        )
    }
}
