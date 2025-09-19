/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.modelbank.businessbankingapp.menu.provider

import android.view.MenuItem
import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.app.menu.topbar.TopHeaderBarRouter
import com.backbase.android.retail.journey.more.MoreJourney
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.moremenu.BUSINESS_PROFILE_HEADER_MORE_JOURNEY_INSTANCE_ID
import com.backbase.android.design.R as DesignR

/**
 *  The router implementation of TopHeaderBarRouter. To handle header menu item click.
 */
internal class BusinessTopHeaderBarRouterImpl(
    private val appRouting: AppRouting
) : TopHeaderBarRouter {
    override fun onMenuItemClick(menuItem: MenuItem): Boolean {
        val navController = appRouting.getNavController()

        return when (menuItem.itemId) {
            DesignR.id.avatar -> {
                navController.navigate(
                    R.id.action_global_more_journey,
                    bundleOf(MoreJourney.INSTANCE_ID to BUSINESS_PROFILE_HEADER_MORE_JOURNEY_INSTANCE_ID)
                )
                true
            }

            R.id.notifications -> {
                navController.navigate(R.id.action_to_notificationsJourney)
                true
            }

            else -> false
        }
    }
}