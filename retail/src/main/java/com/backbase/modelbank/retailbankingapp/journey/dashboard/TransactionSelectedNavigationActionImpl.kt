/*
* Created by Backbase R&D B.V. on 22/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.DestinationScreen
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenTransactionSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.models.TransactionItem
import com.backbase.modelbank.retailbankingapp.R

/**
 * Transaction screen transaction selected navigation from dashboard journey transaction tile.
 *
 * @property appRouter The [AppRouting] instance used to navigate within the application.
 */
internal class TransactionSelectedNavigationActionImpl(
    private val appRouter: AppRouting,
    private val instanceId: AccountsAndTransactionsInstanceId,
) : TransactionsScreenTransactionSelectedNavigationAction {

    override fun navigate(transaction: TransactionItem) {
        appRouter.getNavController().navigate(
            R.id.action_to_accountsAndTransactionsJourney,
            bundleOf(
                AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                    id = transaction.id
                    destinationScreen = DestinationScreen.TRANSACTION_DETAILS
                },
                AccountsAndTransactionsJourney.INSTANCE_ID to instanceId,
            )
        )
    }
}
