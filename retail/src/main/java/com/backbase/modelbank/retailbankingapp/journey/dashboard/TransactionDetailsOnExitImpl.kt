/*
* Created by Backbase R&D B.V. on 22/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionDetailsOnExit

/**
 * Transaction details screen from dashboard journey account tile.
 *
 * @property appRouter The [AppRouting] instance used to navigate within the application.
 */
internal class TransactionDetailsOnExitImpl(
    private val appRouter: AppRouting,
) : TransactionDetailsOnExit {

    override fun navigate() {
        appRouter.getNavController().popBackStack()
    }
}
