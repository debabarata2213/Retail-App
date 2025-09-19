package com.backbase.modelbank.retailbankingapp.experiencemanager

import com.backbase.android.app.apprating.appRatingModule
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.menu.MenuConfiguration
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.android.journey.dashboard.config.DashboardJourneyConfiguration
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import com.backbase.modelbank.retailbankingapp.overlay.overlayModule
import io.mockk.every
import io.mockk.mockk
import org.junit.Test
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.test.check.checkModules

class RetailExperienceManagerModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(
            module {
                single<MenuConfiguration> { mockk() }
                single<DashboardJourneyConfiguration> { mockk() }
                single<NotificationRouter> { mockk() }
                single<AuthenticationUseCase> {
                    mockk<AuthenticationUseCase>().apply {
                        every { isDeviceRegistered() } returns true
                    }
                }
            },
            overlayModule(),
            appRatingModule(),
            experienceManagerModule(
                setOf(
                    DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS,
                    DefaultsUserEntitlementFeature.APPROVALS,
                    DefaultsUserEntitlementFeature.BATCHES,
                    DefaultsUserEntitlementFeature.BILL_PAY_SSO,
                    DefaultsUserEntitlementFeature.CARDS,
                    DefaultsUserEntitlementFeature.CONTACTS,
                    DefaultsUserEntitlementFeature.CONTACTS_APPROVALS,
                    DefaultsUserEntitlementFeature.CONTACTS_MANAGEMENT,
                    DefaultsUserEntitlementFeature.CREDIT_SCORE_SAVVYMONEY,
                    DefaultsUserEntitlementFeature.DIRECT_DEPOSIT_SWITCH,
                    DefaultsUserEntitlementFeature.EXTERNAL_ACCOUNT,
                    DefaultsUserEntitlementFeature.FINANCIAL_INSIGHTS,
                    DefaultsUserEntitlementFeature.HISTORY_PAYMENTS,
                    DefaultsUserEntitlementFeature.MAKE_TRANSFER,
                    DefaultsUserEntitlementFeature.MESSAGES,
                    DefaultsUserEntitlementFeature.MOVE_MONEY,
                    DefaultsUserEntitlementFeature.NOTIFICATIONS,
                    DefaultsUserEntitlementFeature.PAYMENTS,
                    DefaultsUserEntitlementFeature.POCKETS,
                    DefaultsUserEntitlementFeature.REAL_TIME_COMMUNICATIONS,
                    DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
                    DefaultsUserEntitlementFeature.SCHEDULED_PAYMENTS,
                    DefaultsUserEntitlementFeature.SELF_SERVE_APPOINTMENTS,
                    DefaultsUserEntitlementFeature.STATEMENTS,
                )
            )
        )
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}