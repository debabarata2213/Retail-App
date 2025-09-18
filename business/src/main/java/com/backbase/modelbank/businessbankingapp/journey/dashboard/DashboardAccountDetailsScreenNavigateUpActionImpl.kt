package com.backbase.modelbank.businessbankingapp.journey.dashboard

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.account_details.AccountDetailsScreenNavigateUpAction

/**
 * Account detail screen navigation from dashboard journey account tile
 *
 */
internal class DashboardAccountDetailsScreenNavigateUpActionImpl(
    private val router: NavController,
) : AccountDetailsScreenNavigateUpAction {

    override fun navigate() {
        router.popBackStack()
    }
}