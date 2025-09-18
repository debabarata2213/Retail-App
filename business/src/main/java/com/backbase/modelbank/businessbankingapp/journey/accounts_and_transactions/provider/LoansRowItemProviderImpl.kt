package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountRowItem
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.LoansRowItemProvider
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.RowItemProviderParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.loan.Loan
import dev.drewhamilton.extracare.DataApi

@DataApi // this and its dependencies could be kotlin data classes as well, no preference
internal class LoansRowItemProviderImpl(
    private val ootbProvider: LoansRowItemProvider,
) : LoansRowItemProvider {

    override fun provide(params: RowItemProviderParams<Loan>): AccountRowItem {
        val ootbRowItem = ootbProvider.provide(params)
        return enhanceAccountRowItemWithFavBadge(ootbRowItem, params)
    }
}