/*
* Created by Backbase R&D B.V. on 22/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import androidx.navigation.NavController
import com.backbase.android.retail.journey.accounts_and_transactions.account_details.AccountDetailsScreen
import com.backbase.android.retail.journey.accounts_and_transactions.account_details.AccountDetailsScreenArgs
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.common.ParcelableProduct
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenProductSelectedNavigationAction

/**
 * Transaction screen product selected navigation from dashboard journey account tile
 */
internal class TransactionsScreenProductSelectedNavigationActionImpl(
    private val accountsAndTransactionsNavController: NavController
) : TransactionsScreenProductSelectedNavigationAction {

    override fun navigate(product: ParcelableProduct) {
        accountsAndTransactionsNavController.navigate(
            com.backbase.android.retail.journey.accounts_and_transactions.R.id.accountsTransactionsJourney_destination_accountDetailsScreen,
            AccountDetailsScreen.getArgs(AccountDetailsScreenArgs {
                this.product = product
            })
        )
    }
}
