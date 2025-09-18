package com.backbase.modelbank.retailbankingapp.tests.activity

import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourneyScope
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferResultScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferReviewScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferScreen
import com.backbase.android.uitest.screen.retail_payments.MoveMoneyScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransferDetailScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransferScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.TestPaymentState
import com.backbase.android.uitest.screen.retail_payments.TransferHistoryScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransfersData
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransfersData.editScheduledTransfer
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransfersData.editedScheduledAmount
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransfersData.scheduledAmount
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module

class ScheduledTransfersFlowTest : BaseTest() {

    private val testPaymentState = TestPaymentState()
    private val testModule: Module = module {
        scope<UpcomingPaymentsJourneyScope> {
            scoped {
                testPaymentState
            }
        }
    }

    @Before
    fun setUp() {
        loadKoinModules(testModule)
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
            }
            MoveMoneyScreen {
                openMakeTransfer()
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
    fun givenScheduledTransferLaunched_whenUserClicksOnScheduledTransfer_thenTransferDetailShouldBeDisplayed() =
        run {
            editScheduledTransfer = false

            step("Creating a temporary scheduled payment with Later option") {
                createTemporaryScheduledTransfer(scheduledAmount)
            }

            step("Editing created temporary scheduled payment") {
                TopBar {
                    openScheduledTransfers()
                }

                ScheduledTransferScreen {
                    swipeRefresh()
                    checkIfScheduledTransferScreenDisplayed()
                    tapOnScheduledTransferWithText("$${scheduledAmount}")
                }

                editScheduledTransfer = true

                ScheduledTransferDetailScreen {
                    tapOnEdit()
                }

                MakeTransferScreen {
                    editAmount(editedScheduledAmount)
                    tapOnReview()
                }

                MakeTransferReviewScreen {
                    tapSubmit()
                }

                IdentityPasscodeScreen {
                    enterPasscodeForTransaction(userData.passcode)
                }

                MakeTransferResultScreen {
                    tapDone()
                }

                ScheduledTransferScreen {
                    swipeRefresh()
                    checkIfScheduledTransferScreenDisplayed()
                    checkIfUpdatedAmountIsDisplayed("$${editedScheduledAmount}")
                }
            }

            step("Deleting edited scheduled payment") {

                ScheduledTransferScreen {
                    swipeRefresh()
                    checkIfUpdatedAmountIsDisplayed("$${editedScheduledAmount}")
                    tapOnScheduledTransferWithText("$${editedScheduledAmount}")
                }

                ScheduledTransferDetailScreen {
                    tapOnCancel()
                    tapOnCancelTransferOnPopup()
                }
            }

            step("Checking transaction history") {
                TopBar {
                    openHistory()
                }

                TransferHistoryScreen {
                    swipeRefresh()
                    assertThatTransferHistoryViewVisible()
                    tapOnTransferByAmount("$$editedScheduledAmount")
                    assertThatCancelledLabelExist()
                }
            }
        }

    private fun createTemporaryScheduledTransfer(amount: String) {
        MakeTransferScreen {
            tapFrom()
            selectAccount(index = 0)
            tapTo()
            selectAccount(index = 1)
            fillAmount(amount)
            selectLaterScheduleOption()
            selectDate()
            fillDescription(ScheduledTransfersData.description)
            tapOnReview()
        }
        MakeTransferReviewScreen {
            checkLaterDateIsDisplayed(ScheduledTransfersData.laterDate)
            tapSubmit()
        }
        IdentityPasscodeScreen {
            enterPasscodeForTransaction(userData.passcode)
        }
        MakeTransferResultScreen {
            checkIfScheduledTransferCompletedTitleIsDisplayed()
            tapDone()
        }
    }
}