package com.backbase.modelbank.businessbankingapp.journey.dashboard

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenNavigateUpAction

/**
 * Account screen navigation up from dashboard journey account tile
 */
internal class DashboardAccountsScreenNavigateUpActionImpl(
    private val router: AppRouting?,
) : AccountsScreenNavigateUpAction {

    override fun navigate() {
        router?.getNavController()?.popBackStack()
    }
}