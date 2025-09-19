/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers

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
