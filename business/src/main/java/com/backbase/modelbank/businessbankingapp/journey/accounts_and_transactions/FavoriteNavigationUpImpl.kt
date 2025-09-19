package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.favourite.FavoriteNavigationUp

/**
 * Navigation up from favorite accounts screen in accounts bottom navigation tab
 *
 * @property navController instance of Accounts Journey NavController.
 */
internal class FavoriteNavigationUpImpl(
    private val navController: NavController
) : FavoriteNavigationUp {

    override fun navigate() {
        navController.popBackStack()
    }
}