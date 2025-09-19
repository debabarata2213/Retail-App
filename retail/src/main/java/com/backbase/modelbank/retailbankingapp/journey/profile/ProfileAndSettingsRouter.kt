/*
 * Created by Backbase R&D B.V. on 17/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.profile

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.more.MoreRouter
import com.backbase.modelbank.retailbankingapp.R

/**
 * Router for the Header Profile and Settings More Journeys.
 *
 * @property appRouting The [AppRouting] to use for navigation.
 */
internal class ProfileAndSettingsRouter(
    private val appRouting: AppRouting,
) : MoreRouter {

    override fun onExit(navigationActionId: Int, args: Bundle?) {
        appRouting.getNavController().navigate(navigationActionId, args)
    }

    override fun onContextSwitcherClicked() {
        super.onContextSwitcherClicked()
        appRouting.getNavController().navigate(R.id.action_global_to_workspaceSwitcherJourney)
    }
}
