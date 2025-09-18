package com.backbase.modelbank.businessbankingapp.journey.dashboard

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionDetailsOnExit

/**
 * Transaction details screen from dashboard journey account tile
 */
internal class DashboardTransactionDetailsOnExitImpl(
    private val router: NavController?,
) : TransactionDetailsOnExit {

    override fun navigate() {
        router?.popBackStack()
    }
}