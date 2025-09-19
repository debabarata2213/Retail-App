package com.backbase.modelbank.retailbankingapp.tests.payments.external_a2a.transfer_money_from_an_internal_account_to_a_connected_account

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
    subfeature = "Transfer Money From An Internal Account To A Connected Account"
)
class TransferMoneyFromAnInternalAccountToAConnectedAccount: BaseTest() {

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
    fun external_a2a_transfer_money_from_an_internal_account_to_a_connected_account() =
        run {
            testPaymentState.isEdited = false

            step("Creating payment with recurring option from internal account to external account") {
                MoveMoneyScreen {
                    openMakeTransfer()
                }
                MakeTransferScreen {
                    tapFrom()
                    selectInternalAccount(index = 1)
                    tapTo()
                    tapConnectedAccounts()
                    selectExternalAccount(index = 0)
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
            }

            step("Assert whether transfer success screen is displayed") {
                MakeTransferResultScreen {
                    flakySafely(timeoutMs = 16_000) {
                        checkIfScheduledTransferCompletedTitleIsDisplayed()
                        tapDone()
                    }
                }
            }
        }
}