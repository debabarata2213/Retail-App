package com.backbase.modelbank.businessbankingapp.tests.loan_servicing.loan_management.view_account_details_of_any_particular_loan

import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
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
    subfeature = "View Account Details Of Any Particular Loan"
)
class ViewAccountDetailsOfAnyParticularLoan : BaseTest() {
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
    fun loan_management_view_account_details_of_any_particular_loan() = run {
        step("select first loan account") {
            AccountsScreen {
                tapOnFirstLoanAccount()
            }
        }
        step("assert transaction view is displayed and open account details") {
            AccountsTransactionsScreen {
                assertThatLoanDetailViewIsDisplayed()
                assertThatOwedAmountIsDisplayed()
                tapDetailsButton()
            }
        }
        step("assert that accounts details is displayed") {
            AccountsDetailScreen {
                assertAccountIconIsDisplayed()
                assertIfAccountsDetailScreenIsDisplayed()
            }
        }
    }
}
