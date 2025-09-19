package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyScope
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import com.backbase.modelbank.retailbankingapp.engagement.engagementModule
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers.AccountsAllQuickActionButtonConfigurationsProviderImpl
import com.google.common.truth.Truth.assertThat
import org.junit.Test
import org.koin.core.component.getScopeId
import org.koin.core.module.Module
import org.koin.test.check.checkModules

class AccountsAndTransactionsModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(
            engagementModule(), accountsAndTransactionsModule(
                setOf(
                    DefaultsUserEntitlementFeature.DIRECT_DEPOSIT_SWITCH,
                    DefaultsUserEntitlementFeature.EXTERNAL_ACCOUNT,
                    DefaultsUserEntitlementFeature.CREDIT_SCORE_SAVVYMONEY,
                    DefaultsUserEntitlementFeature.MAKE_TRANSFER,
                )
            )
        )
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }

    @Test
    fun `check journeyConfiguration does not contain DirectDepositSwitch when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                accountsAndTransactionsModule(
                    setOf(
                        DefaultsUserEntitlementFeature.EXTERNAL_ACCOUNT,
                        DefaultsUserEntitlementFeature.CREDIT_SCORE_SAVVYMONEY
                    )
                )
            )
        )

        val scope =
            koinTestRule.koin.getOrCreateScope<AccountsAndTransactionsJourneyScope>(
                AccountsAndTransactionsJourneyScope::class.java.getScopeId()
            )
        val journeyConfiguration = scope.get<AccountsAndTransactionsConfiguration>()

        assertThat(journeyConfiguration.enableAccountLinking).isTrue()
        assertThat(journeyConfiguration.accountsScreen.bottomViewProvider).isNotNull()
        assertThat(journeyConfiguration.accountsScreen.uiDataMapper.buttonGroupProvider).isNotInstanceOf(
            AccountsAllQuickActionButtonConfigurationsProviderImpl::class.java
        )
    }

    @Test
    fun `check journeyConfiguration does not contain AccountLinking when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                accountsAndTransactionsModule(
                    setOf(
                        DefaultsUserEntitlementFeature.DIRECT_DEPOSIT_SWITCH,
                        DefaultsUserEntitlementFeature.CREDIT_SCORE_SAVVYMONEY
                    )
                )
            )
        )

        val scope =
            koinTestRule.koin.getOrCreateScope<AccountsAndTransactionsJourneyScope>(
                AccountsAndTransactionsJourneyScope::class.java.getScopeId()
            )
        val journeyConfiguration = scope.get<AccountsAndTransactionsConfiguration>()

        assertThat(journeyConfiguration.enableAccountLinking).isFalse()
        assertThat(journeyConfiguration.accountsScreen.bottomViewProvider).isNotNull()
        assertThat(journeyConfiguration.accountsScreen.uiDataMapper.buttonGroupProvider).isInstanceOf(
            AccountsAllQuickActionButtonConfigurationsProviderImpl::class.java
        )
    }

    @Test
    fun `check journeyConfiguration does not contain CreditScoreWidget when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                accountsAndTransactionsModule(
                    setOf(
                        DefaultsUserEntitlementFeature.DIRECT_DEPOSIT_SWITCH,
                        DefaultsUserEntitlementFeature.EXTERNAL_ACCOUNT
                    )
                )
            )
        )

        val scope =
            koinTestRule.koin.getOrCreateScope<AccountsAndTransactionsJourneyScope>(
                AccountsAndTransactionsJourneyScope::class.java.getScopeId()
            )
        val journeyConfiguration = scope.get<AccountsAndTransactionsConfiguration>()

        assertThat(journeyConfiguration.enableAccountLinking).isTrue()
        assertThat(journeyConfiguration.accountsScreen.bottomViewProvider).isNull()
        assertThat(journeyConfiguration.accountsScreen.uiDataMapper.buttonGroupProvider).isInstanceOf(
            AccountsAllQuickActionButtonConfigurationsProviderImpl::class.java
        )
    }
}
