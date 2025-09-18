package com.backbase.modelbank.retailbankingapp.tests.payments.external_a2a.enforce_external_a2a_transfer_limits_set_in_payveris_portal

import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourneyScope
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferScreen
import com.backbase.android.uitest.screen.retail_payments.MoveMoneyScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransfersData
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.TestPaymentState
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module

@Tag("Payments")
@TestMapping(
    journey = "Payments",
    feature = "External A2A",
    subfeature = "Enforce External A2a Transfer Limits Set In Payveris Portal"
)
class EnforceExternalA2aTransferLimitsSetInPayverisPortal: BaseTest() {

    private val testPaymentState = TestPaymentState()
    private val testModule: Module = module {
        scope<UpcomingPaymentsJourneyScope> {
            scoped {
                testPaymentState
            }
        }
    }

    @Before
    fun setup() {
        loadKoinModules(testModule)
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
            }
            TopBar {
                openMoveMoney()
            }
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun external_a2a_enforce_external_a2a_transfer_limits_set_in_payveris_portal() =
        run {
            testPaymentState.isEdited = false

            step("Creating payment with recurring option in make transfer screen") {
                MoveMoneyScreen {
                    openMakeTransfer()
                }
                MakeTransferScreen {
                    tapFrom()
                    selectInternalAccount(index = 0)
                    tapTo()
                    tapConnectedAccounts()
                    selectExternalAccount(index = 0)
                    fillDescription(description = ScheduledTransfersData.description)
                    flakySafely(timeoutMs = 16_000) {
                        fillAmount(amount = ScheduledTransfersData.connectedAccountAmount)
                    }
                    tapRecurringOption()
                    tapOnReview()
                }
            }

            step("Assert whether max amount error message is displayed") {
                MakeTransferScreen {
                    assertThatMaximumAmountErrorMessageDisplayed()
                }
            }
        }
}