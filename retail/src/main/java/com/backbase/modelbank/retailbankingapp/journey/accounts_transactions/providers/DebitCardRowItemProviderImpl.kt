/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountRowItem
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.DebitCardRowItemProvider
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.RowItemProviderParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.debit_card.DebitCard
import dev.drewhamilton.extracare.DataApi

@DataApi
internal class DebitCardRowItemProviderImpl(
    private val ootbProvider: DebitCardRowItemProvider
) : DebitCardRowItemProvider {

    override fun provide(params: RowItemProviderParams<DebitCard>): AccountRowItem {
        val ootbRowItem = ootbProvider.provide(params)
        return enhanceAccountRowItemWithFavBadge(ootbRowItem, params)
    }
}
