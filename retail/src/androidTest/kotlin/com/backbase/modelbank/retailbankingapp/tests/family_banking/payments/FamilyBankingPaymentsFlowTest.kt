package com.backbase.modelbank.retailbankingapp.tests.family_banking.payments

import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourneyScope
import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.households.ParticipantListScreen
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferResultScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferReviewScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferScreen
import com.backbase.android.uitest.screen.retail_payments.family.TransferOptionsBottomSheet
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

class FamilyBankingPaymentsFlowTest: BaseTest() {

    private val testPaymentState = TestPaymentState()
    private val testModule: Module = module {
        scope<UpcomingPaymentsJourneyScope> {
            scoped {
                testPaymentState
            }
        }
    }

    @Before
    override fun launchApp() {
        userName = userData.usernameFamily
        super.launchApp()

        loadKoinModules(testModule)
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openTab(R.id.retailAccountsTab)
            }
            TopBar {
                openFamily()
            }
            ParticipantListScreen {
                tapOnFirstAccount() // Select child account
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
    fun givenParentOpenedChildContext_whenAddMoneyToChildAccountOnAccountDetailsWithImmediateSchedule_thenTransactionCanBeSuccess() =
        run {
            testPaymentState.isEdited = false

            step("Add money flow") {
                DashboardScreen {
                    tapOnAccount(0)
                }
                AccountsDetailScreen {
                    tapOnTransferButton()
                }
                TransferOptionsBottomSheet {
                    tapOnAddMoney()
                }
                MakeTransferScreen {
                    tapFrom()
                    selectAccount(index = 0)
                    flakySafely(timeoutMs = 16_000) {
                        fillAmount(amount = ScheduledTransfersData.scheduledAmount)
                    }
                    tapOnReview()
                }
                MakeTransferReviewScreen {
                    tapSubmit()
                }
                IdentityPasscodeScreen {
                    enterPasscodeForTransaction(userData.passcode)
                }
                MakeTransferResultScreen {
                    flakySafely(timeoutMs = 16_000) {
                        tapDone()
                    }
                }
            }

            step("Verify payment") {
                AccountsDetailScreen {
                    tapBackButton()
                }
                DashboardScreen {
                    tapBackButton()
                }
                MainBottomMenuScreen {
                    openTab(R.id.retailMoveMoneyTab)
                }
                TopBar {
                    openHistory()
                }
                ScheduledTransferScreen {
                    checkIfUpdatedAmountIsDisplayed(ScheduledTransfersData.scheduledAmount)
                }
            }
        }

    @Test
    fun givenParentOpenedChildContext_whenWithdrawMoneyFromChildAccountOnAccountDetailsWithLaterSchedule_thenTransactionCanBeSuccess() =
        run {
            testPaymentState.isEdited = false

            step("Withdraw money flow") {
                DashboardScreen {
                    tapOnAccount(0)
                }
                AccountsDetailScreen {
                    tapOnTransferButton()
                }
                TransferOptionsBottomSheet {
                    tapOnWithdrawMoney()
                }
                MakeTransferScreen {
                    tapTo()
                    selectAccount(index = 0)
                    flakySafely(timeoutMs = 16_000) {
                        fillAmount(amount = ScheduledTransfersData.scheduledAmount)
                    }
                    selectLaterScheduleOption()
                    selectDate()
                    tapOnReview()
                }
                MakeTransferReviewScreen {
                    tapSubmit()
                }
                IdentityPasscodeScreen {
                    enterPasscodeForTransaction(userData.passcode)
                }
                MakeTransferResultScreen {
                    flakySafely(timeoutMs = 16_000) {
                        tapDone()
                    }
                }
            }

            step("Verify payment") {
                AccountsDetailScreen {
                    tapBackButton()
                }
                DashboardScreen {
                    tapBackButton()
                }
                MainBottomMenuScreen {
                    openTab(R.id.retailMoveMoneyTab)
                }
                TopBar {
                    openScheduledTransfers()
                }
                ScheduledTransferScreen {
                    checkIfUpdatedAmountIsDisplayed(ScheduledTransfersData.scheduledAmount)
                }
            }
        }

    @Test
    fun givenParentOpenedChildContext_whenAddMoneyToChildAccountOnDashboardWithLaterSchedule_thenTransactionCanBeSuccess() =
        run {
            testPaymentState.isEdited = false

            step("Add money flow") {
                DashboardScreen {
                    tapOnQuickActionNewPayment()
                }
                TransferOptionsBottomSheet {
                    tapOnAddMoney()
                }
                MakeTransferScreen {
                    tapFrom()
                    selectAccount(index = 0)
                    tapTo()
                    selectAccount(index = 0)
                    flakySafely(timeoutMs = 16_000) {
                        fillAmount(amount = ScheduledTransfersData.scheduledAmount)
                    }
                    selectLaterScheduleOption()
                    selectDate()
                    tapOnReview()
                }
                MakeTransferReviewScreen {
                    tapSubmit()
                }
                IdentityPasscodeScreen {
                    enterPasscodeForTransaction(userData.passcode)
                }
                MakeTransferResultScreen {
                    flakySafely(timeoutMs = 16_000) {
                        tapDone()
                    }
                }
            }

            step("Verify payment") {
                DashboardScreen {
                    tapBackButton()
                }
                MainBottomMenuScreen {
                    openTab(R.id.retailMoveMoneyTab)
                }
                TopBar {
                    openScheduledTransfers()
                }
                ScheduledTransferScreen {
                    checkIfUpdatedAmountIsDisplayed(ScheduledTransfersData.scheduledAmount)
                }
            }
        }

    @Test
    fun givenParentOpenedChildContext_whenWithdrawMoneyFromChildAccountOnDashboardWithImmediateSchedule_thenTransactionCanBeSuccess() =
        run {
            testPaymentState.isEdited = false

            step("Withdraw money flow") {
                DashboardScreen {
                    tapOnQuickActionNewPayment()
                }
                TransferOptionsBottomSheet {
                    tapOnWithdrawMoney()
                }
                MakeTransferScreen {
                    tapFrom()
                    selectAccount(index = 0)
                    tapTo()
                    selectAccount(index = 0)
                    flakySafely(timeoutMs = 16_000) {
                        fillAmount(amount = ScheduledTransfersData.scheduledAmount)
                    }
                    tapOnReview()
                }
                MakeTransferReviewScreen {
                    tapSubmit()
                }
                IdentityPasscodeScreen {
                    enterPasscodeForTransaction(userData.passcode)
                }
                MakeTransferResultScreen {
                    flakySafely(timeoutMs = 16_000) {
                        tapDone()
                    }
                }
            }

            step("Verify payment") {
                DashboardScreen {
                    tapBackButton()
                }
                MainBottomMenuScreen {
                    openTab(R.id.retailMoveMoneyTab)
                }
                TopBar {
                    openHistory()
                }
                ScheduledTransferScreen {
                    checkIfUpdatedAmountIsDisplayed(ScheduledTransfersData.scheduledAmount)
                }
            }
        }
}