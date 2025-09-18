/*
* Created by Backbase R&D B.V. on 22/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedExitNavigationParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedNavigationAction
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_TO_TRANSACTIONS

/**
 * Account screen account selected navigation from dashboard journey account tile.
 *
 * @property appRouter The [AppRouting] instance used for navigation.
 */
internal class AccountsScreenAccountSelectedNavigationActionImpl2(
    private val appRouter: AppRouting
) : AccountsScreenAccountSelectedNavigationAction {

    private val ACCOUNTS_AND_TRANSACTIONS_INSTANCE_ID: AccountsAndTransactionsInstanceId =
        AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
    private val TO_TRANSACTION_LIST_VIEW = "transaction-list-view"

    override fun navigate(exitParams: AccountsScreenAccountSelectedExitNavigationParams) {
        appRouter.getNavController().navigate(
            R.id.action_to_accountsAndTransactionsJourney,
            bundleOf(
                AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                    id = exitParams.account.accountId
                    destination = TO_TRANSACTION_LIST_VIEW
                    accountType = exitParams.account.accountType
                },
                AccountsAndTransactionsJourney.INSTANCE_ID to ACCOUNTS_AND_TRANSACTIONS_INSTANCE_ID
            )
        )
    }
}
