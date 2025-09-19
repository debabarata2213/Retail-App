package com.backbase.modelbank.retailbankingapp.tests.payments.external_a2a.pull_funds_from_a_connected_account_to_an_internal_account

import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourneyScope
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferResultScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferReviewScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferScreen
import com.backbase.android.uitest.screen.retail_payments.MoveMoneyScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransferDetailScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransferScreen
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
    subfeature = "Pull Funds From A Connected Account To An Internal Account"
)
class PullFundsFromAConnectedAccountToAnInternalAccount: BaseTest() {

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
    fun tearDown() = run {
        step("Deleting scheduled transfer") {
            TopBar {
                openScheduledTransfers()
            }
            ScheduledTransferScreen {
                swipeRefresh()
                tapOnScheduledTransferWithText("$${ScheduledTransfersData.scheduledAmount}")
            }
            ScheduledTransferDetailScreen {
                tapOnCancel()
                tapOnCancelTransferOnPopup()
            }
        }

        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun external_a2a_pull_funds_from_a_connected_account_to_an_internal_account() =
        run {
            testPaymentState.isEdited = false

            step("Creating payment with recurring option from external account to internal account") {
                MoveMoneyScreen {
                    openMakeTransfer()
                }
                MakeTransferScreen {
                    tapFrom()
                    tapConnectedAccounts()
                    selectExternalAccount(index = 0)
                    tapTo()
                    selectInternalAccount(index = 1)
                    fillDescription(description = ScheduledTransfersData.description)
                    flakySafely(timeoutMs = 16_000) {
                        fillAmount(amount = ScheduledTransfersData.scheduledAmount)
                    }
                    tapRecurringOption()
                    tapOnReview()
                }
                MakeTransferReviewScreen {
                    tapSubmit()
                }
                MakeTransferResultScreen {
                    flakySafely(timeoutMs = 16_000) {
                        checkIfScheduledTransferCompletedTitleIsDisplayed()
                        tapDone()
                    }
                }
            }
        }
}