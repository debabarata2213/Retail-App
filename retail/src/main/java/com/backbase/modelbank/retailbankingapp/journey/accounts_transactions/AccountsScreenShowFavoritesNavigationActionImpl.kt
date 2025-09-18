/*
 * Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.DestinationScreen
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenShowFavoritesNavigationAction
import com.backbase.modelbank.retailbankingapp.R

/**
 * Show all favorites selected navigation from accounts journey in accounts bottom navigation tab.
 *
 * @property appRouting instance of [AppRouting].
 */
class AccountsScreenShowFavoritesNavigationActionImpl(
    private val appRouting: AppRouting,
) : AccountsScreenShowFavoritesNavigationAction {

    override fun navigate() {
        appRouting.getNavController().navigate(
            R.id.action_to_accountsAndTransactionsJourney,
            bundleOf(
                AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                    destinationScreen = DestinationScreen.FAVORITES
                }
            )
        )
    }
}
