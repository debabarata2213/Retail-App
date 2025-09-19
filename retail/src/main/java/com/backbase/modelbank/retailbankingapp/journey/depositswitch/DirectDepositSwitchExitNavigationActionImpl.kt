/*
 * Created by Backbase R&D B.V. on 02/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.depositswitch

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchJourney
import com.backbase.android.retail.journey.directdepositswitch.navigation.DirectDepositSwitchExitNavigationAction

/**
 * An implementation of [DirectDepositSwitchExitNavigationAction] to navigate back from the [DirectDepositSwitchJourney].
 *
 * @property appRouting The [AppRouting] instance to use for navigation.
 */
internal class DirectDepositSwitchExitNavigationActionImpl(
    private val appRouting: AppRouting,
) : DirectDepositSwitchExitNavigationAction {

    override fun navigate() {
        appRouting.getNavController().popBackStack()
    }
}
