/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountRowItem
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.CreditCardRowItemProvider
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.RowItemProviderParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.credit_card.CreditCard
import dev.drewhamilton.extracare.DataApi

@DataApi
internal class CreditCardRowItemProviderImpl(
    private val ootbProvider: CreditCardRowItemProvider
) : CreditCardRowItemProvider {

    override fun provide(params: RowItemProviderParams<CreditCard>): AccountRowItem {
        return enhanceAccountRowItemWithFavBadge(ootbProvider.provide(params), params)
    }
}
