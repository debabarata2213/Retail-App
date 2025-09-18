package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.EditAccountsNavigationUp

/**
 * Transaction screen navigation up from edit accounts screen in accounts bottom navigation tab
 * this navigation is temporary when neo nav design fully implemented this should be removed.
 *
 * @property navController instance of Accounts Journey NavController.
 */
internal class EditAccountsNavigationUpImpl(
    private val navController: NavController
) : EditAccountsNavigationUp {

    override fun navigate() {
        navController.popBackStack()
    }
}