/*
 * Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.DestinationScreen
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.EditAccountsScreenArgs
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.ManageAccountEditAccountsNavigationActions
import com.backbase.modelbank.retailbankingapp.R

/**
 * Edit accounts selected navigation from accounts journey in accounts bottom navigation tab.
 *
 * @property appRouting The [AppRouting] instance to navigate to the edit accounts screen.
 */
internal class ManageAccountEditAccountsNavigationActionsImpl(
    private val appRouting: AppRouting,
) : ManageAccountEditAccountsNavigationActions {

    override fun navigate(allProducts: EditAccountsScreenArgs) {
        appRouting.getNavController().navigate(
            R.id.action_to_accountsAndTransactionsJourney,
            bundleOf(
                AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                    destinationScreen = DestinationScreen.EDIT_ACCOUNTS
                    productSummary = allProducts.productSummary
                }
            )
        )
    }
}
