package com.backbase.modelbank.businessbankingapp.tests.loan_servicing.loan_management.view_overview_of_all_loans_in_the_arrangements_list_screen

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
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
    subfeature = "View Overview Of All Loans In The Arrangements List Screen"
)
class ViewOverviewOfAllLoansInTheArrangementsListScreen : BaseTest() {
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
    fun loan_management_view_overview_of_all_loans_in_the_arrangements_list_screen() = run {
        step("assert if accounts list contains loan account") {
            AccountsScreen {
                assertThatAccountsListContainsLoanAccount()
            }
        }
    }
}
