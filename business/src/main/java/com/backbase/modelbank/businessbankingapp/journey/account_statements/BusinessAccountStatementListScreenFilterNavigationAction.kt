package com.backbase.modelbank.businessbankingapp.journey.account_statements

import androidx.core.os.bundleOf
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accountstatements.AccountStatementListScreenFilterNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.accountstatements.AccountsAndStatementsJourneyArgs
import com.backbase.android.retail.journey.accountstatements.DestinationScreen
import com.backbase.android.retail.journey.accountstatements.filter.AccountStatementsFilterScreen
import com.backbase.android.retail.journey.accountstatements.models.AccountStatementsFilterSelection
import com.backbase.modelbank.businessbankingapp.R

class BusinessAccountStatementListScreenFilterNavigationAction(
    private val appRouter: AppRouting,
):
    AccountStatementListScreenFilterNavigationAction {
    override fun navigate(filterSelection: AccountStatementsFilterSelection) {

        val bundle = bundleOf(
            AccountStatementsJourney.START_SCREEN_ARGS to AccountsAndStatementsJourneyArgs {
                destinationScreen = DestinationScreen.ACCOUNTS_STATEMENTS_FILTER
            },
            AccountStatementsJourney.INSTANCE_ID to ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER,
            AccountStatementsJourney.START_DESTINATION_ARGS to AccountStatementsFilterScreen.getArgs(filterSelection)
        )
        appRouter.getNavController().navigate(
            R.id.action_to_accountsAndStatementsJourney,
            bundle
        )
    }
}