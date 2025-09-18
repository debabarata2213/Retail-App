package com.backbase.modelbank.businessbankingapp.journey.dashboard

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TRANSACTIONS_TILE_DETAIL
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenTransactionSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.models.TransactionItem

/**
 * Transaction screen transaction selected navigation from dashboard journey transaction tile
 */
internal class DashboardTransactionSelectedNavigationActionImpl(
    private val router: AppRouting?,
) : TransactionsScreenTransactionSelectedNavigationAction {

    private val accountsAndTransactionsInstanceId: AccountsAndTransactionsInstanceId =
        AccountsAndTransactionsInstanceId.Custom(TRANSACTIONS_TILE_DETAIL)
    private val whereToDestinationView = "transaction-view"

    override fun navigate(transaction: TransactionItem) {
        router?.getNavController()?.navigate(
            R.id.action_to_accountsAndTransactionsJourney,
            bundleOf(
                AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                    id = transaction.id
                    destination = whereToDestinationView
                },
                AccountsAndTransactionsJourney.INSTANCE_ID to accountsAndTransactionsInstanceId,
            )
        )
    }
}