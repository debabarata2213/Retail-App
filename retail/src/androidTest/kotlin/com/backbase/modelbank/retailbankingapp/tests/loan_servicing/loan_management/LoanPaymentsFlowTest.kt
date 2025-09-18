package com.backbase.modelbank.retailbankingapp.tests.loan_servicing.loan_management

import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourneyScope
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferResultScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferReviewScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferScreen
import com.backbase.android.uitest.screen.retail_payments.makeTransfer.AmountOptionsScreen
import com.backbase.android.uitest.screen.retail_payments.makeTransfer.OtherAmountScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransfersData
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.TestPaymentState
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module

class LoanPaymentsFlowTest : BaseTest() {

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
        MainBottomMenuScreen {
            openAccounts(R.id.retailAccountsTab)
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun givenAccountJourneyLaunched_whenUserMakeLoanPayment_thenTransactionCanBeSuccess() = run {
        AccountsScreen {
            scrollTo()
            tapAccountThatContainsName(loanAccountPatternName)
        }
        AccountsTransactionsScreen {
            tapPayLoanButton()
        }
        MakeTransferScreen {
            tapFrom()
            selectAccount(index = 0)
            tapOnLoanAmountField()
        }
        AmountOptionsScreen {
            tapOtherAmount()
        }
        OtherAmountScreen {
            fillAmount(ScheduledTransfersData.amount)
            tapOnSave()
        }
        MakeTransferScreen {
            tapOnReview()
        }
        MakeTransferReviewScreen {
            tapSubmit()
        }
        IdentityPasscodeScreen {
            enterPasscodeForTransaction(userData.passcode)
        }
        MakeTransferResultScreen {
            checkIfMakeTransferResultScreenIsDisplayed()
            tapDone()
        }
    }

    @Test
    fun givenAccountJourneyLaunched_whenUserScheduleLoanAdvance_thenTransactionCanBeSuccess() = run {
        AccountsScreen {
            scrollTo()
            tapAccountThatContainsName(loanAdvanceAccountPatternName)
        }
        AccountsTransactionsScreen {
            tapLoanAdvanceButton()
        }
        MakeTransferScreen {
            tapTo()
            selectAccount(index = 0)
            tapRecurringOption()
            fillAmount(ScheduledTransfersData.amount)
        }
        MakeTransferScreen {
            tapOnReview()
        }
        MakeTransferReviewScreen {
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

    private companion object {
        const val loanAdvanceAccountPatternName = "Loan Line"
        const val loanAccountPatternName = "Mortgage"
    }
}