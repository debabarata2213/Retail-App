package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions


import androidx.core.os.bundleOf
import androidx.navigation.NavController
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.DestinationScreen
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedExitNavigationParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedNavigationAction

/**
 * Account selected navigation from accounts journey in accounts bottom navigation tab.
 *
 * @property navController instance of Accounts Journey NavController.
 */
internal class AccountsScreenAccountSelectedNavigationActionImpl(
    private val navController: NavController,
) : AccountsScreenAccountSelectedNavigationAction {

    override fun navigate(exitParams: AccountsScreenAccountSelectedExitNavigationParams) {
        navController.navigate(
            R.id.action_accountTransactions_to_accountsAndTransactionsJourney,
            bundleOf(
                AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                    id = exitParams.account.accountId
                    destinationScreen = DestinationScreen.TRANSACTION_LIST
                    accountType = exitParams.account.accountType
                }
            )
        )
    }
}