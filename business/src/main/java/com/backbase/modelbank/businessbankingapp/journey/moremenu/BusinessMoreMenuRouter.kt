/*
* Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.moremenu

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.more.MoreRouter
import com.backbase.modelbank.businessbankingapp.R

/**
 * Router implementation for more
 */
internal class BusinessMoreMenuRouter(private val appNavigator: AppRouting) : MoreRouter {

    override fun onContextSwitcherClicked() {
        super.onContextSwitcherClicked()
        appNavigator.getNavController()
            .navigate(R.id.action_moreListFragment_to_workspace_switcher_bottom_sheet)
    }

    override fun onExit(navigationActionId: Int, args: Bundle?) {
        appNavigator.getNavController().navigate(navigationActionId, args)
    }
}
