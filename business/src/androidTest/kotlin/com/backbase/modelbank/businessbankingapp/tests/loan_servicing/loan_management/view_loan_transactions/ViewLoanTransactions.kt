package com.backbase.modelbank.businessbankingapp.tests.loan_servicing.loan_management.view_loan_transactions

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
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
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun loan_management_view_loan_transactions() = run {
        step("select first loan account which is not a commitment account(commitment account does not have transactions)") {
            AccountsScreen {
                tapOnFirstNoCommitmentLoanAccount()
            }
        }
        step("assert transaction list displayed") {
            AccountsTransactionsScreen {
                assertThatLoanDetailViewIsDisplayed()
                assertTransactionViewContainsTransaction()
            }
        }
    }
}
