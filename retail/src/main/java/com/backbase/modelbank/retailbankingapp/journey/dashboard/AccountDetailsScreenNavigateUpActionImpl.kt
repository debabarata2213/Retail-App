/*
* Created by Backbase R&D B.V. on 22/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.account_details.AccountDetailsScreenNavigateUpAction

/**
 * Account detail screen navigation from dashboard journey account tile
 *
 */
internal class AccountDetailsScreenNavigateUpActionImpl(
    private val accountsAndTransactionsNavController: NavController
) : AccountDetailsScreenNavigateUpAction {
    override fun navigate() {
        accountsAndTransactionsNavController.popBackStack()
    }
}
