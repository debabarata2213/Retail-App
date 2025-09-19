package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountRowItem
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.RowItemProviderParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.TermDepositRowItemProvider
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.term_deposits.TermDeposit
import dev.drewhamilton.extracare.DataApi

@DataApi
internal class TermDepositsRowItemProviderImpl(
    private val ootbProvider: TermDepositRowItemProvider
) : TermDepositRowItemProvider {

    override fun provide(params: RowItemProviderParams<TermDeposit>): AccountRowItem {
        val ootbRowItem = ootbProvider.provide(params)
        return enhanceAccountRowItemWithFavBadge(ootbRowItem, params)
    }

}