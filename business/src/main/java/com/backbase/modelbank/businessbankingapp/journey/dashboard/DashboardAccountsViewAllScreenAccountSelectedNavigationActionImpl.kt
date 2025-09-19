package com.backbase.modelbank.businessbankingapp.journey.dashboard

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedExitNavigationParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.list.TransactionsScreen
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.list.TransactionsScreenArgs
import org.koin.core.parameter.ParametersHolder

class DashboardAccountsViewAllScreenAccountSelectedNavigationActionImpl(parameters: ParametersHolder) :
    AccountsScreenAccountSelectedNavigationAction {

    private val accAndTransactionsJourneyNavController: NavController = parameters.component1()

    override fun navigate(exitParams: AccountsScreenAccountSelectedExitNavigationParams) {
        val account = exitParams.account
        val parcelableProduct = exitParams.product
        accAndTransactionsJourneyNavController.navigate(
            com.backbase.android.retail.journey.accounts_and_transactions.R.id.action_accountsScreen_to_transactionsScreen,
            TransactionsScreen.getArgs(
                TransactionsScreenArgs {
                    accountId = account.accountId
                    accountName = account.accountName
                    accountType = account.accountType
                    accountNumber = account.accountNumber
                    amount = account.amount
                    product = parcelableProduct
                }
            )
        )
    }
}