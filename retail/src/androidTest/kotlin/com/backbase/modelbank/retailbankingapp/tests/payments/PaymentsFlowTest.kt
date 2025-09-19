package com.backbase.modelbank.retailbankingapp.tests.payments

import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourneyScope
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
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
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module

class PaymentsFlowTest: BaseTest() {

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
    fun givenMakeTransferLaunched_whenUserFillOutAllRelatedFieldsAndBookTransactionForRecurring_thenTransactionCanBeSuccess() =
        run {
            testPaymentState.isEdited = false

            step("Creating payment with recurring option in make transfer screen") {
                MoveMoneyScreen {
                    openMakeTransfer()
                }
                MakeTransferScreen {
                    tapFrom()
                    selectAccount(index = 0)
                    tapTo()
                    selectAccount(index = 1)
                    fillDescription(description = ScheduledTransfersData.description)
                    flakySafely(timeoutMs = 16_000) {
                        fillAmount(amount = ScheduledTransfersData.scheduledAmount)
                    }
                    tapRecurringOption()
                    selectRecurringOptions(
                        ScheduledTransfersData.frequencyOfRecurring
                    )
                    tapOnReview()
                }
                MakeTransferReviewScreen {
                    checkRecurringSelectionIsDisplayed(
                        ScheduledTransfersData.frequencyOfRecurring,
                        ScheduledTransfersData.dateOfRecurring,
                        ScheduledTransfersData.endOfRecurring
                    )
                    tapSubmit()
                }
                IdentityPasscodeScreen {
                    enterPasscodeForTransaction(userData.passcode)
                }
                MakeTransferResultScreen {
                    flakySafely(timeoutMs = 16_000) {
                        checkIfScheduledTransferCompletedTitleIsDisplayed()
                        tapDone()
                    }
                }
            }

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
        }
}