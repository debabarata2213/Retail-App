package com.backbase.modelbank.retailbankingapp.journey.movemoney

import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.retail.journey.more.MoreConfiguration
import com.backbase.android.retail.journey.more.MoreJourneyScope
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import com.backbase.modelbank.retailbankingapp.journey.pockets.pocketsModule
import com.google.common.truth.Truth.assertThat
import org.junit.Test
import org.koin.core.component.getScopeId
import org.koin.core.module.Module
import org.koin.test.check.checkModules

internal class RetailMoveMoneyModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        val features = setOf(
            DefaultsUserEntitlementFeature.BILL_PAY_SSO,
            DefaultsUserEntitlementFeature.MAKE_TRANSFER,
            DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE
        )
        return listOf(
            pocketsModule(),
            moveMoneyModule(features)
        )
    }

    private fun getJourneyConfiguration(): MoreConfiguration {
        val scope =
            koinTestRule.koin.getOrCreateScope<MoreJourneyScope>(MoreJourneyScope::class.java.getScopeId())
        return scope.get<MoreConfiguration>(qualifier = MOVE_MONEY_INSTANCE_ID)
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }

    @Test
    fun `check journeyConfiguration contains all items when all is allowed`() {
        val journeyConfiguration = getJourneyConfiguration()

        assertThat(journeyConfiguration.sections.size).isEqualTo(5)
        assertThat(journeyConfiguration.sections[0].items[0]).isEqualTo(makeTransferItem)
        assertThat(journeyConfiguration.sections[1].items[0]).isEqualTo(sendMoneyToSomeoneItem)
        assertThat(journeyConfiguration.sections[2].items[0]).isEqualTo(m2mTransfer)
        assertThat(journeyConfiguration.sections[3].items[0]).isEqualTo(billPaySsoItem)
        assertThat(journeyConfiguration.sections[4].items[0]).isEqualTo(depositsMenuItem)
    }

    @Test
    fun `check journeyConfiguration does not contain transfer items when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                moveMoneyModule(
                    setOf(
                        DefaultsUserEntitlementFeature.BILL_PAY_SSO,
                        DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE
                    )
                )
            )
        )

        val journeyConfiguration = getJourneyConfiguration()
        assertThat(journeyConfiguration.sections.size).isEqualTo(2)
    }

    @Test
    fun `check journeyConfiguration does not contain bill pay item when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                moveMoneyModule(
                    setOf(
                        DefaultsUserEntitlementFeature.MAKE_TRANSFER,
                        DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE
                    )
                )
            )
        )

        val journeyConfiguration = getJourneyConfiguration()
        assertThat(journeyConfiguration.sections.size).isEqualTo(4)
    }

    @Test
    fun `check journeyConfiguration does not contain remote deposit item when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                moveMoneyModule(
                    setOf(
                        DefaultsUserEntitlementFeature.BILL_PAY_SSO,
                        DefaultsUserEntitlementFeature.MAKE_TRANSFER,
                    )
                )
            )
        )

        val journeyConfiguration = getJourneyConfiguration()
        assertThat(journeyConfiguration.sections.size).isEqualTo(4)
    }
}
