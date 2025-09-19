package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.account_search.view.AccountsSearchNavigationUp

/**
 * Created by Backbase RnD BV on 31/10/2024.
 *
 * Neo-nav/business implementation of the nav-up action of accounts search.
 * If accounts search is the start destination in the containing A&T journey,
 * [navController] has to be the one whose nav graph recognises the containing A&T journey
 * as a destination.
 *
 * @property navController the nav controller of the A&T journey
 * if the account search is the start destination
 * or the A&T-internal nav controller if navigating within the same container fragment.
 */
internal class BusinessAccountsSearchNavigationUp(
    private val navController: NavController
) : AccountsSearchNavigationUp {

    override fun navigate() {
        navController.navigateUp()
    }
}