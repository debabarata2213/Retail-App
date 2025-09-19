package com.backbase.modelbank.retailbankingapp.journey.depositswitch

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.directdepositswitch.navigation.SetUpManuallyScreenGoToAccountsNavigationAction

/**
 * Implementation of the [SetUpManuallyScreenGoToAccountsNavigationAction] interface.
 *
 * @property appRouting The [AppRouting] instance used for navigation.
 */
internal class SetUpManuallyScreenGoToAccountsNavigationActionImpl(
    private val appRouting: AppRouting,
) : SetUpManuallyScreenGoToAccountsNavigationAction {

    override fun navigate() {
        appRouting.getNavController().popBackStack()
    }
}
