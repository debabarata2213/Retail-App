/*
 * Created by Backbase R&D B.V. on 12/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.DestinationScreen
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedExitNavigationParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedNavigationAction
import com.backbase.modelbank.retailbankingapp.R

/**
 * Account selected navigation from accounts journey in accounts bottom navigation tab.
 *
 * @property appRouter The [AppRouting] instance used for navigation.
 * @property instanceId The [AccountsAndTransactionsInstanceId] to specify the instance of the [AccountsAndTransactionsJourney].
 */
internal class AccountsScreenAccountSelectedNavigationActionImpl(
    private val appRouter: AppRouting,
    private val instanceId: AccountsAndTransactionsInstanceId? = null,
) : AccountsScreenAccountSelectedNavigationAction {

    override fun navigate(exitParams: AccountsScreenAccountSelectedExitNavigationParams) {
        appRouter.getNavController().navigate(
            R.id.action_to_accountsAndTransactionsJourney,
            bundleOf(
                AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                    id = exitParams.account.accountId
                    destinationScreen = DestinationScreen.TRANSACTION_LIST
                    accountType = exitParams.account.accountType
                },
                AccountsAndTransactionsJourney.INSTANCE_ID to instanceId
            )
        )
    }
}
