/*
 * Created by Backbase R&D B.V. on 01/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.rdh

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryExitNavigationAction

/**
 * An [RemoteDepositHistoryExitNavigationAction] implementation that navigates back in the navigation stack.
 *
 * @property appRouting The [AppRouting] instance used to access the navigation controller.
 */
internal class RdhExitNavigationAction(
    private val appRouting: AppRouting,
) : RemoteDepositHistoryExitNavigationAction {

    override fun navigate() {
        appRouting.getNavController().popBackStack()
    }
}
