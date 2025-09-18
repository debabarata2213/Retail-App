package com.backbase.modelbank.businessbankingapp.journey.account_statements

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accountstatements.AccountStatementListScreenAccountStatementSelectedNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.accountstatements.AccountsAndStatementsJourneyArgs
import com.backbase.android.retail.journey.accountstatements.DestinationScreen
import com.backbase.android.retail.journey.accountstatements.models.AccountStatementPreviewArgs
import com.backbase.android.retail.journey.accountstatements.preview.AccountStatementPreviewScreen
import com.backbase.modelbank.businessbankingapp.R

class BusinessAccountStatementListScreenAccountStatementSelectedNavigationAction(
    private val appRouter: AppRouting,
):
    AccountStatementListScreenAccountStatementSelectedNavigationAction {
    override fun navigate(args: AccountStatementPreviewArgs) {
        val bundle = bundleOf(
            AccountStatementsJourney.START_SCREEN_ARGS to AccountsAndStatementsJourneyArgs {
                destinationScreen = DestinationScreen.ACCOUNTS_STATEMENTS_PREVIEW
            },
            AccountStatementsJourney.INSTANCE_ID to ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER,
            AccountStatementsJourney.START_DESTINATION_ARGS to AccountStatementPreviewScreen.getArgs(args)
        )

        appRouter.getNavController().navigate(
            R.id.action_to_accountsAndStatementsJourney,
            bundle
        )
    }
}