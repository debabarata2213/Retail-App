package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider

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