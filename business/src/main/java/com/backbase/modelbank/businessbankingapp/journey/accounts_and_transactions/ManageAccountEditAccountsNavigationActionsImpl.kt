package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.core.os.bundleOf
import androidx.navigation.NavController
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.DestinationScreen
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.EditAccountsScreenArgs
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.ManageAccountEditAccountsNavigationActions

internal class ManageAccountEditAccountsNavigationActionsImpl(
    private val navController: NavController
) : ManageAccountEditAccountsNavigationActions {
    override fun navigate(allProducts: EditAccountsScreenArgs) {
        navController.navigate(
            R.id.action_accountTransactions_to_accountsAndTransactionsJourney,
            bundleOf(
                AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                    destinationScreen = DestinationScreen.EDIT_ACCOUNTS
                    productSummary = allProducts.productSummary
                }
            )
        )
    }
}
