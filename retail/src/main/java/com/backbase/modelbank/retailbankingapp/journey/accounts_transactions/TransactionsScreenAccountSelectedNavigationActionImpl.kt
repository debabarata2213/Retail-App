/*
* Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.account_statements.getStatementListScreenArgs
import com.backbase.modelbank.retailbankingapp.journey.account_statements.transformToStatementProduct
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenAccountSelectedExitNavigationParams
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney

/**
 * A navigation action from the statements header button of the transactions screen used by [AccountsAndTransactionsJourney].
 *
 * @property appRouting An implementation of [AppRouting] to navigate to the account statements screen.
 */
class TransactionsScreenAccountSelectedNavigationActionImpl(
    private val appRouting: AppRouting,
) : TransactionsScreenAccountSelectedNavigationAction {

    override fun navigate(transactionsScreenParams: TransactionsScreenAccountSelectedExitNavigationParams) {
        val accountModelTransactions = transactionsScreenParams.accountModel
        val product = transactionsScreenParams.parcelableProduct.transformToStatementProduct()
        val listScreenArgs = getStatementListScreenArgs(accountModelTransactions, product)

        appRouting.getNavController().navigate(
            R.id.action_accountTransactions_to_accountStatementsJourney,
            bundleOf(AccountStatementsJourney.START_DESTINATION_ARGS to listScreenArgs)
        )
    }
}
