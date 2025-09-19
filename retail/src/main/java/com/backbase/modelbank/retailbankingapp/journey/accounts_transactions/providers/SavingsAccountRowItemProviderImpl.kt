/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountRowItem
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.RowItemProviderParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.SavingsAccountRowItemProvider
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.savings_accounts.SavingsAccount
import dev.drewhamilton.extracare.DataApi

@DataApi
internal class SavingsAccountRowItemProviderImpl(
    private val ootbProvider: SavingsAccountRowItemProvider
) : SavingsAccountRowItemProvider {

    override fun provide(params: RowItemProviderParams<SavingsAccount>): AccountRowItem {
        val ootbRowItem = ootbProvider.provide(params)
        return enhanceAccountRowItemWithFavBadge(ootbRowItem, params)
    }
}
