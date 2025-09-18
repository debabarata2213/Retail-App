package com.backbase.modelbank.businessbankingapp.journey.account_statements

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accountstatements.AccountStatementsRouter

internal class BusinessAccountsStatementsMoreMenuRouter(private val appRouting: AppRouting) :
    AccountStatementsRouter {

    override fun popAccountStatementsJourney() {
        appRouting.getNavController().popBackStack()
    }
}