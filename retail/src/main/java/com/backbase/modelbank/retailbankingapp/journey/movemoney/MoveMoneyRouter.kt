/*
* Created by Backbase R&D B.V. on 11/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.movemoney

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.more.MoreRouter

/**
 * A router for the MoveMoneyHub feature.
 *
 * @property appRouting The [AppRouting] used for navigation.
 */
internal class MoveMoneyRouter(
    private val appRouting: AppRouting,
) : MoreRouter {

    override fun onExit(navigationActionId: Int, args: Bundle?) {
        appRouting.getNavController().navigate(navigationActionId, args)
    }
}
