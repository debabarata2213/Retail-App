package com.backbase.modelbank.retailbankingapp.journey.account_statements

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accountstatements.filter.AccountsStatementsFilterOnExit

class RetailAccountsStatementsFilterOnExit(
    private val appRouter: AppRouting,
): AccountsStatementsFilterOnExit {
    override fun navigate() {
        appRouter.getNavController().popBackStack()
    }
}