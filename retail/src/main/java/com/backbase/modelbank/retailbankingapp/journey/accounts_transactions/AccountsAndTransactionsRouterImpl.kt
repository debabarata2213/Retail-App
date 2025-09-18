/*
 * Created by Backbase R&D B.V. on 27/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsRouter

internal class AccountsAndTransactionsRouterImpl(
    private val appRouting: AppRouting,
): AccountsAndTransactionsRouter {

    override fun onExit() {
        appRouting.getNavController().popBackStack()
    }
}
