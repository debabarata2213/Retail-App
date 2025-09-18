/*
* Created by Backbase R&D B.V. on 11/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.help

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.more.MoreRouter

/**
 * A router for the HelpHub feature.
 *
 * @property appRouting The [AppRouting] used for navigation.
 */
internal class HelpRouter(
    private val appRouting: AppRouting,
) : MoreRouter {

    override fun onExit(navigationActionId: Int, args: Bundle?) {
        appRouting.getNavController().navigate(navigationActionId, args)
    }
}
