/*
* Created by Backbase R&D B.V. on 22/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.quick_actions.AccountsAllQuickActionButtonConfigurationsProvider
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.quick_actions.AccountsAllQuickActionButtonConfigurationsProviderParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.quick_actions.AccountsQuickActionButtonConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.quick_actions.AccountsQuickActionButtonConfigurationProviderParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.quick_actions.AccountsQuickNavAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.quick_actions.edit_accounts.EditAccountsActionContainer
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.quick_actions.link_external_account.LinkActionContainer
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.android.retail.journey.accounts_and_transactions.R as AccountsAndTransactionsJourneyR

internal class AccountsAllQuickActionButtonConfigurationsProviderImpl(private val accountsQuickNavAction: AccountsQuickNavAction) :
    AccountsAllQuickActionButtonConfigurationsProvider {

    override fun provide(params: AccountsAllQuickActionButtonConfigurationsProviderParams): List<AccountsQuickActionButtonConfiguration> {
        val journeyConfiguration = params.journeyConfiguration
        val editAccountsNavAction = params.editAccounts
        val linkExternalAccountNavAction = params.linkExternalAccount
        val productSummary = params.productSummary
        val editAccounts =
            journeyConfiguration.quickActionButtonConfigurationFactory.editAccounts.provide(
                params = AccountsQuickActionButtonConfigurationProviderParams<EditAccountsActionContainer> {
                    this.actionContainer = EditAccountsActionContainer {
                        this.navAction = editAccountsNavAction
                    }
                    this.productSummary = productSummary
                    this.journeyConfiguration = journeyConfiguration
                }
            )
        val linkExternalAccount =
            journeyConfiguration.quickActionButtonConfigurationFactory.link.provide(
                params = AccountsQuickActionButtonConfigurationProviderParams<LinkActionContainer> {
                    this.actionContainer = LinkActionContainer {
                        this.navAction = linkExternalAccountNavAction
                    }
                    this.productSummary = productSummary
                    this.journeyConfiguration = journeyConfiguration
                }
            )
        val manageDDS = AccountsQuickActionButtonConfiguration {
            icon =
                DeferredDrawable.Resource(AccountsAndTransactionsJourneyR.drawable.backbase_ic_attach_money)
            title = DeferredText.Resource(R.string.usApp_direct_deposit_switch_title)
            navigationAction = accountsQuickNavAction
        }
        return listOfNotNull(
            editAccounts.takeIf { journeyConfiguration.disableJourneyScreenAppBar },
            manageDDS.takeIf { journeyConfiguration.disableJourneyScreenAppBar },
            linkExternalAccount.takeIf { journeyConfiguration.disableJourneyScreenAppBar && journeyConfiguration.enableAccountLinking })
    }
}
