/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.modelbank.retailbankingapp.menu.provider

import android.view.MenuItem
import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.app.menu.topbar.TopHeaderBarRouter
import com.backbase.android.retail.journey.more.MoreJourney
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.profile.PROFILE_HEADER_MORE_JOURNEY_INSTANCE_ID
import com.backbase.android.design.R as DesignSystem

/**
 * Implementation of [TopHeaderBarRouter] for the Retail application.
 * This class handles the navigation actions for menu items in the top header bar.
 *
 * @param appRouting The [AppRouting] used for navigation.
 */
internal class RetailTopHeaderBarRouterImpl(
    private val appRouting: AppRouting,
) : TopHeaderBarRouter {

    override fun onMenuItemClick(menuItem: MenuItem): Boolean {
        return when (menuItem.itemId) {
            DesignSystem.id.avatar -> {
                appRouting.getNavController().navigate(
                    R.id.action_global_to_profileHeaderMoreJourney,
                    bundleOf(MoreJourney.INSTANCE_ID to PROFILE_HEADER_MORE_JOURNEY_INSTANCE_ID)
                )
                true
            }

            R.id.notifications -> {
                appRouting.getNavController().navigate(
                    R.id.action_to_notificationsJourney
                )
                true
            }

            else -> false
        }
    }
}
