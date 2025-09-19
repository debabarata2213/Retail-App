/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountRowItem
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.layout_provider.RowItemProviderParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.common.ParcelableProduct
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.credit_card.CreditCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.current_accounts.CurrentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.custom_products.GeneralAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.debit_card.DebitCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.investment_accounts.InvestmentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.loan.Loan
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.savings_accounts.SavingsAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.term_deposits.TermDeposit
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.status.BadgeConfiguration

internal fun enhanceAccountRowItemWithFavBadge(
    ootbRowItem: AccountRowItem,
    params: RowItemProviderParams<out ParcelableProduct>,
) = if (params.product.getFavoriteState() == true) {
    AccountRowItem {
        this.accountId = ootbRowItem.accountId
        this.title = ootbRowItem.title
        this.titleStyle = ootbRowItem.titleStyle
        this.subtitle = ootbRowItem.subtitle
        this.deferredSubtitle = ootbRowItem.deferredSubtitle
        this.subtitleStyle = ootbRowItem.subtitleStyle
        this.rightAccessoryText = ootbRowItem.rightAccessoryText
        this.rightAccessoryTextStyle = ootbRowItem.rightAccessoryTextStyle
        this.rightAccessorySubtitle = ootbRowItem.rightAccessorySubtitle
        this.rightAccessorySubtitleStyle = ootbRowItem.rightAccessorySubtitleStyle
        this.icon = ootbRowItem.icon
        this.badgeConfiguration = BadgeConfiguration {
            this.iconBadge =
                params.accountsAndTransactionsConfiguration.accountsScreen.favoriteAccountIconBadge
            this.iconBadgeBackgroundColor =
                params.accountsAndTransactionsConfiguration.accountsScreen.favoriteAccountIconBadgeBackgroundColor
        }
        this.iconBackgroundColor = ootbRowItem.iconBackgroundColor
        this.textBadgeConfiguration = ootbRowItem.textBadgeConfiguration
    }
} else ootbRowItem

private fun ParcelableProduct.getFavoriteState(): Boolean? = when (this) {
    is CurrentAccount -> userPreferences?.favorite
    is SavingsAccount -> userPreferences?.favorite
    is CreditCard -> userPreferences?.favorite
    is DebitCard -> userPreferences?.favorite
    is InvestmentAccount -> userPreferences?.favorite
    is TermDeposit -> userPreferences?.favorite
    is Loan -> userPreferences?.favorite
    is GeneralAccount -> userPreferences?.favorite
    else -> null
}
