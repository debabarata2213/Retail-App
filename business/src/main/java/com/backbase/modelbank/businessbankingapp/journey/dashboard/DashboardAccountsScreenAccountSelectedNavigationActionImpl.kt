package com.backbase.modelbank.businessbankingapp.journey.dashboard

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_TO_TRANSACTIONS
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedExitNavigationParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedNavigationAction

/**
 * Account screen account selected navigation from dashboard journey account tile
 */
internal class DashboardAccountsScreenAccountSelectedNavigationActionImpl(
        private val router: AppRouting?,
) : AccountsScreenAccountSelectedNavigationAction {

    private val ACCOUNTS_AND_TRANSACTIONS_INSTANCE_ID: AccountsAndTransactionsInstanceId =
        AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
    private val TO_TRANSACTION_LIST_VIEW = "transaction-list-view"

    override fun navigate(exitParams: AccountsScreenAccountSelectedExitNavigationParams) {
        router?.getNavController()?.navigate(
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