/*
 * Created by Backbase R&D B.V. on 22/08/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import com.backbase.android.app.AppRouting
import com.backbase.android.journey.dashboard.quickactions.config.QuickActionItemConfiguration
import com.backbase.android.journey.dashboard.quickactions.router.QuickActionItemNavigationAction

/**
 * Implementation of the [QuickActionItemNavigationAction] interface for handling quick action tiles on dashboard.
 *
 * @property appRouting The [AppRouting] instance used to manage navigation within the app.
 */
internal class QuickActionItemNavigationActionImpl(
    private val appRouting: AppRouting,
) : QuickActionItemNavigationAction {

    override fun navigate(quickActionItemConfiguration: QuickActionItemConfiguration) {
        quickActionItemConfiguration.action(appRouting.getNavController())
    }
}

