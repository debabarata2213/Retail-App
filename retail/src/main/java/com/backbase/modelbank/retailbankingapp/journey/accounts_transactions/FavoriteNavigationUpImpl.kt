/*
* Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.favourite.FavoriteNavigationUp

/**
 * Transaction screen navigation up from favorite accounts screen in accounts bottom navigation tab.
 *
 * @property appRouting instance of [AppRouting].
 */
internal class FavoriteNavigationUpImpl(
    private val appRouting: AppRouting,
) : FavoriteNavigationUp {

    override fun navigate() {
        appRouting.getNavController().popBackStack()
    }
}
