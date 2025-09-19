package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.core.os.bundleOf
import androidx.navigation.NavController
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.DestinationScreen
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenShowFavoritesNavigationAction

/**
 * Show all favorites selected navigation from accounts journey all favorites screen.
 *
 * @property navController instance of Accounts Journey NavController.
 */
class AccountsScreenShowFavoritesNavigationActionImpl(
    private val navController: NavController
) : AccountsScreenShowFavoritesNavigationAction {
    override fun navigate() {
        navController.navigate(
            R.id.action_accountTransactions_to_accountsAndTransactionsJourney,
            bundleOf(
                AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                    destinationScreen = DestinationScreen.FAVORITES
                }
            )
        )
    }
}
