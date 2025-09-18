package com.backbase.modelbank.retailbankingapp.tests.loan_servicing.loan_management.view_loan_transactions

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Loan Servicing")
@TestMapping(
    journey = "Loan Servicing",
    feature = "Loan Management",
    subfeature = "View Loan Transactions"
)
class ViewLoanTransactions : BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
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
    fun loan_servicing_view_loan_details() = run {
        step("select first loan account which is not a commitment account(commitment account does not have transactions)") {
            AccountsScreen {
                tapOnFirstNoCommitmentLoanAccount()
            }
        }
        step("assert transaction list") {
            AccountsTransactionsScreen {
                assertThatLoanDetailViewIsDisplayed()
                assertTransactionViewContainsTransaction()
            }
        }
    }
}