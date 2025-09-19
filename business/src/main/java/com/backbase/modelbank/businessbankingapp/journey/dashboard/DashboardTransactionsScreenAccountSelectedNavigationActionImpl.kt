package com.backbase.modelbank.businessbankingapp.journey.dashboard

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.account_statements.getStatementListScreenArgs
import com.backbase.modelbank.businessbankingapp.journey.account_statements.transformToStatementProduct
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_TO_TRANSACTIONS
import com.backbase.android.journey.dashboard.quickactions.router.DashboardRouting
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenAccountSelectedExitNavigationParams
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementsInstanceId
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
/**
 * A navigation action from the statements header button of the transactions screen used by [AccountsAndTransactionsJourney].
 *
 * @property router [DashboardRouting] instance for the navigation around dashboard screens.
 */
class DashboardTransactionsScreenAccountSelectedNavigationActionImpl(
    private val router: AppRouting?,
) : TransactionsScreenAccountSelectedNavigationAction {

    override fun navigate(transactionsScreenParams: TransactionsScreenAccountSelectedExitNavigationParams) {
        val navController = router?: return

        val accountModelTransactions = transactionsScreenParams.accountModel
        val product = transactionsScreenParams.parcelableProduct.transformToStatementProduct()
        val listScreenArgs = getStatementListScreenArgs(accountModelTransactions, product)

        navController.getNavController().navigate(
            R.id.action_accountTransactions_to_accountStatementsJourney,
            bundleOf(
                AccountStatementsJourney.INSTANCE_ID to AccountStatementsInstanceId.Custom(
                    ACCOUNTS_TILE_TO_TRANSACTIONS
                ),
                AccountStatementsJourney.START_DESTINATION_ARGS to listScreenArgs
            )
        )
    }
}