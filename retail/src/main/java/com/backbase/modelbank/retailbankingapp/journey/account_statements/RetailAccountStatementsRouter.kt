/*
 * Created by Backbase R&D B.V. on 13/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.account_statements

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsRouter

/**
 * Exit router of [AccountStatementsJourney] used by [AccountsAndTransactionsJourney].
 *
 * @property appRouter The [AppRouting] instance that handles the navigation.
 */
class RetailAccountStatementsRouter(
    private val appRouter: AppRouting,
) : AccountStatementsRouter {

    override fun popAccountStatementsJourney() {
        appRouter.getNavController().popBackStack()
    }
}
