package com.backbase.modelbank.businessbankingapp.journey.dashboard

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenNavigateUpAction

/**
 * Transaction screen navigation up from dashboard journey account tile viewAll
 */
internal class DashboardTransactionsScreenNavigateUpActionImpl(
    private val navController: NavController
) : TransactionsScreenNavigateUpAction {

    override fun navigate() {
        navController.popBackStack()
    }
}