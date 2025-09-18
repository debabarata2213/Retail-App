package com.backbase.modelbank.businessbankingapp.journey.account_statements

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accountstatements.preview.AccountsStatementsPreviewOnExit

class BusinessAccountsStatementsPreviewOnExit(
    private val appRouter: AppRouting,
): AccountsStatementsPreviewOnExit {
    override fun navigate() {
        appRouter.getNavController().popBackStack()
    }
}