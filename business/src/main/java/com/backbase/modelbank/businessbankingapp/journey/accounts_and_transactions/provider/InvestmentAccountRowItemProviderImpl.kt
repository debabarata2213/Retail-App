package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountRowItem
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.InvestmentsAccountRowItemProvider
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.RowItemProviderParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.investment_accounts.InvestmentAccount
import dev.drewhamilton.extracare.DataApi

@DataApi
internal class InvestmentAccountRowItemProviderImpl(
    private val ootbProvider: InvestmentsAccountRowItemProvider
) : InvestmentsAccountRowItemProvider {

    override fun provide(params: RowItemProviderParams<InvestmentAccount>): AccountRowItem {
        val ootbRowItem = ootbProvider.provide(params)
        return enhanceAccountRowItemWithFavBadge(ootbRowItem, params)
    }

}