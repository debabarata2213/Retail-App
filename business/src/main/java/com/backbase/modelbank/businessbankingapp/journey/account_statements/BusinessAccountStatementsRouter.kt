package com.backbase.modelbank.businessbankingapp.journey.account_statements

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsRouter

/**
 * Exit router of [AccountStatementsJourney] used by [AccountsAndTransactionsJourney].
 *
 * @property navController the nav controller that handles the navigation.
 */
internal class BusinessAccountStatementsRouter(
    private val navController: NavController?,
) : AccountStatementsRouter {

    override fun popAccountStatementsJourney() {
        requireNotNull(navController) {
            "Please provide a valid navController to navigate from AccountStatementsJourney!"
        }
        navController.popBackStack()
    }
}