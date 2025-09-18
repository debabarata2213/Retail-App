/*
 * Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenNavigateUpAction

/**
 * Transaction screen navigation up from accounts screen in accounts bottom navigation tab
 *
 * @property navController The [NavController] instance used for navigation.
 */
internal class TransactionsScreenNavigateUpActionImpl(
    private val navController: NavController
) : TransactionsScreenNavigateUpAction {

    override fun navigate() {
        navController.popBackStack()
    }
}
