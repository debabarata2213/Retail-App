/*
* Created by Backbase R&D B.V. on 22/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenNavigateUpAction

/**
 * Account screen navigation up from dashboard journey account tile.
 *
 * @property appRouter The [AppRouting] instance used for navigation.
 */
internal class AccountsScreenNavigateUpActionImpl(
    private val appRouter: AppRouting,
) : AccountsScreenNavigateUpAction {

    override fun navigate() {
        appRouter.getNavController().popBackStack()
    }
}
