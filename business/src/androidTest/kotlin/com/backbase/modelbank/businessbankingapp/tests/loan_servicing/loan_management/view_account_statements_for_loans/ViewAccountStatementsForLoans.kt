package com.backbase.modelbank.businessbankingapp.tests.loan_servicing.loan_management.view_account_statements_for_loans

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementScreen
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
    subfeature = "View Account Statements For Loans"
)
class ViewAccountStatementsForLoans : BaseTest() {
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
    fun loan_management_view_account_statements_for_loans() = run {
        step("open statement of the first loan") {
            AccountsScreen {
                tapOnFirstLoanAccount()
            }
            AccountsTransactionsScreen {
                tapStatementsButton()
            }
        }
        step("assert statement view is displayed") {
            AccountsStatementScreen {
                assertAccountsStatementsIsDisplayed()
                assertAccountStatementElementsDisplayed()
            }
        }
    }
}
