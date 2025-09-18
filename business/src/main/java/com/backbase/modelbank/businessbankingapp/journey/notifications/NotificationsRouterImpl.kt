/*
 * Created by Backbase R&D B.V. on 27/09/2024.
 */
package com.backbase.modelbank.businessbankingapp.journey.notifications

import com.backbase.android.app.AppRouting
import com.backbase.engagementchannels.notifications.NotificationsRouter

/**
 * Implementation of [NotificationsRouter].
 *
 * @property appRouting The [AppRouting] instance.
 */
internal class NotificationsRouterImpl(
    private val appRouting: AppRouting,
): NotificationsRouter {

    override fun onExit() {
        appRouting.getNavController().popBackStack()
    }
}
