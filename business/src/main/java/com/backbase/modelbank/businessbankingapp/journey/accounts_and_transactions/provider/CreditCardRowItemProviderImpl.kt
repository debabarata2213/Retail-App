package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider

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
        val ootbRowItem = ootbProvider.provide(params)
        return enhanceAccountRowItemWithFavBadge(ootbRowItem, params)
    }

}