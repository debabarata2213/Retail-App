package com.backbase.modelbank.retailbankingapp.journey.account_statements

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accountstatements.preview.AccountsStatementsPreviewOnExit

class RetailAccountsStatementsPreviewOnExit(
    private val appRouter: AppRouting,
): AccountsStatementsPreviewOnExit {
    override fun navigate() {
        appRouter.getNavController().popBackStack()
    }
}