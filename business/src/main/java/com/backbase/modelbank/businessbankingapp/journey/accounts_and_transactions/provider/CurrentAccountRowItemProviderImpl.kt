package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountRowItem
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.CurrentAccountRowItemProvider
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.RowItemProviderParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.current_accounts.CurrentAccount
import dev.drewhamilton.extracare.DataApi

@DataApi
internal class CurrentAccountRowItemProviderImpl(
    private val ootbProvider: CurrentAccountRowItemProvider
) : CurrentAccountRowItemProvider {

    override fun provide(params: RowItemProviderParams<CurrentAccount>): AccountRowItem {
        val ootbRowItem = ootbProvider.provide(params)
        return enhanceAccountRowItemWithFavBadge(ootbRowItem, params)
    }
}